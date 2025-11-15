package net;

public enum protocols {
	TCP, 
	UDP;
	
	public static protocols get(String v) {
		if (v.toLowerCase().equals("tcp")) {
			return protocols.TCP;
		}
		else if (v.toLowerCase().equals("udp")) {
			return protocols.UDP;
		}
		return null;
	}
	
	public static String toString(protocols t) {
		if (t == TCP) {
			return "tcp";
		}
		else if (t == UDP) {
			return "udp";
		}
		
		return "Wut?";
	}
}
