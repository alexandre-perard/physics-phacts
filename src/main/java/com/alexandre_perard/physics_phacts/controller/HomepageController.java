package com.alexandre_perard.physics_phacts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomepageController {

    @GetMapping(path = "/")
    public String index() {
        return "homepage";
    }

}
