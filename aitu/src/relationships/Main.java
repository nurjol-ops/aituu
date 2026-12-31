package relationships;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Inheritance ===");
        Animal animal = new Dog("Rex");
        animal.eat();       // inherited from Animal
        animal.makeSound(); // overridden in Dog

        System.out.println("\n=== Composition ===");
        House house = new House(); // rooms are created together with the house
        house.printInfo();

        System.out.println("\n=== Aggregation ===");
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");

        Team team = new Team("Eagles");
        team.addPlayer(player1);
        team.addPlayer(player2);
        team.printInfo();

        team = null; // the team is gone, but the players still exist
        System.out.println("Without the team: " + player1.getName() + ", " + player2.getName());
    }
}
