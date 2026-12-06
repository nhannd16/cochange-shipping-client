package com.fleet.client;

import org.springframework.web.client.RestTemplate;

public class ShipmentClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String track(String shipmentId) {
        return restTemplate.getForObject("http://shipping-api/api/v1/shipments/{id}", String.class, shipmentId) + "v3";
    }

    public String cancel(String shipmentId) {
        return restTemplate.postForObject("http://shipping-api/api/v1/shipments/{id}/cancel", null, String.class, shipmentId);
    }
}
