package com.integretion_service.integretion_service.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class FullRouteRequest {

    private List<RouteSegmentDto> segments;

}
