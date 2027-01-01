package sk.ukf.pizzeria.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import sk.ukf.pizzeria.validation.MaxBytes;

public class RegistrationForm {

    @NotBlank(message = "Meno je povinné.")
    @Size(max = 128, message = "Meno môže mať najviac 128 znakov.")
    private String firstName;

    @NotBlank(message = "Priezvisko je povinné.")
    @Size(max = 128, message = "Priezvisko môže mať najviac 128 znakov.")
    private String lastName;

    @NotBlank(message = "Email je povinný.")
    @Email(message = "Email nemá správny formát.")
    @Size(max = 255, message = "Email môže mať najviac 255 znakov.")
    private String email;

    @NotBlank(message = "Heslo je povinné.")
    @Size(min = 8, message = "Heslo musí mať aspoň 8 znakov.")
    @MaxBytes(value = 72, message = "Heslo je príliš dlhé (najviac 72 bajtov, znaky s diakritikou zaberajú viac).")
    private String password;

    @NotBlank(message = "Potvrdenie hesla je povinné.")
    private String confirmPassword;

    @NotBlank(message = "Telefónne číslo je povinné.")
    @Pattern(regexp = "^\\+421[0-9]{9}$", message = "Telefón musí byť v tvare +421XXXXXXXXX.")
    private String phone;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}