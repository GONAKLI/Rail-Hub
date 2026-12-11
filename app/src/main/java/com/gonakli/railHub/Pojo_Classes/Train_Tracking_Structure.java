package com.gonakli.railHub.Pojo_Classes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Train_Tracking_Structure {
    private final Train_Schedule_Station_Structure previousStation, currentStation, nextStation;
    private  String statusMessage;
    private final boolean isOnRoute, isAtStation;
    private final double stationCoveredPercentage,totalJourneyCovered, totalJourneyCoveredPercentage, totalTrainJourney;
    private final String sourceStation, finalStation;
}
