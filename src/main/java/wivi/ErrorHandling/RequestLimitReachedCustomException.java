package wivi.ErrorHandling;

public class RequestLimitReachedCustomException extends Throwable implements CustomException {

    private static final int errorCode = 316;
    private static final String errorMessage = "Fehler beim API-Aufruf: Abfragelimit erreicht";

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
