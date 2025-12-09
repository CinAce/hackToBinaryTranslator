package cps360;

public class dest {
	private String binary;
	private String assembly;

	public dest() {
// This is the default value for dest
		this.binary = "000";
	}

	public String getBinary(String e) {
		translateAssembly(e);
		return binary;
	}

	public void translateAssembly(String assembly) {

		if (assembly == ("reset"))
			binary = "000";
		if (assembly.contains("M"))
			binary = "001";
		if (assembly.contains("M="))
			binary = "001";
		if (assembly.contains("D"))
			binary = "010";
		if (assembly.contains("D="))
			binary = "010";
		if (assembly.contains("MD"))
			binary = "011";
		if (assembly.contains("A"))
			binary = "100";
		if (assembly.contains("AM"))
			binary = "101";
		if (assembly.contains("AD"))
			binary = "110";
		if (assembly.contains("AMD"))
			binary = "111";
	}

}
