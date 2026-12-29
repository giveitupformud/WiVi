import wivi.ErrorHandling.ErrorHandling;

public class Main {
    public static void main(String[] args) {



        ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
        eH.addEventToList("test1","errorLog");
        eH.addEventToList("test2","errorLog");
        eH.addEventToList("test3","errorLog");
        eH.printEventLog("errorLog");
    }
}
