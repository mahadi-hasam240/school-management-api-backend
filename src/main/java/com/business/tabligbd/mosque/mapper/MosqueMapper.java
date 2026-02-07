package com.business.tabligbd.mosque.mapper;

import com.business.tabligbd.mosque.domain.dto.ContactPersonDto;
import com.business.tabligbd.mosque.domain.dto.PrayerTimesDto;
import com.business.tabligbd.mosque.domain.dto.TabligInfoDto;
import com.business.tabligbd.mosque.domain.dto.request.MosqueCreateRequest;
import com.business.tabligbd.mosque.domain.dto.response.MosqueResponse;
import com.business.tabligbd.mosque.domain.entity.*;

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
        PrayerTimesDto pt = null;
        if (m.getPrayerTimes() != null) {
            var p = m.getPrayerTimes();
            pt = new PrayerTimesDto(p.getFajr(), p.getDhuhr(), p.getAsr(), p.getMaghrib(), p.getIsha(), p.getJummah());
        }

        TabligInfoDto ti = null;
        if (m.getTabligInfo() != null) {
            var t = m.getTabligInfo();
            ti = new TabligInfoDto(
                    t.getFiveKaj(), t.getMaxManStay(), t.getIsBuildingConcrete(),
                    t.getIsForeignTabligJatamatCanStay(), t.getLanguageTranslator(),
                    t.getPieRoom(), t.getBathRoom(), t.getToiletCount(),
                    t.getHighCommodeToilet(), t.getIsAc(), t.getFemaleStayHouses(),
                    t.getThreeChillaMember(), t.getOneChillaMember(),
                    t.getMosqueTabligMember(), t.getStatus(),
                    t.getMonthlyMaxJamatTakeWillingly(), t.getHelpByTabligMember(), t.getEkram(),
                    t.getMaxThreeJamatKhuruj(), t.getDifferentLanguageCanSpeakFemale()
            );
        }

        var facilities = m.getFacilities().stream().map(MosqueFacility::getFacility).toList();

        var contacts = m.getContactPersons().stream()
                .map(cp -> new ContactPersonDto(cp.getName(), cp.getPhone(), cp.getMaxPeriod()))
                .collect(Collectors.toList());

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
                m.getLongitude(),
                pt,
                ti,
                facilities,
                contacts,
                m.getCreatedAt(),
                m.getUpdatedAt()
        );
    }
}

