package com.business.tabligbd.mosque.mapper;

import com.business.tabligbd.mosque.domain.dto.request.TablighInfoUpsertRequest;
import com.business.tabligbd.mosque.domain.dto.response.TablighInfoResponse;
import com.business.tabligbd.mosque.domain.entity.MosqueTabligInfo;

public final class TablighInfoMapper {
    private TablighInfoMapper() {}

    public static void apply(MosqueTabligInfo e, TablighInfoUpsertRequest r) {
        e.setFiveKaj(r.fiveKaj());
        e.setMaxManStay(r.maxManStay());
        e.setIsBuildingConcrete(r.isBuildingConcrete());
        e.setIsForeignTabligJatamatCanStay(r.isForeignTabligJatamatCanStay());
        e.setLanguageTranslator(r.languageTranslator());

        e.setPieRoom(r.pieRoom());
        e.setBathRoom(r.bathRoom());
        e.setToiletCount(r.toiletCount());

        e.setHighCommodeToilet(r.highCommodeToilet());
        e.setIsAc(r.isAc());
        e.setFemaleStayHouses(r.femaleStayHouses());

        e.setThreeChillaMember(r.threeChillaMember());
        e.setOneChillaMember(r.oneChillaMember());

        e.setMosqueTabligMember(r.mosqueTabligMember());
        e.setStatus(r.status());

        e.setMonthlyMaxJamatTakeWillingly(r.monthlyMaxJamatTakeWillingly());
        e.setHelpByTabligMember(r.helpByTabligMember());
        e.setEkram(r.ekram());
        e.setMaxThreeJamatKhuruj(r.maxThreeJamatKhuruj());

        e.setDifferentLanguageCanSpeakFemale(r.differentLanguageCanSpeakFemale());
    }

    public static TablighInfoResponse toResponse(MosqueTabligInfo e) {
        return new TablighInfoResponse(
                e.getMosqueId(),

                e.getFiveKaj(),
                e.getMaxManStay(),
                e.getIsBuildingConcrete(),
                e.getIsForeignTabligJatamatCanStay(),
                e.getLanguageTranslator(),

                e.getPieRoom(),
                e.getBathRoom(),
                e.getToiletCount(),

                e.getHighCommodeToilet(),
                e.getIsAc(),
                e.getFemaleStayHouses(),

                e.getThreeChillaMember(),
                e.getOneChillaMember(),

                e.getMosqueTabligMember(),
                e.getStatus(),

                e.getMonthlyMaxJamatTakeWillingly(),
                e.getHelpByTabligMember(),
                e.getEkram(),
                e.getMaxThreeJamatKhuruj(),

                e.getDifferentLanguageCanSpeakFemale()
        );
    }
}

