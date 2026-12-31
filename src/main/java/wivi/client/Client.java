package wivi.client;

import wivi.ErrorHandling.*;
import wivi.server.api.Response;

import javax.xml.crypto.Data;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Client {

    DatagramSocket socketRecieveResponse;
    DatagramSocket socketSendRequest;

    public Client() {
        try {
            socketRecieveResponse = new DatagramSocket(4711);
            socketSendRequest = new DatagramSocket(); //no port because specified in send
        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
    }

    static void main(String[] args) {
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
            eH.addEventToList("SocketException: Error with opening Socket!", "errorLog");
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("IOException: Error with sending message!", "errorLog");
        }
    }

    static Response deserializeResponse(byte[] toDeserialize) {
        Response result = null;
        try (ByteArrayInputStream bis = new ByteArrayInputStream(toDeserialize);
             ObjectInputStream ois = new ObjectInputStream(bis)) {
            result = (Response) ois.readObject();
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("IOException: Error with opening Streams!", "errorLog");
        } catch (ClassNotFoundException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("ClassNotFoundException: Error with reading from ObjectInputStream!", "errorLog");
        }
        return result;
    }

    public Response clientRequestStopId(int stopid) {

    }
}
