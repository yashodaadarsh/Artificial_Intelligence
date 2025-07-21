package com.yashoda.adarsh.api_gateway_micro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ServiceDiscoveryController {

    @Autowired
    private DiscoveryClient discoveryClient;

    @GetMapping("/services")
    public Map<String, List<ServiceInstance>> getAllServices() {
        Map<String, List<ServiceInstance>> servicesMap = new HashMap<>();

        // Get all registered service names
        List<String> services = discoveryClient.getServices();

        // For each service, get all instances
        for (String service : services) {
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            servicesMap.put(service, instances);
        }

        return servicesMap;
    }
}
