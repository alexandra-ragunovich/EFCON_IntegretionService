package com.integretion_service.integretion_service.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class EcoReportResponse {

    private double totalCo2Kg;
    private List<String> segmentDetails;
    private List<Double> segmentCo2Values;
}
