package wivi.server.api;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;

import wivi.ErrorHandling.ErrorHandling;

public class Server {

    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket(4711);
        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
        while(true){
            sendLatestResponse(recieveStopId(socket), socket);
        }
    }

    public static int recieveStopId(DatagramSocket socket) {
        int result = -1;
        try {
            byte[] buf = new byte[10];
            DatagramPacket packet = new DatagramPacket(buf, buf.length);
            socket.receive(packet);
            buf = packet.getData();
            result = Integer.parseInt(new String(buf, 0, packet.getLength()));
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("SocketException: Error with opening Socket!", "errorLog");
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("IOException: Error with sending message!", "errorLog");
        }
        return result;
    }

    private static void sendLatestResponse(int stopid, DatagramSocket socket) {
        try {
            MonitorApi api = new MonitorApi();
            Response single = api.fetchMonitor(stopid);
            byte[] buf = serializeResponse(single);
            InetAddress host = InetAddress.getLocalHost();
            DatagramPacket packet = new DatagramPacket(buf, buf.length, host, 4711);
            socket.send(packet);
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("error");
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("error");
        }
    }

    static byte[] serializeResponse(Response toSerialize) {
        try(ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(toSerialize);
            return bos.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
