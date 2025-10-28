package sample.patterns.strategy;

import java.util.ArrayList;
import java.util.List;

public class StatisticsManager {
    private List<StatisticsStrategy> strategies;
    private static StatisticsManager instance;

    private StatisticsManager() {
        strategies = new ArrayList<>();
        // Ajouter les stratégies par défaut
        strategies.add(new EventCountStrategy());
        strategies.add(new RevenueStrategy());
        strategies.add(new EmployeeCountStrategy());
    }

    public static StatisticsManager getInstance() {
        if (instance == null) {
            instance = new StatisticsManager();
        }
        return instance;
    }

    public void addStrategy(StatisticsStrategy strategy) {
        strategies.add(strategy);
    }

    public List<StatisticsResult> calculateAllStatistics() {
        List<StatisticsResult> results = new ArrayList<>();
        for (StatisticsStrategy strategy : strategies) {
            results.add(new StatisticsResult(
                strategy.getStatisticsType(),
                strategy.calculateStatistics()
            ));
        }
        return results;
    }

    public static class StatisticsResult {
        private String type;
        private double value;

        public StatisticsResult(String type, double value) {
            this.type = type;
            this.value = value;
        }

        public String getType() {
            return type;
        }

        public double getValue() {
            return value;
        }
    }
} 