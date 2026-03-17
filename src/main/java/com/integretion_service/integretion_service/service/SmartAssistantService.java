package com.integretion_service.integretion_service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.integretion_service.integretion_service.dto.request.FullRouteRequest;
import com.integretion_service.integretion_service.dto.request.RouteSegmentDto;
import com.integretion_service.integretion_service.dto.response.TravelAdviceResponse;
import com.integretion_service.integretion_service.integretion.AIIntegration;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SmartAssistantService {

    private final AIIntegration deepSeekApi;
    private final ObjectMapper objectMapper;

    public TravelAdviceResponse generateTips(FullRouteRequest routeRequest, String travelMonth, String year) {

        List<RouteSegmentDto> segments = routeRequest.getSegments();
        String finalCity = segments.get(segments.size() - 1).getToCity();
        String finalCountry = segments.get(segments.size() - 1).getToCountry();

        String prompt = String.format(
                "Я еду в город %s, %s. Месяц: %s.Год: %s " +
                        "Ответь СТРОГО в формате JSON с полями: " +
                        "packingList (массив строк, что следует не забыть с собой взять(3 важные вещи)), safetyTips (массив,на что следует обратить внимание в плане безопасности (3 важных совета)), " +
                        "weatherAdvice (строка), emergencyContacts (строка). " +
                        "Без markdown, только чистый JSON. ",
                finalCity,finalCountry, travelMonth, year
        );

        String aiResponse = deepSeekApi.askDeepSeek(prompt);

        try {

            TravelAdviceResponse response = objectMapper.readValue(aiResponse, TravelAdviceResponse.class);
            return response;

        } catch (Exception e) {
            throw new RuntimeException("Ошибка парсинга ответа иишки", e);
        }
    }
}