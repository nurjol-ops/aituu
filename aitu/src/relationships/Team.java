package relationships;

public class Team {
    private String name;
    private Player player1;
    private Player player2;

    public Team(String name, Player player1, Player player2){
        this.name = name;
        this.player1 = player1;
        this.player2 = player2;
    }

    public void info(){
        System.out.println("Team " + name + ": " + player1.name + ", " + player2.name);
    }
}
