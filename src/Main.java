import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //Create ArrayList of rooms.
        ArrayList<Room>rooms=new ArrayList<>();
        //3.g
        //Create individual rooms.
        Room room1 = new Room(2, 3);
        Room room2 = new Room(1, 0);
        Room room3 = new Room(4, 2);
        Room room4 = new Room(4, 1);
        //3.i
        //Create building made from rooms and number of floors.
        Building susBuilding = new Building(4);
        Building notSusBuilding = new Building(3);
        Building normalBuilding = new Building(1);
        //Building1
        susBuilding.addRoom(room1);
        susBuilding.addRoom(room2);
        susBuilding.addRoom(room3);
        susBuilding.addRoom(room4);
        //Building2
        notSusBuilding.addRoom(room1);
        notSusBuilding.addRoom(room2);
        notSusBuilding.addRoom(room3);
        //Building3
        normalBuilding.addRoom(room1);
        normalBuilding.addRoom(room2);
        normalBuilding.addRoom(room3);

        //Call methods.
        System.out.println("The number of lamps in the building is: "+ susBuilding.countLamps());
        System.out.println("The number of windows in the building is: "+ susBuilding.countWindows());
        System.out.println("The number of rooms in the building is: "+ susBuilding.countRooms());

        //Test if building check methods works.
        isNormal(susBuilding);
        isNormal(notSusBuilding);
        isNormal(normalBuilding);
    }

    //3.k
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



