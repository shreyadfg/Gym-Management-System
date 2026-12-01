package gym.management;

import java.util.Map;

// Interface for trackable entities - supports progress monitoring

public interface Trackable {
    void trackProgress();
    Map<String, Double> getMetrics();
}
