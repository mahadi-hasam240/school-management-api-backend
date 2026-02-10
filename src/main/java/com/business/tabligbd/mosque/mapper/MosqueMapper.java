package com.business.tabligbd.mosque.mapper;

import com.business.tabligbd.mosque.domain.dto.ContactPersonDto;
import com.business.tabligbd.mosque.domain.dto.PrayerTimesDto;
import com.business.tabligbd.mosque.domain.dto.TabligInfoDto;
import com.business.tabligbd.mosque.domain.dto.request.MosqueCreateRequest;
import com.business.tabligbd.mosque.domain.dto.response.MosqueDetailsResponse;
import com.business.tabligbd.mosque.domain.dto.response.MosqueResponse;
import com.business.tabligbd.mosque.domain.entity.*;

import java.util.List;
import java.util.stream.Collectors;

public final class MosqueMapper {
    private MosqueMapper() {}

    public static Mosque toEntity(MosqueCreateRequest req) {
        Mosque m = new Mosque();
        m.setName(req.name());
        m.setAddress(req.address());
        m.setCity(req.city());
        m.setDistrict(req.district());
        m.setHalka(req.halka());
        m.setDescription(req.description());
        m.setImam(req.imam());
        m.setPhoneNumber(req.phoneNumber());
        m.setLatitude(req.latitude());
        m.setLongitude(req.longitude());

        if (req.prayerTimes() != null) {
            MosquePrayerTimes pt = new MosquePrayerTimes();
            pt.setFajr(req.prayerTimes().fajr());
            pt.setDhuhr(req.prayerTimes().dhuhr());
            pt.setAsr(req.prayerTimes().asr());
            pt.setMaghrib(req.prayerTimes().maghrib());
            pt.setIsha(req.prayerTimes().isha());
            pt.setJummah(req.prayerTimes().jummah());
            m.setPrayerTimes(pt);
        }

        if (req.tablighInformationMoshjid() != null) {
            var dto = req.tablighInformationMoshjid();
            MosqueTabligInfo ti = new MosqueTabligInfo();
            ti.setFiveKaj(dto.fiveKaj());
            ti.setMaxManStay(dto.maxManStay());
            ti.setIsBuildingConcrete(dto.isBuildingConcrete());
            ti.setIsForeignTabligJatamatCanStay(dto.isForeignTabligJamatCanStay());
            ti.setLanguageTranslator(dto.languageTranslator());
            ti.setPieRoom(dto.pieRoom());
            ti.setBathRoom(dto.bathRoom());
            ti.setToiletCount(dto.toiletCount());
            ti.setHighCommodeToilet(dto.highCommodeToilet());
            ti.setIsAc(dto.isAc());
            ti.setFemaleStayHouses(dto.femaleStayHouses());
            ti.setThreeChillaMember(dto.threeChillaMember());
            ti.setOneChillaMember(dto.oneChillaMember());
            ti.setMosqueTabligMember(dto.moshjidTabligMember());
            ti.setStatus(dto.status());
            ti.setMonthlyMaxJamatTakeWillingly(dto.monthlyMaxJamatTakeWillingly());
            ti.setHelpByTabligMember(dto.helpByTabligMember());
            ti.setEkram(dto.ekram());
            ti.setMaxThreeJamatKhuruj(dto.maxThreeJamatKhuruj());
            ti.setDifferentLanguageCanSpeakFemale(dto.differentLanguageCanSpeakFemale());
            m.setTabligInfo(ti);
        }

        if (req.contactPersons() != null) {
            req.contactPersons().forEach(cpDto -> {
                MosqueContactPerson cp = new MosqueContactPerson();
                cp.setName(cpDto.name());
                cp.setPhone(cpDto.phone());
                cp.setMaxPeriod(cpDto.maxPeriod());
                m.addContactPerson(cp);
            });
        }

        if (req.facilities() != null) {
            req.facilities().forEach(f -> {
                MosqueFacility mf = new MosqueFacility();
                mf.setFacility(f);
                m.addFacility(mf);
            });
        }

        return m;
    }

    public static MosqueResponse toResponse(Mosque m) {
        return new MosqueResponse(
                m.getId(),
                m.getName(),
                m.getAddress(),
                m.getCity(),
                m.getDistrict(),
                m.getHalka(),
                m.getDescription(),
                m.getImam(),
                m.getPhoneNumber(),
                m.getLatitude(),
                m.getLongitude()
        );
    }

    // details
    public static MosqueDetailsResponse toDetails(Mosque m) {
        return new MosqueDetailsResponse(
                m.getId(),
                m.getName(),
                m.getAddress(),
                m.getCity(),
                m.getDistrict(),
                m.getDescription(),
                m.getImam(),
                m.getPhoneNumber(),
                m.getLatitude(),
                m.getLongitude(),
                mapPrayerTimes(m.getPrayerTimes()),
                mapTabligh(m.getTabligInfo()),
                mapContacts(m.getContactPersons()),
                mapFacilities(m.getFacilities())
        );
    }

    private static MosqueDetailsResponse.PrayerTimesDto mapPrayerTimes(MosquePrayerTimes pt) {
        if (pt == null) return null;
        return new MosqueDetailsResponse.PrayerTimesDto(
                pt.getFajr(),
                pt.getDhuhr(),
                pt.getAsr(),
                pt.getMaghrib(),
                pt.getIsha(),
                pt.getJummah()
        );
    }

    private static MosqueDetailsResponse.TablighInfoDto mapTabligh(MosqueTabligInfo t) {
        if (t == null) return null;
        return new MosqueDetailsResponse.TablighInfoDto(
                t.getFiveKaj(),
                t.getMaxManStay(),
                t.getIsBuildingConcrete(),
                t.getIsForeignTabligJatamatCanStay(),
                t.getLanguageTranslator(),
                t.getPieRoom(),
                t.getBathRoom(),
                t.getToiletCount(),
                t.getHighCommodeToilet(),
                t.getIsAc(),
                t.getFemaleStayHouses(),
                t.getThreeChillaMember(),
                t.getOneChillaMember(),
                t.getMosqueTabligMember(),
                t.getStatus(),
                t.getMonthlyMaxJamatTakeWillingly(),
                t.getHelpByTabligMember(),
                t.getEkram(),
                t.getMaxThreeJamatKhuruj(),
                t.getDifferentLanguageCanSpeakFemale()
        );
    }

    private static List<MosqueDetailsResponse.ContactPersonDto> mapContacts(List<MosqueContactPerson> cps) {
        if (cps == null) return List.of();
        return cps.stream()
                .map(cp -> new MosqueDetailsResponse.ContactPersonDto(
                        cp.getId(),
                        cp.getName(),
                        cp.getPhone(),
                        cp.getMaxPeriod()
                ))
                .toList();
    }

    private static List<MosqueDetailsResponse.FacilityDto> mapFacilities(List<MosqueFacility> fs) {
        if (fs == null) return List.of();
        return fs.stream()
                .map(f -> new MosqueDetailsResponse.FacilityDto(
                        f.getId(),
                        f.getFacility()
                ))
                .toList();
    }
}

