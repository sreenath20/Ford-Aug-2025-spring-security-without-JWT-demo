package com.example.rbac.controller;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class DemoController implements ErrorController {
    @GetMapping("/public/hello")
    public String publicHello()
    { return "Hello Public!"; }

    @GetMapping("/user/hello")
    public String userHello()
    { return "Hello User!"; }
    @GetMapping("/admin/hello")
    public String adminHello()
    { return "Hello Admin!"; }

    @GetMapping("/logout-success")
    public String logoutSuccess() {
        return "You have been logged out successfully.";
    }
    @GetMapping("/error")
    public String handleError(HttpServletRequest request) {
        Object status = request.getAttribute("jakarta.servlet.error.status_code");
        String message = "Something went wrong!";

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            switch (statusCode) {
                case 400 -> message = "Bad Request!";
                case 401 -> message = "Unauthorized! Please log in again.";
                case 403 -> message = "Access Denied!";
                case 404 -> message = "Resource Not Found!";
                case 500 -> message = "Internal Server Error!";
                default -> message = "Unexpected Error (" + statusCode + ")";
            }
        }

        return message;
    }
}