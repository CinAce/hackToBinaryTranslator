package cps360;

public class cInstruction {
	private static comp Comp = new comp();
	private static dest Dest = new dest();
	private static jump Jump = new jump();
	private String binary;
	private int op = 0;

	public cInstruction() {
		this.binary = "111"; // Initialize with the starting "111" binary prefix
	}

	// Method to get binary representation of a C-instruction
	public String getBinary(String line) {
		// Assuming the line is in the format "DEST=COMP;JUMP"

		String[] parts = line.split("[=;]"); // Split by "=" or ";"

		// Initialize components
		String dest = "000"; // Default DEST binary
		String comp = ""; // COMP part
		String jump = "000"; // Default JUMP binary

		// Determine the components based on the split parts
		if (line.contains("=")) {

			dest = parts[0].trim(); // Extract the DEST part
			comp = parts[1].trim(); // Extract the COMP part

		} else if (line.contains(";")) {

			comp = parts[0].trim(); // Extract the COMP part
			jump = parts[1].trim(); // Extract the JUMP part

			op = 1;
			;
		}

		// Translate each part into binary representation

		String jumpBinary = Jump.getBinary(jump);

		// Construct the full binary representation
		if (op == 1) {
			binary = "111" + Comp.getBinary(comp) + Dest.getBinary("reset") + Jump.getBinary(jump);
		} else {
			binary = "111" + Comp.getBinary(line) + Dest.getBinary(line) + Jump.getBinary(line);
		}
		return binary;
	}
}