/****
 * 
 * Minichat
 * Carlos Camacho - 1132915
 * 
 */

import net.ThreadHelper;
import net.protocols;
import net.types;

public class minichat {

	public static void main(String[] args) {
		// Args:
		// position 1 -> program type
		// position 2 -> protocol
		// position 3 -> name
		// position 4 -> port
		
		if (args.length != 4) {
			minichat.printHelp();
			return;
		}
		
		int port = Integer.parseInt(args[3]);
		types type = net.types.get(args[0]);
		protocols protocol = net.protocols.get(args[1]);
		String name = args[2];
		
		if (type == null || protocol == null) {
			System.out.println("Invalid parameters\n");
			minichat.printHelp();
			return;
		}
		
		if ( (type == types.CLIENT || type == types.SERVER ) ) {
			ThreadHelper t;
			
			String nname = name;
			type = types.SERVER;
			nname += "-server";
			System.out.println("Starting "+net.types.toString(type)+" thread with name "+nname+" running on "+net.protocols.toString(protocol)+" port "+ port );
			t = new ThreadHelper(type, protocol, nname, port);
			(new Thread(t)).start();
			
			//This delay is to allow the server to connect
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			int _sum = 0;
			if (protocol == protocols.UDP) {
				_sum = 1;
			}
			
			nname = name;
			type = types.CLIENT;
			nname += "-client";
			System.out.println("Starting "+net.types.toString(type)+" thread with name "+nname+" running on "+net.protocols.toString(protocol)+" port "+ (port + _sum) );
			t = new ThreadHelper(type, protocol, nname, port);
			(new Thread(t)).start();
		} 
		else if (type == types.PROXY) {
			ThreadHelper t;
			
			String nname = name;
			type = types.SERVER;
			nname += "-server";
			System.out.println("Starting "+net.types.toString(type)+" thread with name "+nname+" running on "+net.protocols.toString(protocol)+" port "+ port );
			t = new ThreadHelper(type, protocol, nname, port);
			(new Thread(t)).start();
			
			type = types.PROXY;
			System.out.println("Starting "+net.types.toString(type)+" thread running on "+net.protocols.toString(protocol)+" port "+ (port + 1));
			t = new ThreadHelper(type, protocol, nname, port);
			(new Thread(t)).start();
			
			//This delay is to allow the server to connect
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			int _sum = 0;
			if (protocol == protocols.UDP) {
				_sum = 1;
			}
			
			nname = name;
			type = types.CLIENT;
			nname += "-client";
			System.out.println("Starting "+net.types.toString(type)+" thread with name "+nname+" running on "+net.protocols.toString(protocol)+" port "+ (port+1+_sum));
			t = new ThreadHelper(type, protocol, nname, port+1);
			(new Thread(t)).start();
			
		}
	}
	
	
	
	static void printHelp() {
		System.out.println("Usage:");
		System.out.println("minichat.java <type> <protocol> <name> <port>");
		System.out.println("<type>: Can be:");
		System.out.println("\tclient: used for a simple client between 2 threads.");
		System.out.println("\tproxy: create a proxy thread between the threads.");
		System.out.println("<protocol>: Can be tcp or udp");
		System.out.println("<name>: The name of this program");
		System.out.println("<port>: The base port to use. Up to 3 more ports (port + x) may be used.");
	}
	
}
