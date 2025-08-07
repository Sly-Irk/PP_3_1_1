package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.User;
import web.service.UserService;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String redirectToUsers() {
        return "redirect:/users";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @GetMapping("/addUser")
    public String addUser(Model model) {
        model.addAttribute("user", new User());
        return "form";
    }

    @PostMapping("/saveUser")
    public String saveUser(User user) {
        userService.saveUser(user);
        return "redirect:/users";
    }

    @PostMapping("/updUser")
    public String updUser(User user) {
        userService.saveUser(user);
        return "redirect:/users";
    }

    @GetMapping("/updInfo")
    public String updinfo(@RequestParam("userId") int id, Model model) {
        model.addAttribute("user", userService.getUser(id));
        return "form";
    }

    @RequestMapping("/delUser")
    public String delUser(@RequestParam("userId") int id) {
        userService.delUser(id);
        return "redirect:/users";
    }
}