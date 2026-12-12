package com.example.demo.common;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class AuthExceptionHandler {
    /**
     * Handler saat program menerima response status exception (authorization)
     * @param e error yang diterima
     * @return login page jika token tidak ada, dashboard user jika token yang dimiliki adalah token user, bukan admin
     */
    @ExceptionHandler(ResponseStatusException.class)
    public String handleAuthException(ResponseStatusException e) {
        if (e.getStatusCode().isSameCodeAs(HttpStatus.UNAUTHORIZED)) {
            return "redirect:/login"; // artinya blm login/token hangus
        }

        if (e.getStatusCode().isSameCodeAs(HttpStatus.FORBIDDEN)) {
            return "redirect:/user/dashboard"; // user nyoba masuk ke halaman admin
        }

        throw e; // status selain 2 itu
    }
}
