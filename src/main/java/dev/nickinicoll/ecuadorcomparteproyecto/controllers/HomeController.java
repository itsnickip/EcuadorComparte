package dev.nickinicoll.ecuadorcomparteproyecto.controllers;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.NewsState;
import dev.nickinicoll.ecuadorcomparteproyecto.model.service.NewsService;
import dev.nickinicoll.ecuadorcomparteproyecto.model.service.TestimonialService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final NewsService newsService;
    private final TestimonialService testimonialService;

    public HomeController(NewsService newsService, TestimonialService testimonialService) {
        this.newsService = newsService;
        this.testimonialService = testimonialService;
    }

    @GetMapping("/")
    public String getHome(Model model) {
        try {
            model.addAttribute("newsList", newsService.findByState(NewsState.PUBLICADO));
            model.addAttribute("testimonials", testimonialService.findAll());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "index";
    }


    @GetMapping("/sobre-nosotros")
    public String getAbout() {
        return "about";
    }

    @GetMapping("/login")
    public String getLogin() {
        return "auth/logIn";
    }

    @GetMapping("/admin")
    public String getDashboard() {
        return "admin/dashboard";
    }
}
