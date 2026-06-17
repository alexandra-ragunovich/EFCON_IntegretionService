package com.integretion_service.integretion_service.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class TravelAdviceResponse {

    private List<String> packingList;
    private List<String> safetyTips;
    private String weatherAdvice;
    private String emergencyContacts;
}

