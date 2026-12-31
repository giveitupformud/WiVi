package wivi.ErrorHandling;

public class StopDoesNotExistCustomException extends Throwable implements CustomException {

    private static final int errorCode = 312;
    private static final String errorMessage = "Fehler beim API-Aufruf: Haltepunkt existiert nicht";

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
