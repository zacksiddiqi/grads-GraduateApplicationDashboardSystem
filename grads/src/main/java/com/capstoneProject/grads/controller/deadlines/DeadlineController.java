package com.capstoneProject.grads.controller.deadlines;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DeadlineController {

    @GetMapping("/deadlines")
    public String deadlines(Model model){
        model.addAttribute("activePage", "deadlines");
        return "deadlines";
    }

}
