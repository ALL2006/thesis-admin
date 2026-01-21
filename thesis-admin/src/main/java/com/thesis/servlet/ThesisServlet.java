package com.thesis.servlet;

import com.thesis.entity.Thesis;
import com.thesis.service.ThesisService;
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
 * 课题管理Servlet
 */
@WebServlet("/api/thesis/*")
public class ThesisServlet extends HttpServlet {

    private ThesisService thesisService = new ThesisService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        PrintWriter out = resp.getWriter();

        try {
            if (pathInfo == null || "/list".equals(pathInfo)) {
                // 支持搜索筛选
                Map<String, Object> params = new HashMap<>();
                String keyword = req.getParameter("keyword");
                String category = req.getParameter("category");
                String difficulty = req.getParameter("difficulty");
                String status = req.getParameter("status");
                String teacher = req.getParameter("teacher");

                if (keyword != null && !keyword.isEmpty()) {
                    params.put("keyword", keyword);
                }
                if (category != null && !category.isEmpty()) {
                    params.put("category", category);
                }
                if (difficulty != null && !difficulty.isEmpty()) {
                    params.put("difficulty", difficulty);
                }
                if (status != null && !status.isEmpty()) {
                    params.put("status", status);
                }
                if (teacher != null && !teacher.isEmpty()) {
                    params.put("teacher", teacher);
                }

                List<Thesis> list;
                if (!params.isEmpty()) {
                    list = thesisService.search(params);
                } else {
                    list = thesisService.findAll();
                }
                out.print(JsonUtil.getGson().toJson(list));

            } else if ("/get".equals(pathInfo)) {
                String idStr = req.getParameter("id");
                if (idStr == null || idStr.isEmpty()) {
                    sendError(resp, "缺少id参数");
                    return;
                }
                Thesis thesis = thesisService.findById(Integer.parseInt(idStr));
                if (thesis == null) {
                    sendError(resp, "课题不存在");
                    return;
                }
                out.print(JsonUtil.getGson().toJson(thesis));

            } else if ("/available".equals(pathInfo)) {
                // 查询可选课题
                List<Thesis> list = thesisService.findAvailable();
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

        if ("/add".equals(req.getPathInfo())) {
            try {
                String body = getRequestBody(req);
                Thesis thesis = JsonUtil.getGson().fromJson(body, Thesis.class);
                boolean success = thesisService.add(thesis);
                sendResponse(resp, success, success ? "添加成功" : "添加失败");
            } catch (Exception e) {
                sendResponse(resp, false, "添加失败：" + e.getMessage());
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
                Thesis thesis = JsonUtil.getGson().fromJson(body, Thesis.class);
                boolean success = thesisService.update(thesis);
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
                boolean success = thesisService.delete(Integer.parseInt(idStr));
                sendResponse(resp, success, success ? "删除成功" : "删除失败");
            } catch (Exception e) {
                sendResponse(resp, false, "删除失败：" + e.getMessage());
            }
        } else {
            sendError(resp, "无效的请求路径");
        }
    }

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
