package net;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class UdpSocketWrapper implements SocketWrapper{
	
	DatagramSocket skt;
	int bufsize = 255;
	int last;
	InetAddress local;
	
	public UdpSocketWrapper(DatagramSocket skt, int port) {
		this.skt = skt;
		this.last = port;
		try {
			this.local = InetAddress.getLocalHost();
		} catch (UnknownHostException e) {
			System.out.println("Error while generating udp address");
			e.printStackTrace();
		}
	}
	
	@Override
	public String readLine() throws IOException {
		byte[] buf = new byte[this.bufsize];
		DatagramPacket packet = new DatagramPacket(buf, buf.length);
		this.skt.receive(packet);
		String received = new String(packet.getData(), 0, packet.getLength());
		
		this.last = packet.getPort();
		received = received.substring(0,received.indexOf("\n"));
		return received;
	}

	@Override
	public void writeLine(String l) {
		int total = this.bufsize-1;
		byte[] buf = new byte[this.bufsize];
		
		if (l.length() < total) {
			total = l.length();
		}
		
		System.arraycopy(l.getBytes(), 0, buf, 0, total);
		buf[total] = '\n';
		
		System.out.println("Writing package to "+this.last);
		DatagramPacket packet = new DatagramPacket(buf, buf.length, this.local, this.last);
		try {
			this.skt.send(packet);
		} catch (IOException e) {
			System.out.println("Error while sending udp package");
			e.printStackTrace();
		}
	}

}
