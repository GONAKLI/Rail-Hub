package com.gonakli.railHub.Pojo_Classes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Train_Tracking_Structure {

    private  Train_Schedule_Station_Structure previousStation, currentStation, nextStation;
    private  boolean isOnRoute, isAtStation;
    private  double stationCoveredPercentage,totalJourneyCovered, totalJourneyCoveredPercentage, totalTrainJourney;
    private  String sourceStation, finalStation, statusMessage;
}
