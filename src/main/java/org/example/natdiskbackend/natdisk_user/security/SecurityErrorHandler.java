package org.example.natdiskbackend.natdisk_user.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import org.springframework.security.core.AuthenticationException;
import java.io.IOException;

@Component
public class SecurityErrorHandler implements AuthenticationEntryPoint, AccessDeniedHandler {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException{
        response.setHeader("WWW-Authenticate","Bearer");
        write(response, HttpStatus.UNAUTHORIZED, "Missing, expired or invalid token");
    }


    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException{
        write(response, HttpStatus.FORBIDDEN, "You do not have permission to do this");
    }

    //Writes a JSON error response
    private void write(HttpServletResponse response, HttpStatus status, String message) throws IOException{
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);

        String json = """
                {"status": %d, "title": "%s", "detail": "%s"}
                """.formatted(status.value(), status.getReasonPhrase(), message);
        response.getWriter().write(json);
    }

}
