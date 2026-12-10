package com.works.agito.config;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter(urlPatterns = "/admin/*")
public class SecurityFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession();
        Object id = session.getAttribute("id");
        if (id == null) {
            // kullanıcının oturumu yok!, logine redirect
            res.sendRedirect(req.getContextPath() + "/index.xhtml");
            return;
        }

        req.setAttribute("c_name", session.getAttribute("name"));
        chain.doFilter(req, res);
    }

}
