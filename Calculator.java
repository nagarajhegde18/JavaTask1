import java.util.Scanner;

public class Calculator {
    
    // Method for addition
    public static double add(double a, double b) {
        return a + b;
    }
    
    // Method for subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }
    
    // Method for multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }
    
    // Method for division
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Division by zero is not allowed!");
        }
        return a / b;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculating = true;
        
        System.out.println("=== Java Console Calculator ===");
        System.out.println("Available operations:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
        System.out.println();
        
        while (continueCalculating) {
            try {
                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();
                
                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();
                
                System.out.println("\nChoose operation:");
                System.out.println("1. Addition (+)");
                System.out.println("2. Subtraction (-)");
                System.out.println("3. Multiplication (*)");
                System.out.println("4. Division (/)");
                System.out.print("Enter your choice (1-4): ");
                
                int choice = scanner.nextInt();
                double result = 0;
                String operation = "";
                
                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        operation = "Addition";
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        operation = "Subtraction";
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        operation = "Multiplication";
                        break;
                    case 4:
                        result = divide(num1, num2);
                        operation = "Division";
                        break;
                    default:
                        System.out.println("Invalid choice! Please select 1-4.");
                        continue;
                }
                
                System.out.println("\n" + operation + " Result: " + num1 + " " + getOperator(choice) + " " + num2 + " = " + result);
                
                System.out.print("\nDo you want to perform another calculation? (y/n): ");
                String continueChoice = scanner.next().toLowerCase();
                
                if (!continueChoice.equals("y") && !continueChoice.equals("yes")) {
                    continueCalculating = false;
                    System.out.println("Thank you for using the calculator!");
                }
                
                System.out.println();
                
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: Invalid input! Please enter valid numbers.");
                scanner.nextLine(); // Clear the scanner buffer
            }
        }
        
        scanner.close();
    }
    
    // Helper method to get the operator symbol
    private static String getOperator(int choice) {
        switch (choice) {
            case 1: return "+";
            case 2: return "-";
            case 3: return "*";
            case 4: return "/";
            default: return "?";
        }
    }
} 