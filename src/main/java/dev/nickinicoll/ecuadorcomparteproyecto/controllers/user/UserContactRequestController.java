package dev.nickinicoll.ecuadorcomparteproyecto.controllers.user;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.ContactRequestPurpose;
import dev.nickinicoll.ecuadorcomparteproyecto.model.dto.ContactRequestDTO;
import dev.nickinicoll.ecuadorcomparteproyecto.model.service.ContactRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/contacto")
public class UserContactRequestController {

    private final ContactRequestService service;

    public UserContactRequestController(ContactRequestService service) {
        this.service = service;
    }

    @GetMapping
    public String getContactTemplate(Model model) {
        model.addAttribute("contactRequest", new ContactRequestDTO("", "", "", null));
        model.addAttribute("finalidades", ContactRequestPurpose.values());
        return "user/contact";
    }

    @PostMapping
    public String sendContactRequest(@ModelAttribute("contactRequest") ContactRequestDTO dto) {
        service.create(dto);
        return "redirect:/contacto?success";
    }

}
