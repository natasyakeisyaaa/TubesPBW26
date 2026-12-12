package com.example.demo.common;

import java.util.Arrays;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.SessionUser;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Aspect
@Component
public class AuthorizationAspect {
    /**
     * Dijalankan sebelum pemanggilan method endpoint apapun yang memiliki RequiredRole, untuk mengecek validitas dan role token
     * @param requiredRole
     */
    @Before(value = "@annotation(requiredRole)", argNames = "requiredRole")
    public void authorize(RequiredRole requiredRole) {
        if (!(RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attrs)) {
            throw new IllegalStateException("Request HTTP tidak ditemukan");
        }

        HttpServletRequest request = attrs.getRequest();
        HttpSession session = request.getSession(false);

        Object userObj = (session != null) ? session.getAttribute("user") : null;
        if (!(userObj instanceof SessionUser sessionUser)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Silakan login terlebih dahulu");
        }

        String[] allowedRoles = requiredRole.value();
        if (Arrays.asList(allowedRoles).contains("*")) { // * = semua role boleh masuk asal udah login
            return;
        }

        String userRole = (sessionUser.role() != null) ? sessionUser.role().name() : "";
        boolean hasRole = Arrays.stream(allowedRoles)
                .anyMatch(role -> role.equalsIgnoreCase(userRole));
        if (!hasRole) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Anda tidak memiliki akses ke halaman ini");
        }
    }
}
