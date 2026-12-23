package sk.ukf.pizzeria.dto.order;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CheckoutForm {

    @NotNull(message = "Vyberte doručovaciu adresu.")
    private Long addressId;

    @Size(max = 500, message = "Poznámka môže mať najviac 500 znakov.")
    private String note;

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
