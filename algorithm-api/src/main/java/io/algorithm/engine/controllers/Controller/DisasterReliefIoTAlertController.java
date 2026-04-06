package io.algorithm.engine.controllers.Controller;


import io.algorithm.codes.models.DisasterReliefIoTAlert;
import io.algorithm.engine.controllers.service.DisasterReliefService;

import io.micronaut.http.annotation.*;

@Controller("/iot")
public class DisasterReliefIoTAlertController {

    private final DisasterReliefService disasterReliefService;

    public DisasterReliefIoTAlertController(DisasterReliefService disasterReliefService) {
        this.disasterReliefService = disasterReliefService;
    }

    /*
    IoT sensors send alerts here.

    Example:
    flood sensor → water level crossed danger threshold
    */
    @Post("/alert")
    public String receiveAlert(@Body DisasterReliefIoTAlert alert) {

        System.out.println("IoT Alert received from village: "
                + alert.getVillageId());

        // Here we could trigger emergency response
        // For now just log the alert

        return "Alert received";
    }
}
