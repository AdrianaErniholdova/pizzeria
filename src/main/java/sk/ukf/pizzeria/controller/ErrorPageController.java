package sk.ukf.pizzeria.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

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
        model.addAttribute("title", titleFor(status));
        model.addAttribute("message", messageFor(status));

        return "error/error";
    }

    private String titleFor(int status) {
        return switch (status) {
            case 400 -> "Neplatná požiadavka";
            case 403 -> "Prístup zamietnutý";
            case 404 -> "Stránka sa nenašla";
            case 405 -> "Nepovolená operácia";
            default -> "Niečo sa pokazilo";
        };
    }

    private String messageFor(int status) {
        return switch (status) {
            case 400 -> "Požiadavke sa nepodarilo porozumieť. Skontrolujte adresu alebo zadané údaje.";
            case 403 -> "Na túto stránku alebo akciu nemáte oprávnenie. Ak ste formulár nechali otvorený dlhšie, jeho platnosť mohla vypršať. Obnovte stránku alebo sa prihláste znova.";
            case 404 -> "Stránka, ktorú hľadáte, neexistuje alebo bola presunutá.";
            case 405 -> "Táto akcia sa takto vykonať nedá. Vráťte sa na predchádzajúcu stránku.";
            default -> "Na našej strane nastala neočakávaná chyba. Skúste to prosím o chvíľu znova.";
        };
    }
}