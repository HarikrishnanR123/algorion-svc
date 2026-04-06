package io.algorithm.engine.controllers.service;

import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class ESP32Service {
    @Inject
    @Client("http://192.168.236.86")
    HttpClient client;

    public void sendIndex(int mid, int target) {
        try {
            client.toBlocking().retrieve(
                    "/index?value=" + mid + "&target=" + target
            );
        } catch (Exception e) {
            System.out.println("ESP32 not reachable: " + e.getMessage());
        }
    }
}
