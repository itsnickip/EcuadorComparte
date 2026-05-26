package dev.nickinicoll.ecuadorcomparteproyecto.controllers.admin;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.NewsState;
import dev.nickinicoll.ecuadorcomparteproyecto.model.dto.NewsDTO;
import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.News;
import dev.nickinicoll.ecuadorcomparteproyecto.model.service.NewsService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/admin/news")
public class AdminNewsController {

    private final NewsService service;

    public AdminNewsController(NewsService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("newsList", service.findAll());
        return "admin/news/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("newsRequest", new NewsDTO(null, null, null, null, null, null, null));
        model.addAttribute("newsStates", NewsState.values());
        return "admin/news/create";
    }

    @PostMapping
    public String create(@ModelAttribute NewsDTO dto) {
        service.create(dto);
        return "redirect:/admin/news";
    }

    @GetMapping("/edit/{id}")
    public String editView(@PathVariable Long id, Model model) {
        Optional<News> result = service.findById(id);
        if (result.isEmpty()) return "error/not-found";
        model.addAttribute("news", result.get());
        model.addAttribute("newsStates", NewsState.values());
        return "admin/news/update";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute NewsDTO dto) {
        try {
            service.update(id, dto);
        } catch (EntityNotFoundException e) {
            return "error/not-found";
        }
        return "redirect:/admin/news";
    }

    @GetMapping("/delete/{id}")
    public String deleteView(@PathVariable Long id, Model model) {
        Optional<News> result = service.findById(id);
        if (result.isEmpty()) return "error/not-found";
        model.addAttribute("news", result.get());
        return "admin/news/delete";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/news";
    }
}
