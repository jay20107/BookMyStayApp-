public class UseCase11ConcurrentBookingSimulation {
    public static void main(String[] args) {
        Thread t = new Thread(() -> System.out.println("Thread running"));
        t.start();
    }
}
