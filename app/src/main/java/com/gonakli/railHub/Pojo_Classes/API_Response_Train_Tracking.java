package com.gonakli.railHub.Pojo_Classes;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class API_Response_Train_Tracking implements Serializable {
    private final String stationCode, platform, actualArrival, actualDeparture;
}
