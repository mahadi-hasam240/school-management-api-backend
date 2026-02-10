package com.business.tabligbd.bdGeoLocation.api;

import com.business.tabligbd.bdGeoLocation.domain.response.GeoItemResponse;
import com.business.tabligbd.bdGeoLocation.service.GeoService;
import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.utils.AppUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/geo")
public class GeoResource {

    private final GeoService geoService;

    @GetMapping("/divisions")
    public ResponseEntity<ApiResponse<List<GeoItemResponse>>> divisions() {
        return ResponseEntity.ok(ApiResponseBuilder.success(geoService.divisions()));
    }

    @GetMapping("/divisions/{divisionId}/districts")
    public ResponseEntity<ApiResponse<List<GeoItemResponse>>> districts(@PathVariable Long divisionId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(geoService.districts(divisionId)));
    }

    @GetMapping("/districts/{districtId}/upazilas")
    public ResponseEntity<ApiResponse<List<GeoItemResponse>>> upazilas(@PathVariable Long districtId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(geoService.upazilas(districtId)));
    }

    @GetMapping("/upazilas/{upazilaId}/unions")
    public ResponseEntity<ApiResponse<List<GeoItemResponse>>> unions(@PathVariable Long upazilaId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(geoService.unions(upazilaId)));
    }

    @GetMapping("/districts/{districtId}/city-corporations")
    public ResponseEntity<ApiResponse<List<GeoItemResponse>>> cityCorps(@PathVariable Long districtId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(geoService.cityCorps(districtId)));
    }

    @GetMapping("/unions/{unionId}/wards")
    public ResponseEntity<ApiResponse<List<GeoItemResponse>>> unionWards(@PathVariable Long unionId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(geoService.unionWards(unionId)));
    }

    @GetMapping("/city-corporations/{cityCorpId}/wards")
    public ResponseEntity<ApiResponse<List<GeoItemResponse>>> cityWards(@PathVariable Long cityCorpId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(geoService.cityWards(cityCorpId)));
    }
}

