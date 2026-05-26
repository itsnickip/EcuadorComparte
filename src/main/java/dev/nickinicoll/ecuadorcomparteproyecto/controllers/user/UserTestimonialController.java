package dev.nickinicoll.ecuadorcomparteproyecto.controllers.user;

import dev.nickinicoll.ecuadorcomparteproyecto.model.dto.TestimonialDTO;
import dev.nickinicoll.ecuadorcomparteproyecto.model.service.TestimonialService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/testimonios")
public class UserTestimonialController {

    private final TestimonialService service;

    public UserTestimonialController(TestimonialService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("testimonials", service.findAll());
        model.addAttribute("testimonialRequest", new TestimonialDTO(null, null, null, null, null));
        return "user/testimonials/list"; // Apunta a templates/user/testimonials/list.html
    }

    @PostMapping
    public String create(@ModelAttribute("testimonialRequest") TestimonialDTO dto) {
        service.create(dto); // Convierte el DTO a entidad y guarda en la BD
        return "redirect:/testimonios?success";
    }
}
