package com.capstoneProject.grads.controller.applications;


import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.entity.Requirement;
import com.capstoneProject.grads.repository.ApplicationRepository;
import com.capstoneProject.grads.repository.RequirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/applications/{appId}")
public class ApplicationsDetailsViewController {
    private static final List<String> DEFAULT_REQUIRMENTS = List.of(
            "Transcript", "Resume", "Personal Essay", "Recommendation Letters",
            "Passport copy", "Bachelors Curriculum Catalog");

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private RequirementRepository requirementRepository;

    @GetMapping("/details")
    public String details(@PathVariable Integer appId, Model model){
        Application app = applicationRepository.findById(appId).orElse(null);
        if(app == null){
            return "redirect:/";
        }
        long remaining = app.getRequirementsCount() - app.getCompletedRequirementsCount();
        Long daysLeft  = app.getDaysLeft();
        String perWeek = "-";
        if (app.isOpen() && daysLeft != null && daysLeft > 0 && remaining > 0){
            perWeek = String.format("%.1f", remaining / (double) daysLeft * 7);
        }

        model.addAttribute("activePage" ,"overview");
        model.addAttribute("app", app);
        model.addAttribute("remaining", remaining);
        model.addAttribute("perWeek", perWeek);
        model.addAttribute("allApps", applicationRepository.findAll());
        return "application-details";
    }

    @PostMapping("/requirements/{id}/toggle")
    public String toggle(@PathVariable Integer appId, @PathVariable Integer id){
        Requirement req = requirementRepository.findById(id).orElse(null);
        if (req != null){
            req.setCompleted(!req.isCompleted());
            req.setCompletedOn(req.isCompleted() ? LocalDate.now() : null);
            requirementRepository.save(req);
        }
        return back(appId);
    }

    @PostMapping("/requirements/add")
    public String add(@PathVariable Integer appId, @RequestParam String name){
        Application app = applicationRepository.findById(appId).orElse(null);
        if (app != null && !name.isBlank()){
            requirementRepository.save(new Requirement(app, name.trim()));
        }
        return back(appId);
    }

    @PostMapping("/requirements/{id}/delete")
    public String delete(@PathVariable Integer appId, @PathVariable Integer id){
        requirementRepository.deleteById(id);
        return back(appId);
    }

    @PostMapping("/requirements/defaults")
    public String addDefaults(@PathVariable Integer appId){
        Application app = applicationRepository.findById(appId).orElse(null);
        if (app == null){
            return "redirect:/";
        }
        for (String name : DEFAULT_REQUIRMENTS){
            addIfMissing(app, name);
        }
        applicationRepository.save(app);
        return back(appId);
    }

    private void addIfMissing(Application app, String name){
        boolean exists = app.getRequirementsList().stream()
                .anyMatch( r -> name.equals(r.getReqType()));
        if(!exists){
            app.getRequirementsList().add(new Requirement(app, name));
        }
    }

    private String back(Integer appId){
        return "redirect:/applications/" + appId + "/details";
    }
}
