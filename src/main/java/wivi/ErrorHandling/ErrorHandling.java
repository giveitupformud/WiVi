package wivi.ErrorHandling;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ErrorHandling {

    private static ErrorHandling errorHandlingInstance;

    private List<String> errorLog = new ArrayList<>();
    private List<String> warningLog = new ArrayList<>();
    private List<String> informationLog = new ArrayList<>();

    private ErrorHandling() {

    }

    public static ErrorHandling getErrorHandlingInstance() {
        if(errorHandlingInstance == null) {
            errorHandlingInstance = new ErrorHandling();
        }
        return errorHandlingInstance;
    }

    //Exception übergeben
    //für die message .getMessage() verwenden
    //Exceptions schreiben für die API Fehler mit fixen Message Feldern
    public void addEventToList(CustomException ex, boolean isError) {
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS ");
        if(isError) {
            this.errorLog.add(format.format(date) + " Error Message:" + ex.getErrorMessage() + " Error Code:" + ex.getErrorCode() + "\n");
        } else {
            this.warningLog.add(format.format(date) + " Warning Message:" + ex.getErrorMessage() + " Error Code:" + ex.getErrorCode() + "\n");
        }
    }

    public void addEventToList(String msg) {
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS ");
        this.informationLog.add(format.format(date) + " Info Message:" + msg + "\n");
    }

    public void printEventLog(String logToPrint) {

        File path = new File("logs/" + logToPrint + ".txt");
        try (FileWriter fW = new FileWriter(path)){
            switch (logToPrint) {
                case "errorLog": {
                    for(String s : errorLog) {
                        fW.write(s);
                    }
                }
                case "warningLog": {
                    for(String s : warningLog) {
                        fW.write(s);
                    }
                }
                case "informationLog": {
                    for(String s : informationLog) {
                        fW.write(s);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error with writing to the File!");
        }
    }
}
