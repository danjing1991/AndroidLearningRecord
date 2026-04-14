package com.dj.android.learning.record;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;

public class MyWorkThread implements Runnable {
    private MainActivity mMainActivity = null;

    MyWorkThread(MainActivity mainActivity) {
        this.mMainActivity = mainActivity;
    }

    @Override
    public void run() {
        DatagramSocket socket = null;
        try {
            InetAddress address = InetAddress.getByName("localhost");
            int port = 12010;
            socket = new DatagramSocket(port);

            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
//            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);
//
//            String str = "abcd";
//            byte[] strBytes = str.getBytes(StandardCharsets.UTF_8);
//            System.arraycopy(strBytes, 0, buffer, 0, strBytes.length);

            while (true) {
//                socket.send(packet);
                socket.receive(packet);

                byte[] data = packet.getData();
                String serverMsg = new String(data, 0, data.length);

//                Log.d("UDP", "address: " + packet.getAddress().getHostAddress() + "\nport: " + packet.getPort() + "\ndata: " + serverMsg);

                Arrays.fill(buffer, (byte) 0);
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            if (socket != null) {
                socket.close();
            }
        }
    }
}
