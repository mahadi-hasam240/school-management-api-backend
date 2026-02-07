package com.business.tabligbd.varsity.mapper;

import com.business.tabligbd.varsity.domain.dto.VarsityContactPersonDto;
import com.business.tabligbd.varsity.domain.dto.request.VarsityCreateRequest;
import com.business.tabligbd.varsity.domain.dto.request.VarsityUpdateRequest;
import com.business.tabligbd.varsity.domain.dto.response.VarsityResponse;
import com.business.tabligbd.varsity.domain.entity.Varsity;
import com.business.tabligbd.varsity.domain.entity.VarsityContactPerson;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class VarsityMapper {
    private VarsityMapper() {}

    public static Varsity toEntity(VarsityCreateRequest req) {
        Varsity v = new Varsity();
        v.setName(req.name());
        v.setLocation(req.location());
        v.setAddress(req.address());
        v.setTabligMemberCount(req.tabligMemberCount());
        v.setDistrictId(req.districtId());

        if (req.contactPersons() != null) {
            req.contactPersons().forEach(cpDto -> {
                VarsityContactPerson cp = new VarsityContactPerson();
                cp.setName(cpDto.name());
                cp.setPhone(cpDto.phone());
                cp.setEmail(cpDto.email());
                cp.setDesignation(cpDto.designation());
                v.addContactPerson(cp);
            });
        }

        return v;
    }

    public static void updateEntity(Varsity v, VarsityUpdateRequest req) {
        v.setName(req.name());
        v.setLocation(req.location());
        v.setAddress(req.address());
        v.setTabligMemberCount(req.tabligMemberCount());
        v.setDistrictId(req.districtId());

        // Clear existing contact persons and add new ones
        v.clearContactPersons();
        if (req.contactPersons() != null) {
            req.contactPersons().forEach(cpDto -> {
                VarsityContactPerson cp = new VarsityContactPerson();
                cp.setName(cpDto.name());
                cp.setPhone(cpDto.phone());
                cp.setEmail(cpDto.email());
                cp.setDesignation(cpDto.designation());
                v.addContactPerson(cp);
            });
        }
    }

    public static VarsityResponse toResponse(Varsity v) {
        List<VarsityContactPersonDto> contactPersons = v.getContactPersons() != null
                ? v.getContactPersons().stream()
                    .map(cp -> new VarsityContactPersonDto(
                            cp.getName(),
                            cp.getPhone(),
                            cp.getEmail(),
                            cp.getDesignation()
                    ))
                    .collect(Collectors.toList())
                : Collections.emptyList();

        return new VarsityResponse(
                v.getId(),
                v.getName(),
                v.getLocation(),
                v.getAddress(),
                v.getTabligMemberCount(),
                v.getDistrictId(),
                contactPersons,
                v.getCreatedAt(),
                v.getUpdatedAt()
        );
    }
}
