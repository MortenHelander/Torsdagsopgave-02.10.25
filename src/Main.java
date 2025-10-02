import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //Create ArrayList of rooms.
        ArrayList<Room>rooms=new ArrayList<>();
        //Create individual rooms.
        Room room1 = new Room(2, 3);
        Room room2 = new Room(1, 0);
        Room room3 = new Room(4, 2);
        //Add rooms to ArrayList.
        rooms.add(room1);
        rooms.add(room2);
        rooms.add(room3);
        //Create building made from rooms and number of floors.
        Building susBuilding = new Building(rooms, 4);
        Building notSusBuilding = new Building(rooms, 3);
        Building normalBuilding = new Building(rooms, 1);

        //Call methods.
        System.out.println("The number of lamps in the building is: "+ countLampsInBuilding(susBuilding));
        System.out.println("The number of windows in the building is: "+ countWindowsInBuilding(susBuilding));
        System.out.println("The number of rooms in the building is: "+ countRoomsInBuilding(rooms));

        //Test if building check methods works.
        isNormal(susBuilding);
        isNormal(notSusBuilding);
        isNormal(normalBuilding);
    }

    public static int countLampsInBuilding(Building building){
        int numberOfLamps=0;
        for(Room e : building.getRooms()){
            numberOfLamps += e.getNumberOfLamps();
        }
        return numberOfLamps;
    }

    public static int countWindowsInBuilding(Building building){
        int numberOfWindows=0;
        for(Room e : building.getRooms() ){
            numberOfWindows += e.getNumberOfWindows();
        }
        return numberOfWindows;
    }

    public static int countRoomsInBuilding(ArrayList<Room> rooms){
        return rooms.size();
        }



     public static boolean isNormal(Building building){
        if(building.getNumberOfFloors()<=building.getRooms().size()){
            System.out.println("There is a normal amount of rooms in the building.");
            return true;
        }
        else{
            System.out.println("There is an unusual amount of rooms in the building.");
            return false;
        }
     }
    }



