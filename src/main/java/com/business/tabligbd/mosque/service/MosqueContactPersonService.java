package com.business.tabligbd.mosque.service;

import com.business.tabligbd.mosque.domain.dto.request.ContactPersonCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.ContactPersonUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.ContactPersonResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.domain.entity.MosqueContactPerson;
import com.business.tabligbd.mosque.mapper.ContactPersonMapper;
import com.business.tabligbd.mosque.repository.MosqueContactPersonRepository;
import com.business.tabligbd.mosque.repository.MosqueRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MosqueContactPersonService {

    private final MosqueRepository mosqueRepository;
    private final MosqueContactPersonRepository contactRepository;

    public MosqueContactPersonService(MosqueRepository mosqueRepository,
                                      MosqueContactPersonRepository contactRepository) {
        this.mosqueRepository = mosqueRepository;
        this.contactRepository = contactRepository;
    }

    @Transactional
    public ContactPersonResponse create(Long mosqueId, ContactPersonCreateRequest req) {
        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new EntityNotFoundException("Mosque not found: " + mosqueId));

        MosqueContactPerson saved = contactRepository.save(ContactPersonMapper.toEntity(mosque, req));
        return ContactPersonMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public ContactPersonResponse getById(Long mosqueId, Long contactId) {
        MosqueContactPerson cp = contactRepository.findById(contactId)
                .orElseThrow(() -> new EntityNotFoundException("Contact person not found: " + contactId));

        if (!cp.getMosque().getId().equals(mosqueId)) {
            throw new EntityNotFoundException("Contact person " + contactId + " not found under mosque " + mosqueId);
        }
        return ContactPersonMapper.toResponse(cp);
    }

    @Transactional(readOnly = true)
    public Page<ContactPersonResponse> list(Long mosqueId, Pageable pageable) {
        return contactRepository.findByMosque_Id(mosqueId, pageable)
                .map(ContactPersonMapper::toResponse);
    }

    @Transactional
    public ContactPersonResponse update(Long mosqueId, Long contactId, ContactPersonUpdateRequest req) {
        MosqueContactPerson cp = contactRepository.findById(contactId)
                .orElseThrow(() -> new EntityNotFoundException("Contact person not found: " + contactId));

        if (!cp.getMosque().getId().equals(mosqueId)) {
            throw new EntityNotFoundException("Contact person " + contactId + " not found under mosque " + mosqueId);
        }

        ContactPersonMapper.applyUpdate(cp, req);
        return ContactPersonMapper.toResponse(cp); // managed entity, auto flush
    }

    @Transactional
    public void delete(Long mosqueId, Long contactId) {
        if (!contactRepository.existsByIdAndMosque_Id(contactId, mosqueId)) {
            throw new EntityNotFoundException("Contact person " + contactId + " not found under mosque " + mosqueId);
        }
        contactRepository.deleteById(contactId);
    }

}

