package com.my.test4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.my.test4.model.Employee;
import com.my.test4.model.User;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {

    @GetMapping("/register")
    public String showForm(Model model) {
        if (!model.containsAttribute("emp")) {
            model.addAttribute("emp", new Employee());
        }

        return "register";
    }

    @PostMapping("/register")
    public String submitForm(@Valid @ModelAttribute("emp") Employee emp, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            // model.addAttribute("emp", new Employee());
            return "register"; // show form again with errors
        }
        model.addAttribute("message", "Registration successful!");
        return "success";
    }

    @GetMapping("/form")
    public String showFormUser(Model model) {
        model.addAttribute("user", new User());
        return "form"; // returns form.html
    }

    @PostMapping("/update")
    public String updateUser(@ModelAttribute User user) {
        user.setName(user.getName() + " updated");
        return "redirect:/user/" + user.getId();
    }

    @GetMapping("/user/{id}")
    @ResponseBody
    public String getUsers(@PathVariable Long id) {
        return "User details for ID: " + id;
    }
}
