package com.gonakli.railHub.Pojo_Classes;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class User_History_Structure {
   private final String trainNumber, trainName, trainSource, trainDestination;
   private final int dayCount;
}
