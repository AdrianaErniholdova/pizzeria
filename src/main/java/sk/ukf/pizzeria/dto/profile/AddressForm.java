package sk.ukf.pizzeria.dto.profile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class AddressForm {

    private Long id;

    @NotBlank(message = "Ulica je povinná.")
    @Size(max = 128, message = "Ulica môže mať najviac 128 znakov.")
    private String street;

    @NotBlank(message = "Číslo domu je povinné.")
    @Size(max = 16, message = "Číslo domu môže mať najviac 16 znakov.")
    private String houseNumber;

    @NotBlank(message = "Mesto je povinné.")
    @Size(max = 128, message = "Mesto môže mať najviac 128 znakov.")
    private String city;

    @NotBlank(message = "PSČ je povinné.")
    @Pattern(regexp = "^[0-9]{3} [0-9]{2}$", message = "PSČ musí byť v tvare 123 45.")
    private String zipCode;

    private boolean defaultAddress;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public boolean isDefaultAddress() {
        return defaultAddress;
    }

    public void setDefaultAddress(boolean defaultAddress) {
        this.defaultAddress = defaultAddress;
    }
}
