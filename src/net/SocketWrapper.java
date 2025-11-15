package net;

import java.io.IOException;

public interface SocketWrapper {
	public String readLine()  throws IOException ;
	public void writeLine(String l);
}