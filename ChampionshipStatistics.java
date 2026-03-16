
package main;
import java.util.*;

public class ChampionshipStatistics {

    public static double averagePoints(List<Driver> drivers){

        int total = 0;

        for(Driver d : drivers){
            total += d.getTotalPoints();
        }

        return (double) total / drivers.size();
    }

    public static String mostSuccessfulCountry(List<Driver> drivers){

        Map<String,Integer> countryPoints = new HashMap<>();

        for(Driver d : drivers){

            countryPoints.put(
                    d.getCountry(),
                    countryPoints.getOrDefault(d.getCountry(),0) + d.getTotalPoints()
            );
        }

        String bestCountry = "";
        int max = 0;

        for(Map.Entry<String,Integer> entry : countryPoints.entrySet()){

            if(entry.getValue() > max){
                max = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    public static int totalPoints(List<Driver> drivers){

        int total = 0;

        for(Driver d : drivers){
            total += d.getTotalPoints();
        }

        return total;
    }
}