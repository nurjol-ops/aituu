package relationships;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Rex");
        dog.eat();
        dog.bark();

        House house = new House();
        house.info();

        Player player1 = new Player("Farkhat");
        Player player2 = new Player("Victor");
        Team team = new Team("Eagles", player1, player2);
        team.info();
    }
}
