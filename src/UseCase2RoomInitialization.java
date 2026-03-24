abstract class Room {
    String type;
    Room(String type) { this.type = type; }
}

class SingleRoom extends Room { SingleRoom(){ super("Single"); } }

public class UseCase2RoomInitialization {
    public static void main(String[] args) {
        Room r = new SingleRoom();
        System.out.println(r.type);
    }
}