package cps360;

import java.util.HashMap;
import java.util.Map;

public class aInstruction {
	private String binary;
	private int nextBinaryValue;
	private Map<String, String> predefinedLocations;
	private Map<String, Integer> customInputs;

	public aInstruction() {
		// A instruction starts with 0 every time
		this.binary = "0000000000000000";
		this.nextBinaryValue = 16;
		this.predefinedLocations = new HashMap<>();
		this.customInputs = new HashMap<>();

		// Initialize predefined locations
		predefinedLocations.put("SP", "0000000000000000");
		predefinedLocations.put("LCL", "0000000000000001");
		predefinedLocations.put("ARG", "0000000000000010");
		predefinedLocations.put("THIS", "0000000000000011");
		predefinedLocations.put("THAT", "0000000000000100");
		predefinedLocations.put("SCREEN", "1000000000000000");
		predefinedLocations.put("KBD", "1100000000000000");
	}

	public String getBinary(String e) {
		translateAssembly(e);
		return binary;
	}

	public void translateAssembly(String e) {
		if (predefinedLocations.containsKey(e)) {
			binary = predefinedLocations.get(e);
		} else if (isNumeric(e)) {
			int number = Integer.parseInt(e);
			binary = Integer.toBinaryString(number);
			binary = String.format("%16s", binary).replace(' ', '0');
		} else {
			// Custom input
			if (!customInputs.containsKey(e)) {
				// Add new input to customInputs and assign next binary value
				customInputs.put(e, nextBinaryValue);
				nextBinaryValue++;
			}
			binary = Integer.toBinaryString(customInputs.get(e));
			binary = String.format("%16s", binary).replace(' ', '0');
		}
	}

	private boolean isNumeric(String str) {
		return str.matches("-?\\d+(\\.\\d+)?");
	}
}
