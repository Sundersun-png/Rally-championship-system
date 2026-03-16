package main;

import java.util.*;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private Map<Integer, Driver> results = new TreeMap<>();

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {

        results.put(position, driver);
        driver.addPoints(points);
    }

    @Override
    public void printResults() {

        System.out.println("Race: " + raceName);

        for (Map.Entry<Integer, Driver> entry : results.entrySet()) {

            System.out.println("  Position " + entry.getKey() + ": "
                    + entry.getValue().getName()
                    + " - " + entry.getValue().getTotalPoints() + " points");
        }

        System.out.println();
    }
}