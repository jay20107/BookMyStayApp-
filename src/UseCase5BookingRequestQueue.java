import java.util.*;

public class UseCase5BookingRequestQueue {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();
        q.add("Single");
        System.out.println(q.poll());
    }
}