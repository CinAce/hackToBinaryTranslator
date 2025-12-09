package cps360;

public class comp {
	private String binary;
	private String assembly;

	public comp() {
		// This is the default value for comp
		this.binary = "0000000";

	}

	public String getBinary(String e) {
		translateAssembly(e);
		return binary;
	}

	public void translateAssembly(String assembly) {

		if (assembly.contains("0"))
			binary = "0101010";
		if (assembly.contains("1"))
			binary = "0111111";
		if (assembly.contains("-1"))
			binary = "0111010";
		if (assembly.contains("D"))
			binary = "0001100";
		if (assembly.contains("A"))
			binary = "0110000";
		if (assembly.contains("!D"))
			binary = "0001101";
		if (assembly.contains("!A"))
			binary = "0110001";
		if (assembly.contains("-D"))
			binary = "0001111";
		if (assembly.contains("-A"))
			binary = "110011";
		if (assembly.contains("D+1"))
			binary = "0011111";
		if (assembly.contains("A+1"))
			binary = "0110111";
		if (assembly.contains("D-1"))
			binary = "0001110";
		if (assembly.contains("A-1"))
			binary = "0110010";
		if (assembly.contains("D+A"))
			binary = "0000010";
		if (assembly.contains("D-A"))
			binary = "0010011";
		if (assembly.contains("A-D"))
			binary = "0000111";
		if (assembly.contains("D&A"))
			binary = "0000000";
		if (assembly.contains("D|A"))
			binary = "0010101";
		if (assembly.contains("M"))
			binary = "1110000";
		if (assembly.contains("!M"))
			binary = "1110001";
		if (assembly.contains("-M"))
			binary = "1110011";
		if (assembly.contains("M+1"))
			binary = "1110111";
		if (assembly.contains("M-1"))
			binary = "1110010";
		if (assembly.contains("D+M"))
			binary = "1000010";
		if (assembly.contains("D-M"))
			binary = "1010011";
		if (assembly.contains("M-D"))
			binary = "1000111";
		if (assembly.contains("D&M"))
			binary = "1000000";
		if (assembly.contains("D|M"))
			binary = "1010101";

	}
}