package com.capstoneProject.grads.controller;


import com.capstoneProject.grads.entity.AppUser;
import com.capstoneProject.grads.entity.Application;
import com.capstoneProject.grads.entity.ApplicationStatus;
import com.capstoneProject.grads.repository.AppUserRepository;
import com.capstoneProject.grads.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.security.Principal;
import java.util.List;

@Controller
public class HomeViewController {


    private final ApplicationRepository applicationRepository;

    @Autowired
    private AppUserRepository appUserRepository;

    public HomeViewController(ApplicationRepository applicationRepository){
        this.applicationRepository = applicationRepository;
    }

    @GetMapping("/")
    public String overview(@RequestParam(defaultValue = "all")String route,
                           @RequestParam(defaultValue = "all") String status,
                           Model model, Principal principal){

        AppUser user = appUserRepository.findByEmail(principal.getName()).orElseThrow();

        List<Application> all = applicationRepository.findByUserId(user.getId(), Sort.by("id"));
        //Filter home page application cards
        List<Application> shown = all.stream()
                .filter(a -> route.equals("all")
                        || (a.getRoute() != null && a.getRoute().name().equals(route)))
                .filter(a -> status.equals("all")
                        || (a.getStatus() != null && a.getStatus().name().equals(status)))
                .toList();

        Application nextApp = applicationRepository
                .findByStatusInOrderByDeadlineAsc(
                        List.of(ApplicationStatus.not_started, ApplicationStatus.in_progress))
                .stream()
                .filter(a -> a.getUser() != null && a.getUser().getId().equals(user.getId()))
                .filter(a -> a.getDaysLeft() != null && a.getDaysLeft() >= 0)
                .findFirst()
                .orElse(null);

        // "decided or submitted" for the intake progress card
        long sentCount = all.stream()
                .filter(a -> a.getStatus() != ApplicationStatus.not_started
                                    && a.getStatus() != ApplicationStatus.in_progress)
                .count();
        int totalCount = all.size();
        int percent = totalCount == 0 ? 0 : (int) Math.round(sentCount * 100.0 / totalCount);

        String email = user.getEmail();
        String displayName = email.contains("@") ? email.substring(0, email.indexOf('@')) : email;

        model.addAttribute("username", displayName);
        model.addAttribute("active", "overview");
        model.addAttribute("apps", shown);
        model.addAttribute("nextApp", nextApp);
        model.addAttribute("sentCount",sentCount);
        model.addAttribute("totalCount", all.size());
        model.addAttribute("percent", percent);
        model.addAttribute("route", route);
        model.addAttribute("status", status);

        return "homepage";
    }
}
