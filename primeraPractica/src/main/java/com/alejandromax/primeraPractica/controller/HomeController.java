package com.alejandromax.primeraPractica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class HomeController {

    @Autowired
    private InMemoryUserDetailsManager userDetailsManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(Model model, Principal principal) {
        model.addAttribute("username", principal.getName());
        return "home";
    }

    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/home";
    }

    @GetMapping("/biografia")
    public String biografia(Model model) {
        model.addAttribute("titulo", "Mi Biografía");
        model.addAttribute("descripcion", "En mis tiempos libres me encuentro en la cancha de voley practicando o sumergido en videojuegos que destacan por tener historias de fondo profundas y de las que envuelven. Disfruto de la buena música, siendo un fiel admirador de la voz y el sentimiento de José José, lo cual me motiva a menudo a cantar y compartir mi pasión por la música. Valoro enormemente el tiempo de calidad con mis amigos y una buena bebida energética para mantener el ritmo. Mi filosofía de vida es sencilla: vivir tranquilo, enfocado en mis metas y rodeado de las personas que hacen que cada momento cuente.");
        return "biografia";
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@RequestParam String username, @RequestParam String password) {
        UserDetails newUser = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .roles("USER")
                .build();

        userDetailsManager.createUser(newUser);
        return "redirect:/login?registered=true";
    }
}