import java.io.*;

public class UseCase12DataPersistenceRecovery {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("data.txt");
            fw.write("Saved");
            fw.close();
            System.out.println("Saved");
        } catch(Exception e){}
    }
}