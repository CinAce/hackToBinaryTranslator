package cps360;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class Main {
	static comp Comp = new comp();
	static dest Dest = new dest();
	static jump Jump = new jump();
	static aInstruction aInst = new aInstruction();
	static cInstruction cInst = new cInstruction();

	public static void main(String[] args) throws IOException {

		// Apply file reading method to display each line of the original language
		BufferedReader reader = new BufferedReader(new FileReader("assembly.txt"));
		String line;

		// Loop through each line in the file
		while ((line = reader.readLine()) != null) {
			// Ignore comments, blank lines, and any parenthesis
			if (!line.trim().isEmpty() && !line.trim().startsWith("(")) {
				if (line.contains("//")) {
					line = line.substring(0, line.indexOf("//")).trim();
				}
				// Reads 3rd character if the instruction starts with @R
				if (line.trim().startsWith("@R")) {
					String address = line.trim().substring(line.indexOf("@") + 2); // Extract substring after "@" symbol
					System.out.println(line.trim() + ": " + aInst.getBinary(address));
				}
				// Reads 2nd character if starts with "@"
				else if (line.trim().startsWith("@")) {
					String address = line.trim().substring(line.indexOf("@") + 1); // Extract substring after "@" symbol
					System.out.println(line.trim() + ": " + aInst.getBinary(address));
				} else if (line.trim().startsWith("0") || line.trim().startsWith("1") || line.trim().startsWith("-1")
						|| line.trim().startsWith("D") || line.trim().startsWith("A") || line.trim().startsWith("M")
						|| line.trim().startsWith("!D") || line.trim().startsWith("!A") || line.trim().startsWith("!M")
						|| line.trim().startsWith("-D") || line.trim().startsWith("-A")
						|| line.trim().startsWith("-M")) {
					System.out.println(line.trim() + ": " + cInst.getBinary(line));
				}

			}
		}

		// Close the file
		reader.close();
	}
}
