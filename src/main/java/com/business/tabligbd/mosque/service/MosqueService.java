package com.business.tabligbd.mosque.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.mosque.domain.dto.request.MosqueCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.MosqueUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.MosqueDetailsResponse;
import com.business.tabligbd.mosque.domain.dto.response.MosqueResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.mapper.MosqueMapper;
import com.business.tabligbd.mosque.repository.MosqueRepository;
import com.business.tabligbd.mosque.repository.MosqueSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MosqueService {

    private final MosqueRepository mosqueRepository;

    public MosqueService(MosqueRepository mosqueRepository) {
        this.mosqueRepository = mosqueRepository;
    }

    @Transactional(readOnly = true)
    public MosqueDetailsResponse getDetailsById(Long id) {
        // Step 1: Load Mosque + PrayerTimes + TabligInfo + ContactPersons
        Mosque mosque = mosqueRepository.findWithContactsById(id)
                .orElseThrow(() -> new NotFoundException("Mosque not found"));

        // Step 2: Load Facilities into the same instance
        mosqueRepository.findWithFacilitiesById(id);

        // Step 3: Map to DTO (Mapper now finds all lists initialized)
        return MosqueMapper.toDetails(mosque);
    }

    @Transactional
    public MosqueResponse create(MosqueCreateRequest request) {
        Mosque entity = MosqueMapper.toEntity(request);
        Mosque saved = mosqueRepository.save(entity);
        return MosqueMapper.toResponse(saved);
    }

    @Transactional
    public MosqueResponse update(Long id, MosqueUpdateRequest request) {

        Mosque mosque = mosqueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Mosque not found with id: " + id));

        // Update fields
        mosque.setName(request.name());
        mosque.setAddress(request.address());
        mosque.setCity(request.city());
        mosque.setDistrict(request.district());
        mosque.setDescription(request.description());
        mosque.setImam(request.imam());
        mosque.setPhoneNumber(request.phoneNumber());
        mosque.setLatitude(request.latitude());
        mosque.setLongitude(request.longitude());

        // JPA dirty checking will persist automatically
        return MosqueMapper.toResponse(mosque);
    }

    @Transactional(readOnly = true)
    public MosqueResponse getById(Long id) {
        Mosque m = mosqueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Mosque not found: " + id));
        return MosqueMapper.toResponse(m);
    }

    @Transactional(readOnly = true)
    public Page<MosqueDetailsResponse> search(String q, String district, String halka, String city, Pageable pageable) {
        Specification<Mosque> spec = MosqueSpecification.buildSearchSpec(q, district, halka, city);
        Page<Mosque> mosquePage = mosqueRepository.findAll(spec, pageable);
        // 2. Map to Response
        // If you need full details, ensure the mapper is called within @Transactional.
        // To avoid N+1 issues, it's actually better to use the SUBSELECT fix
        // in the Entity class (Option 1 from our previous conversation).
        return mosquePage.map(MosqueMapper::toDetails);
    }

    @Transactional
    public void delete(Long id) {
        if (!mosqueRepository.existsById(id)) {
            throw new EntityNotFoundException("Mosque not found: " + id);
        }
        mosqueRepository.deleteById(id);
    }
}

