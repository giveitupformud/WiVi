package wivi.client;

import wivi.ErrorHandling.*;
import wivi.server.api.MonitorApi;
import wivi.server.api.Response;

import javax.swing.text.html.HTMLDocument;
import javax.xml.crypto.Data;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.*;

public class Client {

    public Response latestResponse;

    public Response getLatestResponse() {
        return latestResponse;
    }

    public static void main(String[] args) {

    }

    public void clientRequestStopId(int stid) {

        try {
            InetAddress address = InetAddress.getLocalHost();
            DatagramSocket socket = new DatagramSocket();
            boolean firstRun = true;
            while(true) {
                if(firstRun) {
                    byte[] stopIdBuffer = Integer.toString(stid).getBytes();
                    DatagramPacket stopIdToSend = new DatagramPacket(stopIdBuffer, stopIdBuffer.length, address, 4711);
                    socket.send(stopIdToSend);
                }
                firstRun = false;

                byte[] recievedResponse = new byte[10000];
                DatagramPacket recRespPacket = new DatagramPacket(recievedResponse, recievedResponse.length);
                socket.receive(recRespPacket);
                recievedResponse = recRespPacket.getData();
                Response response = deserializeResponse(recievedResponse);

                latestResponse = response;
            }
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static Response deserializeResponse(byte[] toDeserialize) {
        Response result = null;
        try (ByteArrayInputStream bis = new ByteArrayInputStream(toDeserialize);
             ObjectInputStream ois = new ObjectInputStream(bis)) {
            result = (Response) ois.readObject();
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEvenStToList("IOException: Error with opening Streams!", "errorLog");
        } catch (ClassNotFoundException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            //eH.addEventToList("ClassNotFoundException: Error with reading from ObjectInputStream!", "errorLog");
        }
        return result;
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
