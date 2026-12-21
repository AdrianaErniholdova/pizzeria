package sk.ukf.pizzeria.controller;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import sk.ukf.pizzeria.config.UserPrincipal;
import sk.ukf.pizzeria.dto.profile.AddressForm;
import sk.ukf.pizzeria.dto.profile.ChangePasswordForm;
import sk.ukf.pizzeria.dto.profile.ProfileForm;
import sk.ukf.pizzeria.exception.InvalidPasswordException;
import sk.ukf.pizzeria.exception.PasswordMismatchException;
import sk.ukf.pizzeria.service.AddressService;
import sk.ukf.pizzeria.service.UserService;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;
    private final AddressService addressService;

    public ProfileController(UserService userService, AddressService addressService) {
        this.userService = userService;
        this.addressService = addressService;
    }

    @GetMapping
    public String showProfile(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("profileForm", userService.findProfileForm(principal.getId()));
        model.addAttribute("passwordForm", new ChangePasswordForm());
        fillProfilePage(principal, model);
        return "profile/index";
    }

    @PostMapping
    public String updateProfile(@AuthenticationPrincipal UserPrincipal principal,
                                @Valid @ModelAttribute("profileForm") ProfileForm profileForm,
                                BindingResult bindingResult,
                                Model model,
                                RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("passwordForm", new ChangePasswordForm());
            fillProfilePage(principal, model);
            return "profile/index";
        }

        userService.updateProfile(principal.getId(), profileForm);

        redirectAttributes.addFlashAttribute("profileSuccess", true);
        return "redirect:/profile";
    }

    @PostMapping("/password")
    public String changePassword(@AuthenticationPrincipal UserPrincipal principal,
                                 @Valid @ModelAttribute("passwordForm") ChangePasswordForm passwordForm,
                                 BindingResult bindingResult,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {

        if (!bindingResult.hasErrors()) {
            try {
                userService.changePassword(principal.getId(), passwordForm);
                redirectAttributes.addFlashAttribute("passwordSuccess", true);
                return "redirect:/profile";
            } catch (InvalidPasswordException e) {
                bindingResult.rejectValue("currentPassword", "password.invalid", e.getMessage());
            } catch (PasswordMismatchException e) {
                bindingResult.rejectValue("confirmNewPassword", "password.mismatch", e.getMessage());
            }
        }

        model.addAttribute("profileForm", userService.findProfileForm(principal.getId()));
        fillProfilePage(principal, model);
        return "profile/index";
    }

    @GetMapping("/addresses/new")
    public String showNewAddressForm(Model model) {
        model.addAttribute("addressForm", new AddressForm());
        return "profile/address-form";
    }

    @PostMapping("/addresses")
    public String createAddress(@AuthenticationPrincipal UserPrincipal principal,
                                @Valid @ModelAttribute("addressForm") AddressForm addressForm,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "profile/address-form";
        }

        addressService.createAddress(principal.getId(), addressForm);

        redirectAttributes.addFlashAttribute("addressSuccess", "Adresa bola pridaná.");
        return "redirect:/profile";
    }

    @GetMapping("/addresses/{addressId}/edit")
    public String showEditAddressForm(@PathVariable Long addressId, Model model) {
        model.addAttribute("addressForm", addressService.findAddressForm(addressId));
        return "profile/address-form";
    }

    @PostMapping("/addresses/{addressId}")
    public String updateAddress(@PathVariable Long addressId,
                                @Valid @ModelAttribute("addressForm") AddressForm addressForm,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes) {
        addressForm.setId(addressId);

        if (bindingResult.hasErrors()) {
            return "profile/address-form";
        }

        addressService.updateAddress(addressId, addressForm);

        redirectAttributes.addFlashAttribute("addressSuccess", "Adresa bola upravená.");
        return "redirect:/profile";
    }

    @PostMapping("/addresses/{addressId}/default")
    public String setDefaultAddress(@PathVariable Long addressId, RedirectAttributes redirectAttributes) {
        addressService.setDefaultAddress(addressId);

        redirectAttributes.addFlashAttribute("addressSuccess", "Predvolená adresa bola zmenená.");
        return "redirect:/profile";
    }

    @PostMapping("/addresses/{addressId}/delete")
    public String deleteAddress(@PathVariable Long addressId, RedirectAttributes redirectAttributes) {
        addressService.deleteAddress(addressId);

        redirectAttributes.addFlashAttribute("addressSuccess", "Adresa bola odstránená.");
        return "redirect:/profile";
    }

    private void fillProfilePage(UserPrincipal principal, Model model) {
        model.addAttribute("email", principal.getEmail());
        model.addAttribute("addresses", addressService.findAddresses(principal.getId()));
    }
}
