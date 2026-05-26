package dev.nickinicoll.ecuadorcomparteproyecto.model.repository;

import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestimonialRepository extends JpaRepository<Testimonial,Long> {
}
