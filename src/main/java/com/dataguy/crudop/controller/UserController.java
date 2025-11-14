package com.dataguy.crudop.controller;

import com.dataguy.crudop.dao.UserDAO;
import com.dataguy.crudop.model.User;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class UserController {

    private final UserDAO dao;
    public UserController(UserDAO dao){
        this.dao = dao;
    }

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("userwa", dao.findAll());
        return "list";
    }

    @GetMapping("/add")
    public String addForm(User user) {
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid User user, BindingResult result) {
        if (result.hasErrors()) {
            return "form";
        }
        if (user.getId() == 0) {
            dao.save(user);
        } else {
            dao.update(user);
        }
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("user", dao.findById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        dao.delete(id);
        return "redirect:/";
    }

}
