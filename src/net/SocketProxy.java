package net;

import java.io.IOException;

public class SocketProxy {
	private SocketWrapper server;
	private SocketWrapper client;
	
	public SocketProxy(SocketWrapper server, SocketWrapper client) {
		this.server = server;
		this.client = client;
	}
	
	public void run() {
		System.out.println("Proxy started");
		while(true) {
			if (!this.listen()) {
				break;
			}
			if (!this.write()) {
				break;
			}
		}
		System.out.println("Proxy end");
	}
	
	public boolean write() {
		String in;
		try {
			in = this.server.readLine();
		} catch (IOException e) {
			return false;
		}
		
		System.out.println("Proxy s->c");
		this.client.writeLine(in);
		
		if (in.equals("exit")) {
			return false;
		}
		return true;
	}
	
	public boolean listen() {
		String in;
		try {
			in = this.client.readLine();
		} catch (IOException e) {
			return false;
		}
		
		if (in == null) {
			return false;
		}
		
		System.out.println("Proxy s<-c");
		this.server.writeLine(in);
		
		if (in.equals("exit")) {
			return false;
		}
		
		return true;
	}
	
}
