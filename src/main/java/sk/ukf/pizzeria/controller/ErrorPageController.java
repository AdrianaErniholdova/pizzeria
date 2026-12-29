package sk.ukf.pizzeria.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import sk.ukf.pizzeria.util.ErrorTexts;

@Controller
public class ErrorPageController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, HttpServletResponse response, Model model) {
        Object attribute = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        int status = attribute instanceof Integer code ? code : 500;

        return showError(status, response, model);
    }

    @RequestMapping("/error/forbidden")
    public String forbidden(HttpServletResponse response, Model model) {
        return showError(403, response, model);
    }

    private String showError(int status, HttpServletResponse response, Model model) {
        response.setStatus(status);

        model.addAttribute("status", status);
        model.addAttribute("title", ErrorTexts.titleFor(status));
        model.addAttribute("message", ErrorTexts.messageFor(status));

        return "error/error";
    }
}