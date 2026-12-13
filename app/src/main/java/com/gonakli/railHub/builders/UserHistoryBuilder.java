package com.gonakli.railHub.builders;

import com.gonakli.railHub.Pojo_Classes.User_History_Structure;
import com.gonakli.railHub.stepInterface.userHistory.buildStep;
import com.gonakli.railHub.stepInterface.userHistory.trainDayCountStep;
import com.gonakli.railHub.stepInterface.userHistory.trainDestinationStep;
import com.gonakli.railHub.stepInterface.userHistory.trainNameStep;
import com.gonakli.railHub.stepInterface.userHistory.trainNumberStep;
import com.gonakli.railHub.stepInterface.userHistory.trainSourceStep;

public class UserHistoryBuilder implements trainNumberStep, trainNameStep, trainSourceStep, trainDestinationStep, trainDayCountStep, buildStep {
    private String trainNumber, trainName, trainSource, trainDestination;
    private int dayCount;

    private UserHistoryBuilder() {
    }

    @Override
    public User_History_Structure build() {
        User_History_Structure historyStructure = new User_History_Structure();
        historyStructure.setTrainNumber(trainNumber);
        historyStructure.setTrainName(trainName);
        historyStructure.setTrainSource(trainSource);
        historyStructure.setTrainDestination(trainDestination);
        historyStructure.setDayCount(dayCount);
        return historyStructure;
    }

    @Override
    public buildStep withTrainDayCount(int trainDayCount) {
        this.dayCount = trainDayCount;
        return this;
    }

    @Override
    public trainDayCountStep withTrainDestination(String trainDestination) {
        this.trainDestination = trainDestination;
        return this;
    }

    @Override
    public trainSourceStep withTrainName(String trainName) {
        this.trainName = trainName;
        return this;
    }

    @Override
    public trainNameStep withTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
        return this;
    }

    @Override
    public trainDestinationStep withTrainSource(String trainSource) {
        this.trainSource = trainSource;
        return this;
    }

    public static trainNumberStep builder(){
        return new UserHistoryBuilder();
    }
}
