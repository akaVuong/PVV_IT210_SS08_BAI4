package com.restaurant.ex4.controller;

import com.restaurant.ex4.dto.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") RegisterDto user,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "register-form"; // Trả lại form kèm lỗi
        }

        // Lưu user vào DB...
        return "redirect:/register/success";
    }
}
