package relationships;

public class House {
    private Room kitchen;
    private Room bedroom;

    public House(){
        this.kitchen = new Room("Kitchen");
        this.bedroom = new Room("Bedroom");
    }

    public void info(){
        System.out.println("House: " + kitchen.name + ", " + bedroom.name);
    }
}
