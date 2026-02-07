package com.business.tabligbd.bdGeoLocation.api;

import com.business.tabligbd.bdGeoLocation.domain.response.GeoLocationResponse;
import com.business.tabligbd.bdGeoLocation.service.GeoLocationService;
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
@RequestMapping(AppUtils.BASE_URL + "/geo-locations")
public class GeoLocationResource {

    private final GeoLocationService service;

    @GetMapping("/divisions")
    public ResponseEntity<ApiResponse<List<GeoLocationResponse>>> divisions() {
        var data = service.divisions().stream().map(GeoLocationResponse::from).toList();
        return ResponseEntity.ok(ApiResponseBuilder.success(data));
    }

    @GetMapping("/divisions/{divisionCode}/districts")
    public ResponseEntity<ApiResponse<List<GeoLocationResponse>>> districts(@PathVariable String divisionCode) {
        var data = service.districts(divisionCode).stream().map(GeoLocationResponse::from).toList();
        return ResponseEntity.ok(ApiResponseBuilder.success(data));
    }

    @GetMapping("/districts/{districtCode}/upazilas")
    public ResponseEntity<ApiResponse<List<GeoLocationResponse>>> upazilas(@PathVariable String districtCode) {
        var data = service.upazilas(districtCode).stream().map(GeoLocationResponse::from).toList();
        return ResponseEntity.ok(ApiResponseBuilder.success(data));
    }

    @GetMapping("/upazilas/{upazilaCode}/unions")
    public ResponseEntity<ApiResponse<List<GeoLocationResponse>>> unions(@PathVariable String upazilaCode) {
        var data = service.unions(upazilaCode).stream().map(GeoLocationResponse::from).toList();
        return ResponseEntity.ok(ApiResponseBuilder.success(data));
    }

    @GetMapping("/areas/{parentCode}/wards")
    public ResponseEntity<ApiResponse<List<GeoLocationResponse>>> wards(@PathVariable String parentCode) {
        var data = service.wards(parentCode).stream().map(GeoLocationResponse::from).toList();
        return ResponseEntity.ok(ApiResponseBuilder.success(data));
    }
}

