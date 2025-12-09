# Hack Assembly to Binary Translator

A Java-based assembler that translates Hack assembly language instructions into 16-bit binary machine code. This project implements the assembler for the Hack computer platform, typically used in the Nand2Tetris course.

## Overview

The Hack computer uses a simple assembly language with two types of instructions:
- **A-instructions**: Address/constant instructions for loading values into the A register
- **C-instructions**: Computation instructions that perform operations and control program flow

This assembler reads Hack assembly code from a file and outputs the corresponding binary machine code.

## Project Structure

```
cps360/
├── assembly.txt          # Input file containing Hack assembly code
├── src/
│   └── cps360/
│       ├── Main.java           # Main program entry point
│       ├── aInstruction.java   # Handles A-instruction translation
│       ├── cInstruction.java   # Handles C-instruction translation
│       ├── comp.java           # Translates computation mnemonics
│       ├── dest.java           # Translates destination mnemonics
│       └── jump.java           # Translates jump mnemonics
└── bin/                  # Compiled class files (generated)
```

## How It Works

### A-Instructions (`@value`)
Format: `@number` or `@symbol`

These instructions load a 16-bit value into the A register. The binary output always starts with `0`.

**Examples:**
- `@21` → `0000000000010101` (decimal 21 in binary)
- `@R0` → `0000000000000000` (predefined register)
- `@counter` → `0000000000010000` (custom variable, auto-assigned address)

**Predefined Symbols:**
- `SP`, `LCL`, `ARG`, `THIS`, `THAT` (memory segments)
- `R0`-`R15` (virtual registers)
- `SCREEN`, `KBD` (I/O memory maps)

### C-Instructions
Format: `dest=comp;jump`

These instructions perform computations and control program flow. The binary output always starts with `111`.

**Components:**
- **dest**: Where to store the result (A, D, M, or combinations like AMD)
- **comp**: The computation to perform (e.g., `D+1`, `M-1`, `D&A`)
- **jump**: Jump condition (JMP, JEQ, JGT, JLT, JNE, JGE, JLE)

**Examples:**
- `D=M` → `1111110000010000` (load M into D register)
- `D;JGT` → `1110001100000001` (jump if D > 0)
- `M=D+1` → `1110011111001000` (store D+1 in M)

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Terminal/Command Line access

## How to Run

### Step 1: Prepare Your Assembly File

Edit `assembly.txt` in the project root directory with your Hack assembly code. The assembler automatically:
- Ignores blank lines
- Ignores comments (lines starting with `(` or containing `//`)
- Processes valid A-instructions and C-instructions

**Example `assembly.txt`:**
```
// Initialize counter
@counter
D=M
@10
D=D-A
@END
D;JGT

// Increment counter
@counter
M=M+1

// Jump to loop
@LOOP
0;JMP

(END)
```

### Step 2: Compile the Java Files

Navigate to the project directory and compile all source files:

```bash
cd /Users/ace/eclipse-workspace/cps360
javac src/cps360/*.java -d bin
```

This compiles all `.java` files in the `src/cps360/` directory and places the compiled `.class` files in the `bin/` directory.

### Step 3: Run the Assembler

Execute the main program:

```bash
java -cp bin cps360.Main
```

### Step 4: View the Output

The program will print each instruction along with its binary translation to the console:

```
D=M: 1111110000010000
@row: 0000000000010000
D;JGT: 1110001100000001
M=D+1: 1110011111001000
```

## Instruction Reference

### Computation Mnemonics (comp)
| Mnemonic | Description |
|----------|-------------|
| `0` | Zero |
| `1` | One |
| `-1` | Negative one |
| `D` | D register |
| `A` | A register |
| `M` | Memory[A] |
| `!D`, `!A`, `!M` | NOT operations |
| `-D`, `-A`, `-M` | Negation |
| `D+1`, `A+1`, `M+1` | Increment |
| `D-1`, `A-1`, `M-1` | Decrement |
| `D+A`, `D+M` | Addition |
| `D-A`, `D-M`, `A-D`, `M-D` | Subtraction |
| `D&A`, `D&M` | Bitwise AND |
| `D\|A`, `D\|M` | Bitwise OR |

### Destination Mnemonics (dest)
| Mnemonic | Stores result in |
|----------|-----------------|
| `M` | Memory[A] |
| `D` | D register |
| `A` | A register |
| `MD` | M and D |
| `AM` | A and M |
| `AD` | A and D |
| `AMD` | A, M, and D |

### Jump Mnemonics (jump)
| Mnemonic | Condition |
|----------|-----------|
| `JGT` | Jump if > 0 |
| `JEQ` | Jump if = 0 |
| `JGE` | Jump if ≥ 0 |
| `JLT` | Jump if < 0 |
| `JNE` | Jump if ≠ 0 |
| `JLE` | Jump if ≤ 0 |
| `JMP` | Unconditional jump |

## Troubleshooting

**Error: "Could not find or load main class cps360.Main"**
- Ensure you compiled with `-d bin` flag
- Verify you're running from the project root directory
- Check that the classpath points to `bin`

**FileNotFoundException for assembly.txt**
- Ensure `assembly.txt` exists in the project root directory
- Verify the file path is correct

## License

This project was created for educational purposes as part of the CPS360 course.
