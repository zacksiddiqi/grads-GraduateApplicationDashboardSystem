package com.capstoneProject.grads.controller.documents;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DocumentsViewController {

    @GetMapping("documents")
    public String documents(Model model){
        model.addAttribute("activePage", "documents");
        return "documents";
    }
}
