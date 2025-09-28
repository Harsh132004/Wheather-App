package com.cfs.WheatherApp.dto;

import java.util.List;

public class MyAppForecastResponse {

    private WheatherResponse wheatherResponse;

    private List<DaysTemp> daysTemp;

    public WheatherResponse getWheatherResponse() {
        return wheatherResponse;
    }

    public void setWheatherResponse(WheatherResponse wheatherResponse) {
        this.wheatherResponse = wheatherResponse;
    }

    public List<DaysTemp> getDaysTemp() {
        return daysTemp;
    }

    public void setDaysTemp(List<DaysTemp> daysTemp) {
        this.daysTemp = daysTemp;
    }
}
