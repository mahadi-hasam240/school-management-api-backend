package com.business.tabligbd.bdGeoLocation.service;

import com.business.tabligbd.bdGeoLocation.domain.entity.GeoLocation;
import com.business.tabligbd.bdGeoLocation.repository.GeoLocationRepository;
import com.business.tabligbd.common.enums.GeoLocationType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GeoLocationService {

    private final GeoLocationRepository repo;

    public List<GeoLocation> divisions() {
        return repo.findAllByTypeOrderByNameEnAsc(GeoLocationType.DIVISION);
    }

    public List<GeoLocation> districts(String divisionCode) {
        return repo.findAllByParent_CodeAndTypeOrderByNameEnAsc(divisionCode, GeoLocationType.DISTRICT);
    }

    public List<GeoLocation> upazilas(String districtCode) {
        // if you later split THANA vs UPAZILA, change this accordingly
        return repo.findAllByParent_CodeAndTypeOrderByNameEnAsc(districtCode, GeoLocationType.UPAZILA_OR_THANA);
    }

    public List<GeoLocation> unions(String upazilaCode) {
        return repo.findAllByParent_CodeAndTypeOrderByNameEnAsc(upazilaCode, GeoLocationType.UNION);
    }

    public List<GeoLocation> wards(String unionOrCityAreaCode) {
        return repo.findAllByParent_CodeAndTypeOrderByNameEnAsc(unionOrCityAreaCode, GeoLocationType.WARD);
    }
}

