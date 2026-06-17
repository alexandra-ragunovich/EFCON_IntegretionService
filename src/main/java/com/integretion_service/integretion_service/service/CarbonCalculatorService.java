package com.integretion_service.integretion_service.service;

import com.integretion_service.integretion_service.dto.request.FullRouteRequest;
import com.integretion_service.integretion_service.dto.request.RouteSegmentDto;
import com.integretion_service.integretion_service.dto.response.EcoReportResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarbonCalculatorService {


    public EcoReportResponse calculateEcoFootPrint(FullRouteRequest routeRequest) {

        double totalCo2 = 0.0;
        List<String> segmentDetails = new ArrayList<>();
        List<Double> segmentCo2Values = new ArrayList<>();

        for (RouteSegmentDto segment : routeRequest.getSegments()){

            Double segmentCo2 = calculateEmissions(
                    segment.getTransportType(),
                    segment.getDistanceKm()
            );

            totalCo2 += segmentCo2;
            segmentCo2Values.add(segmentCo2);

            segmentDetails.add(String.format(
                    "Тип: %s, Расстояние: %.1f км, CO2: %.2f кг",
                    segment.getTransportType(),
                    segment.getDistanceKm(),
                    segmentCo2
            ));
        }

        EcoReportResponse ecoReportResponse=new EcoReportResponse();
        ecoReportResponse.setTotalCo2Kg(totalCo2);
        ecoReportResponse.setSegmentDetails(segmentDetails);
        ecoReportResponse.setSegmentCo2Values(segmentCo2Values);
        return ecoReportResponse;
    }

    private Double calculateEmissions(String transportType, double distanceKm) {

        if (transportType == null || distanceKm <= 0) {
            return 0.0;
        }

        double co2Grams = switch (transportType.toLowerCase()) {
            case "самолет", "авиа" -> distanceKm * 250.0;
            case "машина", "авто" -> distanceKm * 150.0;
            case "поезд", "ж/д" -> distanceKm * 40.0;
            case "автобус" -> distanceKm * 105.0;
            case "электричка", "электропоезд" -> distanceKm * 28.0;
            default -> distanceKm * 150.0;
        };

        return co2Grams / 1000.0;
    }
}
