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
            byte[] buf = new byte[100];
            DatagramPacket packet = new DatagramPacket(buf, buf.length);
            socket.receive(packet);
            buf = packet.getData();
            System.out.println(new String(buf, 0, packet.getLength()));
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
