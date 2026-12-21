package sk.ukf.pizzeria.dto.profile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ProfileForm {

    @NotBlank(message = "Meno je povinné.")
    @Size(max = 128, message = "Meno môže mať najviac 128 znakov.")
    private String firstName;

    @NotBlank(message = "Priezvisko je povinné.")
    @Size(max = 128, message = "Priezvisko môže mať najviac 128 znakov.")
    private String lastName;

    @NotBlank(message = "Telefón je povinný.")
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
