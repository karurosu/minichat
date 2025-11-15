package net;

public enum types {
	SERVER, 
	CLIENT, 
	PROXY;
	
	public static types get(String v) {
		if (v.toLowerCase().equals("server")) {
			return types.SERVER;
		}
		else if (v.toLowerCase().equals("client")) {
			return types.CLIENT;
		}
		else if (v.toLowerCase().equals("proxy")) {
			return types.PROXY;
		}
		return null;
	}
	
	public static String toString(types t) {
		if (t == SERVER) {
			return "server";
		}
		else if (t == CLIENT) {
			return "client";
		}
		else if (t == PROXY) {
			return "proxy";
		}
		return "Wut?";
	}
}