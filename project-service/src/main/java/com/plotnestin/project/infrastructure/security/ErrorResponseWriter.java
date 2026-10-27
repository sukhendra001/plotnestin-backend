package com.plotnestin.project.infrastructure.security;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

// Security ke filter se aaye errors (401, 403) ko JSON mein likhta hai
public class ErrorResponseWriter {

    public static void write(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(
                "{\"status\":" + status + ",\"message\":\"" + message + "\",\"fieldErrors\":{}}");
    }
}
