package wivi.client;

import wivi.ErrorHandling.*;
import wivi.server.api.MonitorApi;
import wivi.server.api.Response;

import javax.xml.crypto.Data;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class Client {

    private static int stopId = -1;
    private static Response latestResponse = null;

    public static int getStopId() {
        return stopId;
    }

    public static void setStopId(int stopId) {
        Client.stopId = stopId;
    }

    public static Response getLatestResponse() {
        return latestResponse;
    }

    public static void setLatestResponse(Response latestResponse) {
        Client.latestResponse = latestResponse;
    }

    static Response deserializeResponse(byte[] toDeserialize) {
        Response result = null;
        try (ByteArrayInputStream bis = new ByteArrayInputStream(toDeserialize);
             ObjectInputStream ois = new ObjectInputStream(bis)) {
            result = (Response) ois.readObject();
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("IOException: Error with opening Streams!", "errorLog");
        } catch (ClassNotFoundException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("ClassNotFoundException: Error with reading from ObjectInputStream!", "errorLog");
        }
        return result;
    }

    public static void clientRequestStopId(int stid) {
        Response result = null;
        try (DatagramSocket socket = new DatagramSocket(4711)){
            byte[] buf = Integer.toString(stid).getBytes();
            InetAddress host = InetAddress.getLocalHost();
            DatagramPacket packet = new DatagramPacket(buf, buf.length, host, 4711);
            socket.send(packet);
            byte[] responseBuf = new byte[10000];
            DatagramPacket responsePacket = new DatagramPacket(responseBuf, responseBuf.length);
            socket.receive(responsePacket);
            responseBuf = responsePacket.getData();
            setLatestResponse(deserializeResponse(responseBuf));
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("error");
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("error");
        }
    }

    public static void main(String[] args) {
        while(true) {
            if(stopId != -1) {
                clientRequestStopId(stopId);
                stopId = -1;
            }

        }
    }

     /*
    private static void recieveResponse() {
        try(DatagramSocket socket = new DatagramSocket(4711)) {
            byte[] buf = new byte[10000];
            DatagramPacket packet = new DatagramPacket(buf, buf.length);
            socket.receive(packet);
            buf = packet.getData();
            Response response = deserializeResponse(buf);
            response.data().monitors().forEach(m ->
                    System.out.println(m.locationStop().properties().title()));
        } catch (SocketException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("SocketException: Error with opening Socket!", "errorLog");
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("IOException: Error with sending message!", "errorLog");
        }
    }
    */
}
