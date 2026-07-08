package com.universite.reclamation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

   // @GetMapping("/login")
   // public String login() {
    //    return "auth/login";
   // }

   // @GetMapping("/dashboard")
   // public String dashboard(Model model) {
   //     model.addAttribute("totalReclamations", 0);
   //     model.addAttribute("reclamationsEnAttente", 0);
   //     model.addAttribute("reclamationsTraitees", 0);
     //   model.addAttribute("reclamationsRejetees", 0);
       // return "dashboard";
   // }
}