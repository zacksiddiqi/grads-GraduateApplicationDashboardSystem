package com.capstoneProject.grads.controller.recommenders;

import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.entity.Recommender;
import com.capstoneProject.grads.repository.ApplicationRepository;
import com.capstoneProject.grads.repository.RecommenderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/recommenders")
public class RecommenderViewController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    RecommenderRepository recommenderRepository;

    @GetMapping
    public String list(Model model){
        model.addAttribute("activePage", "recommenders");
        model.addAttribute("apps", applicationRepository.findAll(Sort.by("id")));
        return "recommenders";
    }

    @PostMapping("/add")
    public String add(@RequestParam Integer applicationId,
                      @RequestParam String name,
                      @RequestParam(required = false) String role,
                      @RequestParam(required = false) String email){
        Application app = applicationRepository.findById(applicationId).orElse(null);
        if (app != null && !name.isBlank()){
            recommenderRepository.save(new Recommender(app, name.trim(), email, role));
        }
        return "redirect:/recommenders#app-" + applicationId;
    }

    @PostMapping("/{id}/next")
    public String nextStatus(@PathVariable Integer id){
        Recommender rec = recommenderRepository.findById(id).orElse(null);
        if (rec == null){
            return "redirect:/recommenders";
        }
        rec.setLetterStatus(rec.getLetterStatus().next());
        recommenderRepository.save(rec);
        return "redirect:/recommenders#app-" + rec.getApplication().getId();
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id){
        Recommender rec = recommenderRepository.findById(id).orElse(null);
        if (rec == null){
            return "redirect:/recommenders";
        }
        Integer appId = rec.getApplication().getId();
        recommenderRepository.delete(rec);
        return "redirect:/recommenders#app-" + appId;
    }

}
