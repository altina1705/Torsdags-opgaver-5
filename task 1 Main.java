// Main.java
public class Main {
    public static void main(String[] args) {
        // 1.g: instantiate Team
        Team team1 = new Team("De Uovervindelige");

        // 1.i: set rank
        team1.setRank(3);

        // Add some players
        team1.addPlayer("Alice");
        team1.addPlayer("Bob");
        team1.addPlayer("Charlie");

        // Print team1
        System.out.println(team1);

        // 1.k: create 5 more teams
        Team team2 = new Team("De Lynhurtige");
        team2.setRank(1);
        team2.addPlayer("David");
        team2.addPlayer("Eva");

        Team team3 = new Team("De Stærke");
        team3.setRank(2);
        team3.addPlayer("Fiona");
        team3.addPlayer("George");

        Team team4 = new Team("De Smarte");
        team4.setRank(4);
        team4.addPlayer("Hannah");
        team4.addPlayer("Ian");

        Team team5 = new Team("De Modige");
        team5.setRank(5);
        team5.addPlayer("Jack");
        team5.addPlayer("Kate");

        Team team6 = new Team("De Kloge");
        team6.setRank(6);
        team6.addPlayer("Liam");
        team6.addPlayer("Mia");

        // Print all teams
        System.out.println(team2);
        System.out.println(team3);
        System.out.println(team4);
        System.out.println(team5);
        System.out.println(team6);
    }
}
