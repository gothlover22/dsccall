package prac5;

import java.rmi.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class Client {
 public static void main(String[] args) {
 try {
 // Get registry reference
 Registry registry = LocateRegistry.
 getRegistry("localhost", 1099);
 // Look up the remote object
 EquationSolver eq = (EquationSolver) 
 registry.lookup("Calculator");
 // Test equations
 String equation1 = "10 + 5";
 String equation2 = "20 - 8";
 String equation3 = "6 * 7";
 String equation4 = "15 / 3";
 System.out.println("=== Calculator Client ===");
 System.out.println("Equation: " + equation1 + " = " +
 eq.solve(equation1));
 System.out.println("Equation: " + equation2 + " = " +
 eq.solve(equation2));
 System.out.println("Equation: " + equation3 + " = " +
 eq.solve(equation3));
 System.out.println("Equation: " + equation4 + " = " +
 eq.solve(equation4));
 } catch (Exception e) {
 System.out.println("Client error: " + e);
 }
 }
}
