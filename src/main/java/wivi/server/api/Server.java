package wivi.server.api;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import wivi.ErrorHandling.ErrorHandling;

public class Server {

    private MonitorApi api;
    private MonitorTask task;
    private DatagramSocket socket;
    private List<Integer> stopIds;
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
        boolean firstRun = true;
        while(true) {
            byte[] stopIdBuffer = new byte[10];
            DatagramPacket stopIdPacket = new DatagramPacket(stopIdBuffer, stopIdBuffer.length);
            socket.receive(stopIdPacket);
            stopIdBuffer = stopIdPacket.getData();
            int recievedStopId = Integer.parseInt(new String(stopIdBuffer, 0, stopIdPacket.getLength()));
            stopIds.add(recievedStopId);

            InetAddress address = stopIdPacket.getAddress();
            int port = stopIdPacket.getPort();

            Runnable fetch;
            task = new MonitorTask(api, stopIds);
            fetch = () -> {
                ApiThread = Thread.currentThread();
                byte[] ResponseBuffer = serializeResponse(task.getLatestResponse());
                DatagramPacket response = new DatagramPacket(ResponseBuffer, ResponseBuffer.length, address, port);
                try {
                    socket.send(response);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                task.run();

            };

            MonitorScheduler scheduler = new MonitorScheduler(fetch, 5);
            scheduler.start();
            stopIds.clear();
            firstRun = false;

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
