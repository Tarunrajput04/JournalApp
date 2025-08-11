package com.example.JournalApp.service;

import com.example.JournalApp.api.response.WheatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WheatherService {
    private static final String apiKey="baee0f60706c604aca66512cefd8d2c7";

    private static  final String API = "http://api.quotable.io/random";
    @Autowired
    private RestTemplate restTemplate;

    public WheatherResponse getWheather(){
//        String finalAPI = API.replace()
        ResponseEntity<WheatherResponse> response = restTemplate.exchange(API, HttpMethod.GET, null, WheatherResponse.class);
        WheatherResponse body = response.getBody();
        return body;
    }
}
