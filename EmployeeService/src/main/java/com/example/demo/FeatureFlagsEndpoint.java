package com.example.demo;

import org.springframework.boot.actuate.endpoint.annotation.*;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Endpoint(id = "features")
public class FeatureFlagsEndpoint {

    private final Map<String, Boolean> features = new ConcurrentHashMap<>(Map.of(
            "new-checkout", true,
            "upi-payments", true,
            "beta-ui", false
    ));

    @ReadOperation
    public Map<String, Boolean> getFeatureFlags() {
        return new HashMap<>(features);
    }

    @ReadOperation
    public Boolean getFeatureFlag(@Selector String featureName) {
        return features.getOrDefault(featureName, false);
    }

    @WriteOperation
    public void setFeatureFlag(String featureName, Boolean enabled) {
        features.put(featureName, enabled);
    }

    @DeleteOperation
    public void deleteFeature(@Selector String name) {
        features.remove(name);
    }

}