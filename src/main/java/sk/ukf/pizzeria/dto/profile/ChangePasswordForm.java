package sk.ukf.pizzeria.dto.profile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import sk.ukf.pizzeria.validation.MaxBytes;

public class ChangePasswordForm {

    @NotBlank(message = "Aktuálne heslo je povinné.")
    private String currentPassword;

    @NotBlank(message = "Nové heslo je povinné.")
    @Size(min = 8, message = "Nové heslo musí mať aspoň 8 znakov.")
    @MaxBytes(value = 72, message = "Nové heslo je príliš dlhé (najviac 72 bajtov, znaky s diakritikou zaberajú viac).")
    private String newPassword;

    @NotBlank(message = "Zopakujte nové heslo.")
    private String confirmNewPassword;

    public String getCurrentPassword() {
        return currentPassword;
    }

    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getConfirmNewPassword() {
        return confirmNewPassword;
    }

    public void setConfirmNewPassword(String confirmNewPassword) {
        this.confirmNewPassword = confirmNewPassword;
    }
}