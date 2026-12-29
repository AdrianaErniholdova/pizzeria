package sk.ukf.pizzeria.util;

public final class ErrorTexts {

    private ErrorTexts() {
    }

    public static String titleFor(int status) {
        return switch (status) {
            case 400 -> "Neplatná požiadavka";
            case 403 -> "Prístup zamietnutý";
            case 404 -> "Stránka sa nenašla";
            case 405 -> "Nepovolená operácia";
            default -> "Niečo sa pokazilo";
        };
    }

    public static String messageFor(int status) {
        return switch (status) {
            case 400 -> "Požiadavke sa nepodarilo porozumieť. Skontrolujte adresu alebo zadané údaje.";
            case 403 -> "Na túto stránku alebo akciu nemáte oprávnenie. Ak ste formulár nechali otvorený dlhšie, jeho platnosť mohla vypršať. Obnovte stránku alebo sa prihláste znova.";
            case 404 -> "Stránka, ktorú hľadáte, neexistuje alebo bola presunutá.";
            case 405 -> "Táto akcia sa takto vykonať nedá. Vráťte sa na predchádzajúcu stránku.";
            default -> "Na našej strane nastala neočakávaná chyba. Skúste to prosím o chvíľu znova.";
        };
    }
}