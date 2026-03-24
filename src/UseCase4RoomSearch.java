import java.util.*;

public class UseCase4RoomSearch {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Single",2);
        if(map.get("Single")>0)
            System.out.println("Available");
    }
}