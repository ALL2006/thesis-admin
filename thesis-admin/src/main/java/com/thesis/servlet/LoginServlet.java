package com.thesis.servlet;

import com.thesis.entity.User;
import com.thesis.dao.UserDao;
import com.thesis.util.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * 登录认证Servlet
 */
@WebServlet("/api/auth/*")
public class LoginServlet extends HttpServlet {

    private UserDao userDao = new UserDao();

    /**
     * 处理登录请求
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        PrintWriter out = resp.getWriter();

        if ("/login".equals(pathInfo)) {
            // 登录
            try {
                String body = getRequestBody(req);
                Map<String, String> params = JsonUtil.getGson().fromJson(body, Map.class);

                String username = params.get("username");
                String password = params.get("password");
                String role = params.get("role"); // teacher 或 student

                if (username == null || username.isEmpty() ||
                    password == null || password.isEmpty() ||
                    role == null || role.isEmpty()) {
                    sendError(resp, "用户名、密码和角色不能为空");
                    return;
                }

                // 验证角色合法性
                if (!"teacher".equals(role) && !"student".equals(role)) {
                    sendError(resp, "角色参数无效");
                    return;
                }

                // 查找用户
                User user = userDao.findByUsernameAndRole(username, role);

                if (user == null) {
                    sendError(resp, "用户名或密码错误");
                    return;
                }

                // 验证密码（实际项目中应该使用加密存储）
                if (!password.equals(user.getPassword())) {
                    sendError(resp, "用户名或密码错误");
                    return;
                }

                // 登录成功，创建Session
                HttpSession session = req.getSession();
                session.setAttribute("user", user);
                session.setAttribute("isLoggedIn", true);
                session.setAttribute("userRole", role);

                // 返回成功信息
                Map<String, Object> result = new HashMap<>();
                result.put("success", true);
                result.put("message", "登录成功");
                result.put("data", new HashMap<String, Object>() {{
                    put("id", user.getId());
                    put("username", user.getUsername());
                    put("name", user.getName());
                    put("role", user.getRole());
                }});
                out.print(JsonUtil.getGson().toJson(result));

            } catch (Exception e) {
                sendError(resp, "登录失败：" + e.getMessage());
            }

        } else if ("/logout".equals(pathInfo)) {
            // 登出
            try {
                HttpSession session = req.getSession(false);
                if (session != null) {
                    session.invalidate();
                }
                sendResponse(resp, true, "登出成功");
            } catch (Exception e) {
                sendError(resp, "登出失败：" + e.getMessage());
            }

        } else {
            sendError(resp, "无效的请求路径");
        }
    }

    /**
     * 获取当前登录用户信息
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        if ("/current".equals(req.getPathInfo())) {
            HttpSession session = req.getSession(false);
            PrintWriter out = resp.getWriter();

            if (session == null || session.getAttribute("user") == null) {
                sendError(resp, "未登录");
                return;
            }

            User user = (User) session.getAttribute("user");
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("data", new HashMap<String, Object>() {{
                put("id", user.getId());
                put("username", user.getUsername());
                put("name", user.getName());
                put("role", user.getRole());
                put("phone", user.getPhone());
                put("email", user.getEmail());
            }});
            out.print(JsonUtil.getGson().toJson(result));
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
