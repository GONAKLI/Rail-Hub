package com.gonakli.railHub.Pojo_Classes;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NearBy_Station_Structure {
    private final String stationName;
    private final String stationCode;
    private final String stationLat;
    private final String stationLng;
    private final double stationDistance;
}
