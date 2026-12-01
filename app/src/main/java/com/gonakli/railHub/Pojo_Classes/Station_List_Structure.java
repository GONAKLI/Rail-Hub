package com.gonakli.railHub.Pojo_Classes;

import androidx.annotation.NonNull;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Station_List_Structure {
    private final String station_Code;
    private final String station_Name;
    private String station_Lat;
    private String station_Lng;
    public Station_List_Structure(String station_Code, String station_Name) {
        this.station_Code = station_Code;
        this.station_Name = station_Name;
    }
}
