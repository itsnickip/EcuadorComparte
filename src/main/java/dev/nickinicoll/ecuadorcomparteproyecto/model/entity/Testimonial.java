package dev.nickinicoll.ecuadorcomparteproyecto.model.entity;

import dev.nickinicoll.ecuadorcomparteproyecto.model.dto.TestimonialDTO;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "testimonials")
public class Testimonial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre completo de la persona — campo obligatorio
    @Column(nullable = false)
    private String name;

    // URL de la foto de perfil — campo obligatorio para mostrar la imagen en la tarjeta
    @Column(name = "photo_url", nullable = false, length = 2048)
    private String photoUrl;

    // URL de Instagram — opcional, se muestra solo si está presente
    @Column(name = "instagram_url")
    private String instagramUrl;

    // URL de Facebook — opcional, se muestra solo si está presente
    @Column(name = "facebook_url")
    private String facebookUrl;

    // Mensaje o testimonio redactado por la persona — máximo 500 caracteres
    @Column(name = "message", length = 1000)
    private String message;

    // Fecha y hora de creación — se asigna automáticamente al guardar, no se puede modificar
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime creationDate;

    // Constructor vacío requerido por JPA
    public Testimonial() {}

    // ── Getters y Setters ──────────────────────────────────────────────────────

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public String getInstagramUrl() { return instagramUrl; }
    public void setInstagramUrl(String instagramUrl) { this.instagramUrl = instagramUrl; }

    public String getFacebookUrl() { return facebookUrl; }
    public void setFacebookUrl(String facebookUrl) { this.facebookUrl = facebookUrl; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getCreationDate() { return creationDate; }

    /**
     Actualiza los campos de esta entidad con los datos del DTO.
     Se usa en el servicio al editar un testimonio existente.
     */
    public void replaceFieldsWith(TestimonialDTO dto) {
        setName(dto.name());
        setPhotoUrl(dto.photoUrl());
        setInstagramUrl(dto.instagramUrl());
        setFacebookUrl(dto.facebookUrl());
        setMessage(dto.message());
    }
}
