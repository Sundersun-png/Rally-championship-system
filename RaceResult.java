package main;

public interface RaceResult {


    void recordResult(Driver driver, int position, int points);

    void printResults();
}