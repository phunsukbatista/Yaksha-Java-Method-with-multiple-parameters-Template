package testutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;

public class AutoGrader {

	// Test if the code correctly implements and calls specific methods
	public boolean testMethodOperations(String filePath) throws IOException {
		System.out.println("Starting testMethodOperations with file: " + filePath);

		File participantFile = new File(filePath); // Path to participant's file
		if (!participantFile.exists()) {
			System.out.println("File does not exist at path: " + filePath);
			return false;
		}

		FileInputStream fileInputStream = new FileInputStream(participantFile);
		JavaParser javaParser = new JavaParser();
		CompilationUnit cu;
		try {
			cu = javaParser.parse(fileInputStream).getResult()
					.orElseThrow(() -> new IOException("Failed to parse the Java file"));
		} catch (IOException e) {
			System.out.println("Error parsing the file: " + e.getMessage());
			throw e;
		}

		System.out.println("Parsed the Java file successfully.");

		// Flags to check presence and calls of specific methods
		boolean hasDisplayMessage = false;
		boolean hasGreetPerson = false;
		boolean hasAddNumbers = false;
		boolean hasPerformCalculation = false;

		boolean calledDisplayMessage = false;
		boolean calledGreetPerson = false;
		boolean calledAddNumbers = false;
		boolean calledPerformCalculation = false;

		// Check for method declarations
		for (MethodDeclaration method : cu.findAll(MethodDeclaration.class)) {
			String methodName = method.getNameAsString();
			if (methodName.equals("displayMessage")) {
				hasDisplayMessage = true;
			} else if (methodName.equals("greetPerson")) {
				hasGreetPerson = true;
			} else if (methodName.equals("addNumbers")) {
				hasAddNumbers = true;
			} else if (methodName.equals("performCalculation")) {
				hasPerformCalculation = true;
			}
		}

		// Check for method calls
		for (MethodCallExpr methodCall : cu.findAll(MethodCallExpr.class)) {
			String methodName = methodCall.getNameAsString();
			if (methodName.equals("displayMessage")) {
				calledDisplayMessage = true;
			} else if (methodName.equals("greetPerson")) {
				calledGreetPerson = true;
			} else if (methodName.equals("addNumbers")) {
				calledAddNumbers = true;
			} else if (methodName.equals("performCalculation")) {
				calledPerformCalculation = true;
			}
		}

		// Log method presence
		if (hasDisplayMessage) {
			System.out.println("Method 'displayMessage' is present.");
		} else {
			System.out.println("Method 'displayMessage' is NOT present.");
		}

		if (hasGreetPerson) {
			System.out.println("Method 'greetPerson' is present.");
		} else {
			System.out.println("Method 'greetPerson' is NOT present.");
		}

		if (hasAddNumbers) {
			System.out.println("Method 'addNumbers' is present.");
		} else {
			System.out.println("Method 'addNumbers' is NOT present.");
		}

		if (hasPerformCalculation) {
			System.out.println("Method 'performCalculation' is present.");
		} else {
			System.out.println("Method 'performCalculation' is NOT present.");
		}

		// Log method call status
		if (calledDisplayMessage) {
			System.out.println("Method 'displayMessage' is called.");
		} else {
			System.out.println("Method 'displayMessage' is NOT called.");
		}

		if (calledGreetPerson) {
			System.out.println("Method 'greetPerson' is called.");
		} else {
			System.out.println("Method 'greetPerson' is NOT called.");
		}

		if (calledAddNumbers) {
			System.out.println("Method 'addNumbers' is called.");
		} else {
			System.out.println("Method 'addNumbers' is NOT called.");
		}

		if (calledPerformCalculation) {
			System.out.println("Method 'performCalculation' is called.");
		} else {
			System.out.println("Method 'performCalculation' is NOT called.");
		}

		// Final result
		boolean result = hasDisplayMessage && calledDisplayMessage && hasGreetPerson && calledGreetPerson
				&& hasAddNumbers && calledAddNumbers && hasPerformCalculation && calledPerformCalculation;

		System.out.println("Test result: " + result);
		return result;
	}
}
