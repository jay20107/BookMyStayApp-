class MyException extends Exception {
    MyException(String msg){ super(msg); }
}

public class UseCase9ErrorHandlingValidation {
    public static void main(String[] args) {
        try {
            throw new MyException("Error");
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
