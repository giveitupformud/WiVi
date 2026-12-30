package wivi.ErrorHandling;

public class DbNotAvailableCustomException extends Throwable implements CustomException {

    private static final int errorCode = 311;
    private static final String errorMessage = "Fehler beim API-Aufruf: DB nicht verfügbar";

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

}
