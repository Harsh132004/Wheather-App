package com.cfs.WheatherApp.service;

import com.cfs.WheatherApp.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WheatherService {

    @Value("${wheather.api.key}")
    private String apiKey;

    @Value("${wheather.api.url}")
    private String apiUrl;

    @Value("${wheather.api.forecast.url}")
    private String apiForecastUrl;

    public String test(){
        return "good";

    }
//    It is used to call external APIs (like calling weatherapi.com).
    private RestTemplate template=new RestTemplate();


    public WheatherResponse getData(String city){
        String url=apiUrl+"?key="+apiKey+"&q="+city;
        Root response=template.getForObject(url,Root.class);
        WheatherResponse wheatherResponse=new WheatherResponse();
//        String c=response.getLocation().name;
//        String country=response.getLocation().country;
//        String region=response.getLocation().region;

       wheatherResponse.setCity(response.getLocation().name);
       wheatherResponse.setCountry(response.getLocation().country);
       wheatherResponse.setRegion(response.getLocation().region);
       String condition=response.getCurrent().getCondition().getText();
       wheatherResponse.setCondition(condition);
       wheatherResponse.setTemprature(response.getCurrent().getTemp_c());
        return wheatherResponse;
    }

    public MyAppForecastResponse getForecast(String city, int days){
        MyAppForecastResponse myAppForecastResponse=new MyAppForecastResponse();
        WheatherResponse  wheatherResponse=  getData(city);
        
        MyAppForecastResponse response=new MyAppForecastResponse();

        response.setWheatherResponse(wheatherResponse);
        List<DaysTemp>dayList=new ArrayList<>();
        String url=apiForecastUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root apiResponse=template.getForObject(url,Root.class);
        ForeCast forecast = apiResponse.getForecast();
       ArrayList<ForeCastDay>foreCastDay= forecast.getForecastday();

       for(ForeCastDay rs :foreCastDay){

           DaysTemp d=new DaysTemp();
           d.setDate(rs.getDate());
           d.setMinTemp(rs.getDay().mintemp_c);
           d.setAvgTemp(rs.getDay().avgtemp_c);
           d.setMaxTemp(rs.getDay().maxtemp_c);
           dayList.add(d);

       }
       response.setDaysTemp(dayList);
       return response;

    }
}
