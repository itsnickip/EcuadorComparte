package dev.nickinicoll.ecuadorcomparteproyecto.model.dto;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.ContactRequestPurpose;
import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.ContactRequest;

public record ContactRequestDTO(
        String name,
        String email,
        String telephone,
        ContactRequestPurpose purpose
) {

    public ContactRequest toEntity() {
        ContactRequest entity = new ContactRequest();

        entity.setName(name);
        entity.setEmail(email);
        entity.setTelephone(telephone);
        entity.setPurpose(purpose);

        return entity;
    }
}
