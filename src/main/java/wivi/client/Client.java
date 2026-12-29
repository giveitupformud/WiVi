package wivi.client;

import wivi.ErrorHandling.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Client {

    DatagramSocket socket;

    {
        try {
            socket = new DatagramSocket(4711);
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("SocketException: Error with opening the Client Side Datagram Socket!", "errorLog");
        }
    }

    public void recieveMessage() {

    }

}
