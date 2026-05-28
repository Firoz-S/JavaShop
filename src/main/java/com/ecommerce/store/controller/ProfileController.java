package com.ecommerce.store.controller;

import com.ecommerce.store.model.User;
import com.ecommerce.store.service.OrderService;
import com.ecommerce.store.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfileController {

    private final UserService userService;
    private final OrderService orderService;

    public ProfileController(UserService userService, OrderService orderService) {
        this.userService = userService;
        this.orderService = orderService;
    }

    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        populateUserAndForm(authentication, model);
        model.addAttribute("section", "profile");
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(Authentication authentication,
                                @Valid @ModelAttribute("profileForm") ProfileForm form,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            return profile(authentication, model);
        }
        User user = userService.findByEmail(authentication.getName()).orElseThrow();
        user.setFullName(form.getFullName());
        user.setPhoneNumber(form.getPhoneNumber());
        user.setAddressLine(form.getAddressLine());
        user.setCity(form.getCity());
        user.setState(form.getState());
        user.setPostalCode(form.getPostalCode());
        userService.save(user);
        return "redirect:/profile?updated";
    }

    @GetMapping("/profile/orders")
    public String orders(Authentication authentication, Model model) {
        populateUserAndForm(authentication, model);
        model.addAttribute("orders", orderService.getOrdersForUser(authentication.getName()));
        model.addAttribute("section", "orders");
        return "profile-orders";
    }

    @GetMapping("/profile/wishlist")
    public String wishlist(Authentication authentication, Model model) {
        populateUserAndForm(authentication, model);
        model.addAttribute("section", "wishlist");
        return "profile-wishlist";
    }

    @GetMapping("/profile/addresses")
    public String addresses(Authentication authentication, Model model) {
        populateUserAndForm(authentication, model);
        model.addAttribute("section", "addresses");
        return "profile-addresses";
    }

    private void populateUserAndForm(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            model.addAttribute("user", user);
            model.addAttribute("ordersCount", user.getOrderIds() == null ? 0 : user.getOrderIds().size());
            ProfileForm form = new ProfileForm();
            form.setFullName(user.getFullName());
            form.setPhoneNumber(user.getPhoneNumber());
            form.setAddressLine(user.getAddressLine());
            form.setCity(user.getCity());
            form.setState(user.getState());
            form.setPostalCode(user.getPostalCode());
            model.addAttribute("profileForm", form);
        });
    }

    public static class ProfileForm {
        @NotBlank
        private String fullName;
        @NotBlank
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
        private String phoneNumber;
        @NotBlank
        private String addressLine;
        @NotBlank
        private String city;
        @NotBlank
        private String state;
        @NotBlank
        private String postalCode;

        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
        public String getAddressLine() { return addressLine; }
        public void setAddressLine(String addressLine) { this.addressLine = addressLine; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }
        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    }
}
