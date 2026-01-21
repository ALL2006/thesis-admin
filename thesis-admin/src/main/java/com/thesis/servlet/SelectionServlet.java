package com.thesis.servlet;

import com.thesis.entity.Selection;
import com.thesis.service.SelectionService;
import com.thesis.util.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 选课管理Servlet
 */
@WebServlet("/api/selections/*")
public class SelectionServlet extends HttpServlet {

    private SelectionService selectionService = new SelectionService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        PrintWriter out = resp.getWriter();

        try {
            if (pathInfo == null || "/list".equals(pathInfo)) {
                List<Selection> list = selectionService.findAll();
                out.print(JsonUtil.getGson().toJson(list));

            } else if ("/get".equals(pathInfo)) {
                String idStr = req.getParameter("id");
                if (idStr == null || idStr.isEmpty()) {
                    sendError(resp, "缺少id参数");
                    return;
                }
                Selection selection = selectionService.findById(Integer.parseInt(idStr));
                if (selection == null) {
                    sendError(resp, "选课记录不存在");
                    return;
                }
                out.print(JsonUtil.getGson().toJson(selection));

            } else if ("/student".equals(pathInfo)) {
                // 查询学生的选课记录
                String studentIdStr = req.getParameter("studentId");
                if (studentIdStr == null || studentIdStr.isEmpty()) {
                    sendError(resp, "缺少studentId参数");
                    return;
                }
                List<Selection> list = selectionService.findByStudentId(Integer.parseInt(studentIdStr));
                out.print(JsonUtil.getGson().toJson(list));

            } else if ("/thesis".equals(pathInfo)) {
                // 查询课题的选课记录
                String thesisIdStr = req.getParameter("thesisId");
                if (thesisIdStr == null || thesisIdStr.isEmpty()) {
                    sendError(resp, "缺少thesisId参数");
                    return;
                }
                List<Selection> list = selectionService.findByThesisId(Integer.parseInt(thesisIdStr));
                out.print(JsonUtil.getGson().toJson(list));

            } else {
                sendError(resp, "无效的请求路径");
            }
        } catch (Exception e) {
            sendError(resp, "操作失败：" + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        if ("/select".equals(req.getPathInfo())) {
            // 学生选择课题
            try {
                String body = getRequestBody(req);
                Map<String, Object> params = JsonUtil.getGson().fromJson(body, Map.class);
                Integer studentId = ((Double) params.get("studentId")).intValue();
                Integer thesisId = ((Double) params.get("thesisId")).intValue();

                Map<String, Object> result = selectionService.selectThesis(studentId, thesisId);
                out = resp.getWriter();
                out.print(JsonUtil.getGson().toJson(result));
            } catch (Exception e) {
                sendResponse(resp, false, "选课失败：" + e.getMessage());
            }
        } else {
            sendError(resp, "无效的请求路径");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        if ("/update".equals(req.getPathInfo())) {
            try {
                String body = getRequestBody(req);
                Selection selection = JsonUtil.getGson().fromJson(body, Selection.class);
                boolean success = selectionService.update(selection);
                sendResponse(resp, success, success ? "更新成功" : "更新失败");
            } catch (Exception e) {
                sendResponse(resp, false, "更新失败：" + e.getMessage());
            }
        } else {
            sendError(resp, "无效的请求路径");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        if ("/delete".equals(req.getPathInfo())) {
            try {
                String idStr = req.getParameter("id");
                if (idStr == null || idStr.isEmpty()) {
                    sendError(resp, "缺少id参数");
                    return;
                }
                boolean success = selectionService.delete(Integer.parseInt(idStr));
                sendResponse(resp, success, success ? "删除成功" : "删除失败");
            } catch (Exception e) {
                sendResponse(resp, false, "删除失败：" + e.getMessage());
            }
        } else if ("/drop".equals(req.getPathInfo())) {
            // 学生退课
            try {
                String idStr = req.getParameter("id");
                if (idStr == null || idStr.isEmpty()) {
                    sendError(resp, "缺少id参数");
                    return;
                }
                Map<String, Object> result = selectionService.dropThesis(Integer.parseInt(idStr));
                out = resp.getWriter();
                out.print(JsonUtil.getGson().toJson(result));
            } catch (Exception e) {
                sendResponse(resp, false, "退课失败：" + e.getMessage());
            }
        } else {
            sendError(resp, "无效的请求路径");
        }
    }

    private PrintWriter out;

    private String getRequestBody(HttpServletRequest req) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = req.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        return sb.toString();
    }

    private void sendResponse(HttpServletResponse resp, boolean success, String message) throws IOException {
        PrintWriter out = resp.getWriter();
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        result.put("message", message);
        out.print(JsonUtil.getGson().toJson(result));
    }

    private void sendError(HttpServletResponse resp, String message) throws IOException {
        PrintWriter out = resp.getWriter();
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", message);
        out.print(JsonUtil.getGson().toJson(result));
    }
}
