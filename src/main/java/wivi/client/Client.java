package wivi.client;

import wivi.ErrorHandling.*;
import wivi.server.api.Response;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Client {

    private Response fetchedResp;

    public Client() {
        this.fetchedResp = null;
    }

    public Response getFetchedResp() {
        return fetchedResp;
    }

    public void setFetchedResp(Response fetchedResp) {
        this.fetchedResp = fetchedResp;
    }

    public static void main(String[] args) {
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
            eH.addEventToList("error");
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("error");
        }
    }

    static Response deserializeResponse(byte[] toDeserialize) {
        Response result = null;
        try (ByteArrayInputStream bis = new ByteArrayInputStream(toDeserialize);
             ObjectInputStream ois = new ObjectInputStream(bis)) {
            result = (Response) ois.readObject();
        } catch (IOException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("error");
        } catch (ClassNotFoundException e) {
            ErrorHandling eH = ErrorHandling.getErrorHandlingInstance();
            eH.addEventToList("error");
        }
        return result;
    }
}
