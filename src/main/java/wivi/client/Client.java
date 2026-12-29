package wivi.client;

import wivi.ErrorHandling.*;
import wivi.server.api.Response;

import javax.xml.crypto.Data;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Client {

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
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static Response deserializeResponse(byte[] toDeserialize) {
        try(ByteArrayInputStream bis = new ByteArrayInputStream(toDeserialize);
            ObjectInputStream ois = new ObjectInputStream(bis)) {
            return (Response) ois.readObject();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
