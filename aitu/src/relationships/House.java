package relationships;

import java.util.ArrayList;
import java.util.List;

// Composition: a House OWNS its Rooms and creates them itself
public class House {
    private final List<Room> rooms = new ArrayList<>();

    public House() {
        rooms.add(new Room("Kitchen", 12));
        rooms.add(new Room("Bedroom", 18));
    }

    public void printInfo() {
        double total = 0;
        for (Room room : rooms) {
            System.out.println(room.getName() + ": " + room.getArea() + " m2");
            total += room.getArea();
        }
        System.out.println("Total area: " + total + " m2");
    }
}
