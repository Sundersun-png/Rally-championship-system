package main;

import java.util.*;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();

    private ChampionshipManager(){}

    public static ChampionshipManager getInstance(){

        if(instance == null){
            instance = new ChampionshipManager();
        }

        return instance;
    }

    public void addDriver(Driver driver){
        drivers.add(driver);
    }

    public void addRace(RallyRaceResult race){
        races.add(race);
    }

    public List<Driver> getDrivers(){
        return drivers;
    }

    public List<RallyRaceResult> getRaces(){
        return races;
    }

    public Driver getLeader(){

        Driver leader = drivers.get(0);

        for(Driver d : drivers){
            if(d.getTotalPoints() > leader.getTotalPoints()){
                leader = d;
            }
        }

        return leader;
    }

    public void printStandings(){

        drivers.sort((a,b) -> b.getTotalPoints() - a.getTotalPoints());

        int position = 1;

        for(Driver d : drivers){

            System.out.println(position + ". "
                    + d.getName()
                    + " (" + d.getCountry() + "): "
                    + d.getTotalPoints() + " points");

            position++;
        }
    }
}