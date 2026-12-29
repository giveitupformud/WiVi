package wivi.client;

import wivi.ErrorHandling.*;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Client {

    DatagramSocket socket;
    String recievedData;

    {
        try {
            socket = new DatagramSocket(4711);
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("SocketException: Error with opening the Client Side Datagram Socket!", "errorLog");
        }
    }


    public void recieveMessage() {
        byte[] buf = new byte[100];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        try {
            socket.receive(packet);
            recievedData = new String(buf, 0, packet.getLength());
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("IOException: Error with receiving message!", "errorLog");
        }
    }
}
