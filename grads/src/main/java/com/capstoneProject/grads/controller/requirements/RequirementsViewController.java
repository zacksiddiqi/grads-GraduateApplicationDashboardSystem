package com.capstoneProject.grads.controller.requirements;

import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.entity.Requirement;
import com.capstoneProject.grads.repository.ApplicationRepository;
import com.capstoneProject.grads.repository.RequirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.*;

@Controller
@RequestMapping("/requirements")
public class RequirementsViewController {

    public record RequirementRow(String name, List<Requirement> cells){}

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private RequirementRepository requirementRepository;

    @GetMapping
    public String list(Model model){
        //columns = applications, closest deadline first, no deadline last
        List<Application> apps = new ArrayList<>(applicationRepository.findAll());
        apps.sort(Comparator.comparing(Application::getDeadline,
                Comparator.nullsLast(Comparator.<LocalDate>naturalOrder())));

        //rows: every distinct requirement name, first appearance order
        Set<String> reqNames = new LinkedHashSet<>();
        for (Application a : apps){
            for (Requirement r : a.getRequirementsList()){
                if (r.getReqType() != null){
                    reqNames.add(r.getReqType());
                }
            }
        }

        List<RequirementRow> rows = new ArrayList<>();
        for (String name : reqNames){
            List<Requirement> cells = new ArrayList<>();
            for (Application a : apps){
                Requirement match = a.getRequirementsList().stream()
                        .filter(r -> name.equals(r.getReqType()))
                        .findFirst()
                        .orElse(null);
                cells.add(match);
            }
            rows.add(new RequirementRow(name, cells));
        }

        model.addAttribute("apps", apps);
        model.addAttribute("rows", rows);
        model.addAttribute("activePage", "requirements");
        return "requirements";

    }

    @PostMapping("/{id}/toggle")
    public String toggle(@PathVariable Integer id){
        Requirement req = requirementRepository.findById(id).orElse(null);
        if(req != null){
            req.setCompleted(!req.isCompleted());
            req.setCompletedOn(req.isCompleted() ? LocalDate.now() : null);
            requirementRepository.save(req);
        }
        return "redirect:/requirements";
    }

}
