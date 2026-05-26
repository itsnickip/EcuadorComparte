package dev.nickinicoll.ecuadorcomparteproyecto.model.repository;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.ContactRequestPurpose;
import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.ContactRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRequestRepository extends JpaRepository<ContactRequest,Long> {

    List<ContactRequest> findByPurpose(ContactRequestPurpose finalidad);
}
