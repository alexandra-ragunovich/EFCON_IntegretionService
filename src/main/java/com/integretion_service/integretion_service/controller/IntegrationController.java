package com.integretion_service.integretion_service.controller;

import com.integretion_service.integretion_service.dto.request.FullRouteRequest;
import com.integretion_service.integretion_service.dto.response.EcoReportResponse;
import com.integretion_service.integretion_service.dto.response.TravelAdviceResponse;
import com.integretion_service.integretion_service.service.CarbonCalculatorService;
import com.integretion_service.integretion_service.service.SmartAssistantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/integretion")
public class IntegrationController {

    private final SmartAssistantService assistantService;
    private final CarbonCalculatorService carbonService;

    @PostMapping("/tips")
    public TravelAdviceResponse getTravelTips(
            @RequestBody FullRouteRequest routeRequest,
            @RequestParam String month,
            @RequestParam String year) {

        return assistantService.generateTips(routeRequest, month,year);
    }
    @PostMapping ("/eco-calc")
    public EcoReportResponse calculateEcoFootPrint(
            @RequestBody FullRouteRequest routeRequest){

        return carbonService.calculateEcoFootPrint(routeRequest);
    }
}
