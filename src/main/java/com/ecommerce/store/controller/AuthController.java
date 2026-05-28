package com.ecommerce.store.controller;

import com.ecommerce.store.model.User;
import com.ecommerce.store.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("form", new SignupForm());
        return "signup";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/signup")
    public String signupSubmit(@Valid @ModelAttribute("form") SignupForm form, BindingResult result) {
        if (userService.emailExists(form.getEmail())) {
            result.rejectValue("email", "exists", "Email already registered.");
        }
        if (result.hasErrors()) {
            return "signup";
        }
        User user = new User();
        user.setEmail(form.getEmail());
        user.setFullName(form.getFullName());
        user.setPassword(form.getPassword());
        user.setPhoneNumber(form.getPhoneNumber());
        user.setAddressLine(form.getAddressLine());
        user.setCity(form.getCity());
        user.setState(form.getState());
        user.setPostalCode(form.getPostalCode());
        userService.register(user);
        return "redirect:/login";
    }

    public static class SignupForm {
        @NotBlank
        @Email
        private String email;

        @NotBlank
        @Size(min = 3, max = 100)
        private String fullName;

        @NotBlank
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
        private String phoneNumber;

        @NotBlank
        @Size(min = 6, max = 180)
        private String addressLine;

        @NotBlank
        private String city;

        @NotBlank
        private String state;

        @NotBlank
        private String postalCode;

        @NotBlank
        @Size(min = 6, max = 100)
        private String password;

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public String getAddressLine() {
            return addressLine;
        }

        public void setAddressLine(String addressLine) {
            this.addressLine = addressLine;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }
    }
}
