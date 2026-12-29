package sk.ukf.pizzeria.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.ui.Model;
import org.springframework.web.ErrorResponse;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.util.ErrorTexts;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleResourceNotFound(ResourceNotFoundException ex, HttpServletResponse response, Model model) {
        return showError(404, ErrorTexts.titleFor(404), ex.getMessage(), response, model);
    }

    @ExceptionHandler({NoResourceFoundException.class, NoHandlerFoundException.class})
    public String handleNoPage(HttpServletResponse response, Model model) {
        return showError(404, response, model);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String handleTypeMismatch(HttpServletResponse response, Model model) {
        return showError(400, response, model);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public String handleMethodNotSupported(HttpServletResponse response, Model model) {
        return showError(405, response, model);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public String handleAccessDenied(HttpServletResponse response, Model model) {
        return showError(403, response, model);
    }

    @ExceptionHandler(Exception.class)
    public String handleUnexpected(Exception ex, HttpServletResponse response, Model model) {
        if (ex instanceof ErrorResponse errorResponse) {
            return showError(errorResponse.getStatusCode().value(), response, model);
        }

        log.error("Unexpected error", ex);
        return showError(500, response, model);
    }

    private String showError(int status, HttpServletResponse response, Model model) {
        return showError(status, ErrorTexts.titleFor(status), ErrorTexts.messageFor(status), response, model);
    }

    private String showError(int status, String title, String message, HttpServletResponse response, Model model) {
        response.setStatus(status);

        model.addAttribute("status", status);
        model.addAttribute("title", title);
        model.addAttribute("message", message);

        return "error/error";
    }
}