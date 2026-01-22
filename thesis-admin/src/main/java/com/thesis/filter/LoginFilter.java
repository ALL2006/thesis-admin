package com.thesis.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录认证过滤器
 * 保护需要登录才能访问的页面
 */
@WebFilter(urlPatterns = {"/static/thesis.html", "/static/student.html", "/static/selection.html"})
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        // 检查是否已登录
        if (session == null || session.getAttribute("user") == null) {
            // 未登录，重定向到登录页
            resp.sendRedirect(req.getContextPath() + "/static/index.html");
            return;
        }

        // 已登录，继续访问
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
