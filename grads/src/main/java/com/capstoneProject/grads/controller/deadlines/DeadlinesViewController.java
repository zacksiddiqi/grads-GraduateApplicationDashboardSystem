package com.capstoneProject.grads.controller.deadlines;

import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/deadlines")
public class DeadlinesViewController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @GetMapping
    public String deadlinesList(Model model){

        List<Application> open = new ArrayList<>();
        List<Application> other = new ArrayList<>();

        for (Application a : applicationRepository.findAll()){
            if (a.isOpen()){
                open.add(a);
            }else {
                other.add(a);
            }
        }

        // for open, soonest deadline first, ones w/ no deadline are last
        open.sort(Comparator.comparing(Application::getDeadline,
                Comparator.nullsLast(Comparator.naturalOrder())));
        // for submitted and decided, most recent deadline first, ones w/ no deadlines are last
        other.sort(Comparator.comparing(Application::getDeadline,
                Comparator.nullsLast(Comparator.reverseOrder())));

        model.addAttribute("openApps", open);
        model.addAttribute("otherApps", other);
        model.addAttribute("activePage", "deadlines");
        return "deadlines";
    }

}
