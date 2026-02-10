package com.business.tabligbd.mosque.domain.dto.response;

public record TablighInfoResponse(
        Long mosqueId,

        String fiveKaj,
        String maxManStay,
        String isBuildingConcrete,
        String isForeignTabligJatamatCanStay,
        String languageTranslator,

        Integer pieRoom,
        Integer bathRoom,
        Integer toiletCount,

        String highCommodeToilet,
        String isAc,
        String femaleStayHouses,

        Integer threeChillaMember,
        Integer oneChillaMember,

        String mosqueTabligMember,
        String status,

        String monthlyMaxJamatTakeWillingly,
        String helpByTabligMember,
        String ekram,
        String maxThreeJamatKhuruj,

        String differentLanguageCanSpeakFemale
) {}

