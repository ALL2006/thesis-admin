package com.thesis.servlet;

import com.thesis.entity.Student;
import com.thesis.service.StudentService;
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
 * 学生管理Servlet
 */
@WebServlet("/api/students/*")
public class StudentServlet extends HttpServlet {

    private StudentService studentService = new StudentService();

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
                String className = req.getParameter("className");

                if (keyword != null && !keyword.isEmpty()) {
                    params.put("keyword", keyword);
                }
                if (className != null && !className.isEmpty()) {
                    params.put("className", className);
                }

                List<Student> list;
                if (!params.isEmpty()) {
                    list = studentService.search(params);
                } else {
                    list = studentService.findAll();
                }
                out.print(JsonUtil.getGson().toJson(list));

            } else if ("/get".equals(pathInfo)) {
                String idStr = req.getParameter("id");
                if (idStr == null || idStr.isEmpty()) {
                    sendError(resp, "缺少id参数");
                    return;
                }
                Student student = studentService.findById(Integer.parseInt(idStr));
                if (student == null) {
                    sendError(resp, "学生不存在");
                    return;
                }
                out.print(JsonUtil.getGson().toJson(student));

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
                Student student = JsonUtil.getGson().fromJson(body, Student.class);
                boolean success = studentService.add(student);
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
                Student student = JsonUtil.getGson().fromJson(body, Student.class);
                boolean success = studentService.update(student);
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
                boolean success = studentService.delete(Integer.parseInt(idStr));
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
