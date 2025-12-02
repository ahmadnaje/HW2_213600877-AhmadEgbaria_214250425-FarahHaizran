import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class CalculatorTCPServer {
    public static void main(String[] args) {
	System.out.println("Server is listening on port 9090");
	try (ServerSocket serverSocket = new ServerSocket(9090);
		Socket socket = serverSocket.accept();
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
	    System.out.println("Client connected");
	    String line;
	    while ((line = in.readLine()) != null) {
		if (line.equalsIgnoreCase("exit")) {
		    System.out.println("Client disconnected.");
		    break;
		}
		System.out.println("Received: " + line);
		try {
		    String[] arr = line.split(" ");
		    if (arr.length != 3)
			throw new IllegalArgumentException();
		    double num1 = Double.parseDouble(arr[0]);
		    String op = arr[1];
		    double num2 = Double.parseDouble(arr[2]);
		    if (op.equals("/") && num2 == 0) {
			out.println("Error: Division by zero");
			continue;
		    }
		    double result;
		    switch (op) {
		    case "+":
			result = num1 + num2;
			break;
		    case "-":
			result = num1 - num2;
			break;
		    case "*":
			result = num1 * num2;
			break;
		    case "/":
			result = num1 / num2;
			break;
		    default:
			out.println("Error: Invalid operator");
			continue;
		    }
		    out.println(String.valueOf(result));
		} catch (Exception e) {
		    out.println("Error: Invalid expression");
		}
	    }
	} catch (IOException e) {
	    System.out.println(e.getMessage());
	}
    }
}
