import wivi.ErrorHandling.ErrorHandling;

public class Main {
    public static void main(String[] args) {

        ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
        eH.printEventLog("errorLog");
    }
}
