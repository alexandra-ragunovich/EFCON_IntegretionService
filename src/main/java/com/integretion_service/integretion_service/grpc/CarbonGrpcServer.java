package com.integretion_service.integretion_service.grpc;

import com.integretion_service.integretion_service.dto.request.FullRouteRequest;
import com.integretion_service.integretion_service.dto.request.RouteSegmentDto;
import com.integretion_service.integretion_service.dto.response.EcoReportResponse;
import com.integretion_service.integretion_service.service.CarbonCalculatorService;
import com.integretion_service.integretion_service.service.SmartAssistantService;
import com.travel.grpc.*;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.ArrayList;
import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class CarbonGrpcServer extends IntegrationGrpcServiceGrpc.IntegrationGrpcServiceImplBase {

    private final CarbonCalculatorService carbonCalculatorService;
    private final SmartAssistantService smartAssistantService;

    @Override
    public void calculateEcoFootprint(GrpcRouteRequest request, StreamObserver<GrpcEcoResponse> responseObserver) {


        List<RouteSegmentDto> segments = new ArrayList<>();
        for (GrpcRouteSegment grpcSegment : request.getSegmentsList()) {
            RouteSegmentDto dto = new RouteSegmentDto();
            dto.setFromCity(grpcSegment.getFromCity());
            dto.setToCity(grpcSegment.getToCity());
            dto.setToCountry(grpcSegment.getToCountry());
            dto.setTransportType(grpcSegment.getTransportType());
            dto.setDistanceKm(grpcSegment.getDistanceKm());
            segments.add(dto);
        }

        FullRouteRequest fullRouteRequest = new FullRouteRequest();
        fullRouteRequest.setSegments(segments);


        EcoReportResponse ecoReport = carbonCalculatorService.calculateEcoFootPrint(fullRouteRequest);


        GrpcEcoResponse grpcResponse = GrpcEcoResponse.newBuilder()
                .setTotalCo2Kg(ecoReport.getTotalCo2Kg())
                .addAllSegmentDetails(ecoReport.getSegmentDetails())
                .addAllSegmentCo2Values(ecoReport.getSegmentCo2Values())
                .build();


        responseObserver.onNext(grpcResponse);
        responseObserver.onCompleted();
    }
    @Override
    public void getTravelAdvice(GrpcAdviceRequest request, StreamObserver<GrpcAdviceResponse> responseObserver) {
        try {
            FullRouteRequest routeRequest = new FullRouteRequest();
            RouteSegmentDto segment = new RouteSegmentDto();
            segment.setToCity(request.getDestinationCity());
            segment.setToCountry(request.getDestinationCountry());
            routeRequest.setSegments(List.of(segment));

            var advice = smartAssistantService.generateTips(
                    routeRequest

            );

            GrpcAdviceResponse response = GrpcAdviceResponse.newBuilder()
                    .addAllPackingList(advice.getPackingList())
                    .addAllSafetyTips(advice.getSafetyTips())
                    .setWeatherAdvice(advice.getWeatherAdvice())
                    .setEmergencyContacts(advice.getEmergencyContacts())
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(io.grpc.Status.INTERNAL
                    .withDescription("Ошибка получения советов: " + e.getMessage())
                    .asRuntimeException());
        }
    }

}