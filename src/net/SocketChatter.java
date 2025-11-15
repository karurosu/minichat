package net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class SocketChatter {
	private String name;
	private SocketWrapper stream;
	private BufferedReader stdin;
	
	public SocketChatter(String name, SocketWrapper listener) throws IOException{
		this.setName(name);
		this.setStream(listener);
		this.setStdin(new BufferedReader(new InputStreamReader(System.in)));
	}
	
	public void run(boolean first) {
		System.out.println("Starting a chat!. Type exit to close the connection");
		while(true) {
			if (first) {
				if (!this.write()) {
					break;
				}
				if (!this.listen()) {
					break;
				}
			} else {
				if (!this.listen()) {
					break;
				}
				if (!this.write()) {
					break;
				}
			}
		}
	}
	
	public boolean write() {
		String in;
		System.out.print(this.name+"->");
		try {
			in = this.stdin.readLine();
		} catch (IOException e) {
			return false;
		}
		
		this.stream.writeLine(in);
		
		if (in.equals("exit")) {
			System.out.println("Exit now!");
			return false;
		}
		return true;
	}
	
	public boolean listen() {
		String in;
		try {
			in = this.stream.readLine();
		} catch (IOException e) {
			return false;
		}
		
		if (in == null || in.equals("exit")) {
			System.out.println("Other end disconnected!");
			return false;
		}
		
		System.out.println(this.name+"<-"+in);
		return true;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public SocketWrapper getStream() {
		return stream;
	}

	public void setStream(SocketWrapper stream) {
		this.stream = stream;
	}

	public BufferedReader getStdin() {
		return stdin;
	}

	public void setStdin(BufferedReader stdin) {
		this.stdin = stdin;
	}	
}
