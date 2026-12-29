package wivi.server.api;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

import wivi.ErrorHandling.ErrorHandling;

public class Server {
    
    DatagramSocket socket;

    public Server() {
        try {
            socket = new DatagramSocket(4711);
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("SocketException: Error with opening the Server Side Datagram Socket!", "errorLog");
        }
    }

    public void sendMessage(Response apiResponse) {
        String msg = apiResponse.toString();
        byte[] buf = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        try {
            socket.send(packet);
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("IOException: Error with sending message!", "errorLog");
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        MonitorApi api = new MonitorApi();
        Response response = null;
        try {
            response = api.fetchMonitor(147);
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("IOException: Error with fetching monitor!", "errorLog");
        }
        while(true) {
            server.sendMessage(response);
        }
    }
}
