# Java Console Calculator

A simple console-based calculator built in Java that performs basic arithmetic operations.

## Features

- **Addition**: Add two numbers
- **Subtraction**: Subtract two numbers  
- **Multiplication**: Multiply two numbers
- **Division**: Divide two numbers (with division by zero protection)
- **User-friendly interface**: Clear prompts and error handling
- **Multiple calculations**: Continue calculating until user chooses to exit

## Requirements

- Java Development Kit (JDK) 8 or higher
- Terminal/Command Prompt

## How to Compile and Run

### Step 1: Compile the Java file
```bash
javac Calculator.java
```

### Step 2: Run the calculator
```bash
java Calculator
```

## Usage

1. Enter the first number when prompted
2. Enter the second number when prompted
3. Choose the operation (1-4):
   - 1: Addition (+)
   - 2: Subtraction (-)
   - 3: Multiplication (*)
   - 4: Division (/)
4. View the result
5. Choose whether to perform another calculation (y/n)

## Error Handling

The calculator includes error handling for:
- Division by zero
- Invalid input (non-numeric values)
- Invalid operation choices

## Example Output

```
=== Java Console Calculator ===
Available operations:
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
5. Exit

Enter first number: 10
Enter second number: 5

Choose operation:
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
Enter your choice (1-4): 1

Addition Result: 10.0 + 5.0 = 15.0

Do you want to perform another calculation? (y/n): n
Thank you for using the calculator!
```

## File Structure

- `Calculator.java` - Main calculator source code
- `README.md` - This documentation file 