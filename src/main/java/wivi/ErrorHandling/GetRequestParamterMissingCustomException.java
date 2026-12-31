package wivi.ErrorHandling;

public class GetRequestParamterMissingCustomException extends Throwable implements CustomException {

    private static final int errorCode = 320;
    private static final String errorMessage = "Fehler beim API-Aufruf: GET Abfrage Parameter fehlt";

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
