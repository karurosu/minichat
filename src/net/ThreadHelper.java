package net;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;

public class ThreadHelper implements Runnable {
	types type;
	protocols protocol;
	int port;
	String name;
	
	public ThreadHelper(types type, protocols protocol, String name, int port) {
		this.type = type;
		this.protocol = protocol;
		this.name = name;
		this.port = port;
	}

	@Override
	public void run() {
		if (this.type == types.CLIENT && this.protocol == protocols.TCP) {
			this.runTcpClient(port, name);
		}
		
		else if (this.type == types.SERVER && this.protocol == protocols.TCP) {
			this.runTcpServer(port, name);
		}
		
		else if (this.type == types.CLIENT && this.protocol == protocols.UDP) {
			this.runUdpClient(port, name);
		}
		
		else if (this.type == types.SERVER && this.protocol == protocols.UDP) {
			this.runUdpServer(port, name);
		}
		
		else if (this.type == types.PROXY && this.protocol == protocols.TCP) {
			this.runTcpProxy(port, name);
		}
		
		else if (this.type == types.PROXY && this.protocol == protocols.UDP) {
			this.runUdpProxy(port, name);
		}
		
	}
	
	private void runUdpProxy(int port, String name) {
		DatagramSocket serverSocket;
		DatagramSocket clientSocket;
		SocketProxy proxy;
		UdpSocketWrapper client;
		UdpSocketWrapper server;
		
		try {
			 clientSocket = new DatagramSocket(port+1);
			 serverSocket = new DatagramSocket(port+3);
			 
			 client = new UdpSocketWrapper(clientSocket, port+2);
			 server = new UdpSocketWrapper(serverSocket, port);
			 
			 proxy = new SocketProxy(server, client);
		} catch (SocketException e) {
			e.printStackTrace();
			return;
		}
		
		proxy.run();
		
		clientSocket.close();
		serverSocket.close();
		
	}

	private void runTcpProxy(int port, String name) {
		ServerSocket serverSocket;
		Socket clientSocket;
		Socket clientSocket2;
		SocketProxy proxy;
		TcpSocketWrapper server;
		TcpSocketWrapper client;
		
		try {
			//Open socket to real server
			clientSocket = new Socket("localhost",port);
			
			//Open socket to client
			serverSocket = new ServerSocket(port+1);
			clientSocket2 = serverSocket.accept();
			
			server = new TcpSocketWrapper(clientSocket);
			client = new TcpSocketWrapper(clientSocket2);
			proxy = new SocketProxy(server, client);
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
		proxy.run();
		
		try {
			clientSocket.close();
			clientSocket2.close();
			serverSocket.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void runTcpServer(int port, String name) {
		ServerSocket serverSocket;
		Socket clientSocket;
		SocketChatter chat;
		TcpSocketWrapper stream;
		try {
			serverSocket = new ServerSocket(port);
			clientSocket = serverSocket.accept();
			stream = new TcpSocketWrapper(clientSocket);
			chat = new SocketChatter(name, stream);
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
		chat.run(false);
		
		try {
			clientSocket.close();
			serverSocket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void runTcpClient(int port, String name) {
		Socket clientSocket;
		SocketChatter chat;
		TcpSocketWrapper stream;
		try {
			clientSocket = new Socket("localhost",port);
			stream = new TcpSocketWrapper(clientSocket);
			chat = new SocketChatter(name, stream);
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
		chat.run(true);
		
		try {
			clientSocket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	private void runUdpServer(int port, String name) {
		DatagramSocket socket;
		SocketChatter chat;
		UdpSocketWrapper stream;
		try {
			 socket = new DatagramSocket(port);
			 stream = new UdpSocketWrapper(socket, 0);
			 chat = new SocketChatter(name, stream);
		} catch (SocketException e) {
			e.printStackTrace();
			return;
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
		chat.run(false);
		
		socket.close();
	}
	
	private void runUdpClient(int port, String name) {
		DatagramSocket socket;
		SocketChatter chat;
		UdpSocketWrapper stream;
		try {
			 socket = new DatagramSocket(port + 1);
			 stream = new UdpSocketWrapper(socket, port);
			 chat = new SocketChatter(name, stream);
		} catch (SocketException e) {
			e.printStackTrace();
			return;
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}
		
		chat.run(true);
		
		socket.close();
	}
	
	public int getPort() {
		return port;
	}

	public void setPort(int port) {
		this.port = port;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public types getType() {
		return type;
	}

	public void setType(types type) {
		this.type = type;
	}

	public protocols getProtocol() {
		return protocol;
	}

	public void setProtocol(protocols protocol) {
		this.protocol = protocol;
	}
}
