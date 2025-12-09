package cps360;

public class jump {
	private String binary;
	private String assembly;

	public jump() {
		// This is the default value for jump
		this.binary = "000";
	}

	public String getBinary(String e) {
		translateAssembly(e);
		return binary;
	}

	public void translateAssembly(String assembly) {
		if (assembly.contains(""))
			binary = "000";
		if (assembly.contains("JGT"))
			binary = "001";
		if (assembly.contains("JEQ"))
			binary = "010";
		if (assembly.contains("JGE"))
			binary = "011";
		if (assembly.contains("JLT"))
			binary = "100";
		if (assembly.contains("JNE"))
			binary = "101";
		if (assembly.contains("JLE"))
			binary = "110";
		if (assembly.contains("JMP"))
			binary = "111";
	}

}