package wivi.ErrorHandling;

public class GetRequestParameterInvalidCustomException extends Throwable implements CustomException {

    private static final int errorCode = 320;
    private static final String errorMessage = "Fehler beim API-Aufruf: GET Abfrage Parameter invalid";

    public GetRequestParameterInvalidCustomException() {

    }

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }


}
