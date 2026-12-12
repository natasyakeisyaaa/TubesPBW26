package com.example.demo.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.demo.dto.SessionUser;
import com.example.demo.model.Role;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component 
public class AuthInterceptor implements HandlerInterceptor {
    /**
     * Method untuk handle akses semua endpoint
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();
        HttpSession session = request.getSession(false);
        Object user = (session != null) ? session.getAttribute("user") : null;
        SessionUser sessionUser = (user instanceof SessionUser) ? (SessionUser) user : null;

        // controller ga jaga akses ke image upload
        if (path.startsWith("/user/uploads/") && sessionUser == null) {
            response.sendRedirect("/login");
            return false;
        }

        // Kalo udh ada sesi/token sebelumnya yg masuh valid, langsung redirect ke dashboard sesuai role
        if (sessionUser != null && (path.equals("/login") || path.equals("/signup"))) {
            if (sessionUser.role() == Role.ADMIN) {
                response.sendRedirect("/admin/pengguna");
            } else {
                response.sendRedirect("/user/dashboard");
            }
            return false;
        }

        return true;
    }
}
