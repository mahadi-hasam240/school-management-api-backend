package com.business.tabligbd.bdGeoLocation.service;

import com.business.tabligbd.bdGeoLocation.domain.response.GeoItemResponse;
import com.business.tabligbd.bdGeoLocation.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GeoService {
    private final BdDivisionRepo divisionRepo;
    private final BdDistrictRepo districtRepo;
    private final BdUpazilaRepo upazilaRepo;
    private final BdUnionRepo unionRepo;
    private final BdCityCorpRepo cityCorpRepo;
    private final BdWardRepo wardRepo;

    public List<GeoItemResponse> divisions() {
        return divisionRepo.findAll(Sort.by("nameEn")).stream()
                .map(d -> new GeoItemResponse(d.getId(), d.getNameEn(), d.getNameBn()))
                .toList();
    }

    public List<GeoItemResponse> districts(Long divisionId) {
        return districtRepo.findByDivision_IdOrderByNameEnAsc(divisionId).stream()
                .map(d -> new GeoItemResponse(d.getId(), d.getNameEn(), d.getNameBn()))
                .toList();
    }

    public List<GeoItemResponse> upazilas(Long districtId) {
        return upazilaRepo.findByDistrict_IdOrderByNameEnAsc(districtId).stream()
                .map(u -> new GeoItemResponse(u.getId(), u.getNameEn(), u.getNameBn()))
                .toList();
    }

    public List<GeoItemResponse> unions(Long upazilaId) {
        return unionRepo.findByUpazila_IdOrderByNameEnAsc(upazilaId).stream()
                .map(u -> new GeoItemResponse(u.getId(), u.getNameEn(), u.getNameBn()))
                .toList();
    }

    public List<GeoItemResponse> cityCorps(Long districtId) {
        return cityCorpRepo.findByDistrict_IdOrderByNameEnAsc(districtId).stream()
                .map(c -> new GeoItemResponse(c.getId(), c.getNameEn(), c.getNameBn()))
                .toList();
    }

    public List<GeoItemResponse> unionWards(Long unionId) {
        return wardRepo.findByUnion_IdOrderByWardNoAsc(unionId).stream()
                .map(w -> new GeoItemResponse(w.getId(), w.getNameEn(), w.getNameBn()))
                .toList();
    }

    public List<GeoItemResponse> cityWards(Long cityCorpId) {
        return wardRepo.findByCityCorporation_IdOrderByWardNoAsc(cityCorpId).stream()
                .map(w -> new GeoItemResponse(w.getId(), w.getNameEn(), w.getNameBn()))
                .toList();
    }
}

