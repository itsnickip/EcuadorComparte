package dev.nickinicoll.ecuadorcomparteproyecto.model.dto;

import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.Testimonial;

public record TestimonialDTO(
        String name,
        String photoUrl,
        String instagramUrl,
        String facebookUrl,
        String message

) {
    public Testimonial toEntity() {
        Testimonial testimonial = new Testimonial();
        testimonial.setName(name);
        testimonial.setPhotoUrl(photoUrl);
        testimonial.setInstagramUrl(instagramUrl);
        testimonial.setFacebookUrl(facebookUrl);
        testimonial.setMessage(message);
        return testimonial;
    }
}
