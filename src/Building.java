import java.util.ArrayList;

    //3.d
public class Building {
    private ArrayList<Room>rooms=new ArrayList<>();
    private int numberOfFloors;

    //3.e
    public Building( int numberOfFloors) {
        //this.rooms = rooms;
        this.numberOfFloors = numberOfFloors;
    }

        //3.j
        public int countWindows(){
            int numberOfWindows=0;
            for(Room e : getRooms() ){
                numberOfWindows += e.getNumberOfWindows();
            }
            return numberOfWindows;
        }

        public void addRoom(Room room){
        rooms.add(room);
    }

    public int countRooms(){
        return getRooms().size();
    }

        public int countLamps(){
            int numberOfLamps=0;
            for(Room e : getRooms()){
                numberOfLamps += e.getNumberOfLamps();
            }
            return numberOfLamps;
        }

    //3.f
    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public void setRooms(ArrayList<Room> rooms) {
        this.rooms = rooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }
}
