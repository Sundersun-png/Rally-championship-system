package main;

public class Main {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravel = new GravelCar("Toyota","GR Yaris",380);
        RallyCar asphalt = new AsphaltCar("Hyundai","i20",390);

        Driver ogier = new Driver("Sebastien Ogier","France",gravel);
        Driver rovanpera = new Driver("Kalle Rovanpera","Finland",gravel);
        Driver tanak = new Driver("Ott Tanak","Estonia",asphalt);
        Driver neuville = new Driver("Thierry Neuville","Belgium",asphalt);

        manager.addDriver(ogier);
        manager.addDriver(rovanpera);
        manager.addDriver(tanak);
        manager.addDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland (Jyvaskyla)");

        race1.recordResult(ogier,1,25);
        race1.recordResult(tanak,2,18);
        race1.recordResult(rovanpera,3,15);
        race1.recordResult(neuville,4,12);

        manager.addRace(race1);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally (Monaco)");

        race2.recordResult(rovanpera,1,25);
        race2.recordResult(neuville,2,18);
        race2.recordResult(ogier,3,15);
        race2.recordResult(tanak,4,12);

        manager.addRace(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        manager.printStandings();

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        System.out.println(manager.getLeader().getName()
                + " with "
                + manager.getLeader().getTotalPoints()
                + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + manager.getDrivers().size());
        System.out.println("Total Races: " + manager.getRaces().size());

        System.out.println("Average Points Per Driver: "
                + ChampionshipStatistics.averagePoints(manager.getDrivers()));

        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.mostSuccessfulCountry(manager.getDrivers()));

        System.out.println("Total Championship Points: "
                + ChampionshipStatistics.totalPoints(manager.getDrivers()));

        System.out.println("\n===== RACE RESULTS =====");

        for(RallyRaceResult race : manager.getRaces()){
            race.printResults();
        }

        System.out.println("===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: "
                + gravel.calculatePerformance());

        System.out.println("Asphalt Car Performance: "
                + asphalt.calculatePerformance());
    }
}