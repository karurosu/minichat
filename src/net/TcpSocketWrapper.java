package net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TcpSocketWrapper implements SocketWrapper{

	private PrintWriter out;
	private BufferedReader in;
	
	public TcpSocketWrapper(Socket skt) throws IOException {
		this.setOut(new PrintWriter(skt.getOutputStream(), true));
		this.setIn(new BufferedReader(new InputStreamReader(skt.getInputStream())));
	}
	
	@Override
	public String readLine() throws IOException {
		return this.in.readLine();
	}

	@Override
	public void writeLine(String l) {
		// TODO Auto-generated method stub
		this.out.println(l);
	}

	public PrintWriter getOut() {
		return out;
	}

	public void setOut(PrintWriter out) {
		this.out = out;
	}

	public BufferedReader getIn() {
		return in;
	}

	public void setIn(BufferedReader in) {
		this.in = in;
	}
	
}