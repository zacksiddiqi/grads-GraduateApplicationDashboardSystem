package com.capstoneProject.grads.controller.requirements;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RequirementViewController {

    @GetMapping("/requirements")
    public String requirements(Model model){
        model.addAttribute("activePage", "requirements");
        return "requirements";
    }
}
