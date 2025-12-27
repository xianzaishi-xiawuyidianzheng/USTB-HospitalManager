package com.hosp.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/patientindex.jsp",
        "/patient/*"}) //
public class PatientFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // 初始化方法，可以留空
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpSession session = request.getSession(false); // 获取已有session，不创建新的
        String path = request.getRequestURI().substring(request.getContextPath().length());
        System.out.println("13094870765978364590726304"+path);
        // 判断用户是否登录（即session中是否存在doctor）
        if ((session != null && session.getAttribute("patient") != null)||"/patient/toappoBydep".equals(path)||"/patient/Login".equals(path)||"/patient/SignUp".equals(path)) {
            // 已登录，放行请求
            filterChain.doFilter(request, response);
        } else {
            // 未登录或权限不足，重定向到无权限页面
            response.sendRedirect(request.getContextPath() + "/Banned.html");
        }
    }

    @Override
    public void destroy() {
        // 销毁方法，可以留空
    }
}