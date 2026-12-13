package com.gonakli.railHub.stepInterface.trainTracking;

import com.gonakli.railHub.Pojo_Classes.Train_Schedule_Station_Structure;

public interface currentStationStep {
    nextStationStep withCurrentStation(Train_Schedule_Station_Structure currentStation);

}
