package wivi.server.api;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;

import wivi.ErrorHandling.ErrorHandling;

public class Server {

    public static void main(String[] args) {
        sendLatestResponse();
    }

    private static void sendLatestResponse() {
        try (DatagramSocket socket = new DatagramSocket()){
            MonitorApi api = new MonitorApi();
            Response single = api.fetchMonitor(147);
            byte[] buf = serializeResponse(single);
            InetAddress host = InetAddress.getLocalHost();
            DatagramPacket packet = new DatagramPacket(buf, buf.length, host, 4711);
            socket.send(packet);
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("SocketException: Error with opening Socket!", "errorLog");
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("IOException: Error with sending message!", "errorLog");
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
