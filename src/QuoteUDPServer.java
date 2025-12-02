import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Random;

public class QuoteUDPServer {

    public static void main(String[] args) {
	System.out.println("UDP Server is running on port 8080");
	String[] quotes = { "Stay hungry, stay foolish.", "Code is like humor. When you have to explain it, it’s bad.",
		"Simplicity is the soul of efficiency.", "Fix the cause, not the symptom.",
		"Experience is the name everyone gives to their mistakes." };
	try (DatagramSocket socket = new DatagramSocket(8080)) {
	    byte[] buffer = new byte[1024];
	    while (true) {
		DatagramPacket request = new DatagramPacket(buffer, buffer.length);
		socket.receive(request);
		String msg = new String(request.getData(), 0, request.getLength());
		if (msg.equalsIgnoreCase("exit")) {
		    System.out.println("Client disconnected.");
		    break;
		}
		System.out.println("Request received from client");
		String quote = quotes[new Random().nextInt(quotes.length)];
		byte[] sendData = quote.getBytes();
		DatagramPacket response = new DatagramPacket(sendData, sendData.length, request.getAddress(),
			request.getPort());

		socket.send(response);
	    }
	} catch (Exception e) {
	    System.out.println(e.getMessage());
	}
    }
}