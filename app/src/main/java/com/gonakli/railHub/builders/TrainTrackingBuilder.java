package com.gonakli.railHub.builders;

import com.gonakli.railHub.Pojo_Classes.Train_Schedule_Station_Structure;
import com.gonakli.railHub.Pojo_Classes.Train_Tracking_Structure;
import com.gonakli.railHub.stepInterface.trainTracking.atStationStep;
import com.gonakli.railHub.stepInterface.trainTracking.buildStep;
import com.gonakli.railHub.stepInterface.trainTracking.currentStationStep;
import com.gonakli.railHub.stepInterface.trainTracking.finalStationStep;
import com.gonakli.railHub.stepInterface.trainTracking.nextStationStep;
import com.gonakli.railHub.stepInterface.trainTracking.onRouteStep;
import com.gonakli.railHub.stepInterface.trainTracking.previousStationStep;
import com.gonakli.railHub.stepInterface.trainTracking.sourceStationStep;
import com.gonakli.railHub.stepInterface.trainTracking.stationCoveredPercentageStep;
import com.gonakli.railHub.stepInterface.trainTracking.statusMessageStep;
import com.gonakli.railHub.stepInterface.trainTracking.totalJourneyCoveredPercentageStep;
import com.gonakli.railHub.stepInterface.trainTracking.totalJourneyCoveredStep;
import com.gonakli.railHub.stepInterface.trainTracking.totalTrainJourneyStep;

public class TrainTrackingBuilder implements previousStationStep,
        currentStationStep, nextStationStep,
        onRouteStep, atStationStep,
        stationCoveredPercentageStep, totalJourneyCoveredStep,
        totalJourneyCoveredPercentageStep, totalTrainJourneyStep,
        sourceStationStep, finalStationStep, statusMessageStep, buildStep {
    private Train_Schedule_Station_Structure previousStation, currentStation, nextStation;
    private boolean isOnRoute, isAtStation;
    private double stationCoveredPercentage, totalJourneyCovered, totalJourneyCoveredPercentage, totalTrainJourney;
    private String sourceStation, finalStation, statusMessage;

    private TrainTrackingBuilder(){}

    @Override
    public stationCoveredPercentageStep withOnStation(boolean isAtStation) {
        this.isAtStation = isAtStation;
        return this;
    }

    @Override
    public nextStationStep withCurrentStation(Train_Schedule_Station_Structure currentStation) {
        this.currentStation = currentStation;
        return this;
    }

    @Override
    public statusMessageStep withFinalStation(String finalStation) {
        this.finalStation = finalStation;
        return this;
    }

    @Override
    public onRouteStep withNextStation(Train_Schedule_Station_Structure nextStation) {
        this.nextStation = nextStation;
        return this;
    }

    @Override
    public atStationStep withOnRoute(boolean isOnRoute) {
        this.isOnRoute = isOnRoute;
        return this;
    }

    @Override
    public currentStationStep withPreviousStation(Train_Schedule_Station_Structure previousStation) {
        this.previousStation = previousStation;
        return this;
    }

    @Override
    public finalStationStep withSourceStation(String sourceStation) {
        this.sourceStation = sourceStation;
        return this;
    }

    @Override
    public totalJourneyCoveredStep withStationCoveredPercentage(double stationCoveredPercentage) {
        this.stationCoveredPercentage = stationCoveredPercentage;
        return this;
    }

    @Override
    public buildStep withStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
        return this;
    }

    @Override
    public totalTrainJourneyStep withTotalJourneyCoveredPercentage(double totalJourneyCoveredPercentage) {
        this.totalJourneyCoveredPercentage = totalJourneyCoveredPercentage;
        return this;
    }

    @Override
    public totalJourneyCoveredPercentageStep withTotalJourneyCovered(double totalJourneyCovered) {
        this.totalJourneyCovered = totalJourneyCovered;
        return this;
    }

    @Override
    public sourceStationStep withTotalTrainJourney(double totalTrainJourney) {
        this.totalTrainJourney = totalTrainJourney;
        return this;
    }

    @Override
    public Train_Tracking_Structure build() {
        Train_Tracking_Structure trackingStructure = new Train_Tracking_Structure();
        trackingStructure.setPreviousStation(previousStation);
        trackingStructure.setCurrentStation(currentStation);
        trackingStructure.setNextStation(nextStation);
        trackingStructure.setOnRoute(isOnRoute);
        trackingStructure.setAtStation(isAtStation);
        trackingStructure.setStationCoveredPercentage(stationCoveredPercentage);
        trackingStructure.setTotalJourneyCovered(totalJourneyCovered);
        trackingStructure.setTotalJourneyCoveredPercentage(totalJourneyCoveredPercentage);
        trackingStructure.setTotalTrainJourney(totalTrainJourney);
        trackingStructure.setSourceStation(sourceStation);
        trackingStructure.setFinalStation(finalStation);
        trackingStructure.setStatusMessage(statusMessage);
        return trackingStructure;
    }

    public static previousStationStep builder() {
        return new TrainTrackingBuilder();
    }
}



