package wivi.server.api;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import wivi.ErrorHandling.ErrorHandling;

public class Server {

    private MonitorApi api;
    private MonitorTask task;
    private DatagramSocket socket;
    private List<Integer> stopIds = new ArrayList<>();
    private Thread ApiThread;
    private static int LEASE_TIME = 60000; //Stations will be automatically delivered for 10mins

    public static void main(String[] args) {
        try {
            Server server = new Server(4711);
            server.service();
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Server(int port) throws SocketException {
        api = new MonitorApi();
        socket = new DatagramSocket(port);
    }

    private void service() throws IOException {
        while(true) {
            byte[] stopIdBuffer = new byte[10];
            DatagramPacket stopIdPacket = new DatagramPacket(stopIdBuffer, stopIdBuffer.length);
            socket.receive(stopIdPacket);
            stopIdBuffer = stopIdPacket.getData();
            String testRecievedData = new String(stopIdBuffer, 0, stopIdPacket.getLength());
            System.out.println(testRecievedData);
            int recievedStopId = Integer.parseInt(testRecievedData);
            stopIds.add(recievedStopId);

            InetAddress address = stopIdPacket.getAddress();
            int port = stopIdPacket.getPort();

            Response responseToSend = api.fetchMonitor(recievedStopId);
            byte[] ResponseBuffer = serializeResponse(responseToSend);
            System.out.println(responseToSend.data().monitors().get(0).locationStop().properties().title());
            DatagramPacket response = new DatagramPacket(ResponseBuffer, ResponseBuffer.length, address, port);
            try {
                socket.send(response);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            stopIds.clear();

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
