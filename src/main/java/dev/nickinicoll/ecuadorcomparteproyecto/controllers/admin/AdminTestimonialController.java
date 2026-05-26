package dev.nickinicoll.ecuadorcomparteproyecto.controllers.admin;

import dev.nickinicoll.ecuadorcomparteproyecto.model.dto.TestimonialDTO;
import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.Testimonial;
import dev.nickinicoll.ecuadorcomparteproyecto.model.service.TestimonialService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/admin/testimonials")
public class AdminTestimonialController {

    private final TestimonialService service;

    public AdminTestimonialController(TestimonialService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("testimonials", service.findAll());
        return "admin/testimonials/list"; // templates/admin/testimonials/list.html
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("testimonialRequest", new TestimonialDTO(null, null, null, null, null));
        return "admin/testimonials/create"; // templates/admin/testimonials/create.html
    }

    @PostMapping
    public String create(@ModelAttribute TestimonialDTO dto) {
        service.create(dto);
        return "redirect:/admin/testimonials";
    }

    @GetMapping("/edit/{id}")
    public String editView(@PathVariable Long id, Model model) {
        Optional<Testimonial> result = service.findById(id);
        if (result.isEmpty()) return "error/not-found"; // Testimonio no encontrado
        model.addAttribute("testimonial", result.get());
        return "admin/testimonials/update"; // templates/admin/testimonials/update.html
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute TestimonialDTO dto) {
        try {
            service.update(id, dto);
        } catch (EntityNotFoundException e) {
            return "error/not-found";
        }
        return "redirect:/admin/testimonials";
    }

    @GetMapping("/delete/{id}")
    public String deleteView(@PathVariable Long id, Model model) {
        Optional<Testimonial> result = service.findById(id);
        if (result.isEmpty()) return "error/not-found";
        model.addAttribute("testimonial", result.get());
        return "admin/testimonials/delete"; // templates/admin/testimonials/delete.html
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/testimonials";
    }

}
