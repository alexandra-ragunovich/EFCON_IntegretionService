package com.integretion_service.integretion_service.dto.request;

import lombok.Data;

@Data
public class RouteSegmentDto {

    private String fromCity;
    private String toCity;
    private String toCountry;
    private String transportType;
    private double distanceKm;
}
