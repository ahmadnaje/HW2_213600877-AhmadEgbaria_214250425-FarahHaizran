import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class CalculatorTCPClient {

    public static void main(String[] args) {

	try (Socket socket = new Socket("localhost", 9090);
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
	    Scanner sc = new Scanner(System.in);
	    while (true) {
		System.out.print("Enter expression (or exit): ");
		String exp = sc.nextLine();
		out.println(exp);
		if (exp.equalsIgnoreCase("exit")) {
		    break;
		}
		String result = in.readLine();
		System.out.println(exp + " = " + result);
	    }

	} catch (IOException e) {
	    System.out.println(e.getMessage());
	}
    }
}
// 
