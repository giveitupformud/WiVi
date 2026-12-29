package wivi.client;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Client {

    DatagramSocket socket;

    {
        try {
            socket = new DatagramSocket(4711);
        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
    }

    public void recieveMessage() {

    }

}
