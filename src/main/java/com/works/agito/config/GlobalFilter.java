package com.works.agito.config;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter(urlPatterns = "/*")
public class GlobalFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String uri = req.getRequestURI();
        String appName = "/agito_war_exploded/";

        // Kimlik doğrulamasından önce oturum oluşturulmamalı (session fixation önlemi)
        HttpSession session = req.getSession(false);
        Object id = session != null ? session.getAttribute("id") : null;

        // Session hijacking / fixation önlemi: giriş yapmış kullanıcının tarayıcı iz parmasını (User-Agent) kontrol et
        // Farklı bir tarayıcı/cihazdan aynı session ID ile erişim denendiğinde oturumu geçersiz kıl
        if (session != null && id != null) {
            String storedUserAgent = (String) session.getAttribute("userAgent");
            String currentUserAgent = req.getHeader("User-Agent");
            if (storedUserAgent != null && !storedUserAgent.equals(currentUserAgent)) {
                session.invalidate();
                res.sendRedirect(req.getContextPath() + "/index.xhtml");
                return;
            }
        }

        if ( (uri.equals(appName + "") || uri.equals(appName + "index.xhtml") || uri.equals(appName + "register.xhtml")) && id != null ) {
            // kullanıcının oturumu var!, dashboard redirect
            res.sendRedirect(req.getContextPath() + "/admin/dashboard.xhtml");
            return;
        }
        chain.doFilter(req, res);
    }

}
