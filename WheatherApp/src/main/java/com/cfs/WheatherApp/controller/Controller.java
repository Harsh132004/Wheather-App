package com.cfs.WheatherApp.controller;

import com.cfs.WheatherApp.dto.MyAppForecastResponse;
import com.cfs.WheatherApp.service.WheatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
//All APIs inside this controller will start with /weather.
@RequestMapping("/weather")
//This allows requests from other applications or websites.
//(For example, if a React frontend calls this backend, it won’t get blocked by the browser.)
@CrossOrigin
public class Controller {
    @Autowired
    private WheatherService service;

    @GetMapping("/{city}")
    public String getWeatherData(@PathVariable String city){
        return service.test();

    }
    @GetMapping("/forecast")
    public MyAppForecastResponse getForecast(@RequestParam String city, @RequestParam int days){
        return service.getForecast(city,days);

    }
}
