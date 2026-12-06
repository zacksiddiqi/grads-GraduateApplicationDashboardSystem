package com.capstoneProject.grads.controller.documents;

import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.entity.Document;
import com.capstoneProject.grads.repository.ApplicationRepository;
import com.capstoneProject.grads.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/documents")
public class DocumentsViewController {

    //Dependency injection
    //Bean
    //Field injection

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @GetMapping
    public String docsList(@RequestParam(required = false) Integer appId, Model model){
        List<Document> docs = new ArrayList<>();
        for (Document d : documentRepository.findAll()){
            if (appId == null || d.getApplication().getId().equals(appId)){
                docs.add(d);
            }
        }
        model.addAttribute("docs", docs);
        model.addAttribute("apps", applicationRepository.findAll());
        model.addAttribute("filterAppId", appId);
        model.addAttribute("activePage", "documents");
        return "documents";
    }

    @PostMapping("/add")
    public String add (@RequestParam Integer applicationId,
                       @RequestParam String docType,
                       @RequestParam(required = false) String version,
                       @RequestParam(required = false) String filePath) {
        Application app = applicationRepository.findById(applicationId).orElse(null);
        if (app != null && !docType.isBlank()){
            documentRepository.save(new Document(app, docType.trim(), clean(version), clean(filePath)));
        }
        return "redirect:/documents";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Integer id,
                         @RequestParam String docType,
                         @RequestParam(required = false) String version,
                         @RequestParam(required = false) String filePath) {
        Document doc = documentRepository.findById(id).orElse(null);
        if (doc != null && !docType.isBlank()){
            doc.setDocType(docType.trim());
            doc.setVersion(clean(version));
            doc.setFile_path(clean(filePath));

            documentRepository.save(doc);
        }
        return "redirect:/documents";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id){
        documentRepository.deleteById(id);
        return "redirect:/documents";
    }

    private String clean(String s){
        return (s == null || s.isBlank()) ? null : s.trim();
    }


}
