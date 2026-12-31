package wivi.ErrorHandling;

public class NoDataInDbCustomException extends Throwable implements CustomException {

    private static final int errorCode = 322;
    private static final String errorMessage = "Fehler beim API-Aufruf: keine Daten in der DB vorhanden";

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

}
