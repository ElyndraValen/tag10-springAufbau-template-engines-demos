package com.javafleet.demo.controller;

import com.javafleet.demo.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PersonController {
    
    private final PersonService personService;
    
    public PersonController(PersonService personService) {
        this.personService = personService;
    }
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("persons", personService.getAllPersons());
        model.addAttribute("engine", "Groovy Templates");
        return "persons";
    }
}
