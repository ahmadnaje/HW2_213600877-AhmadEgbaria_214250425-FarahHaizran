import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class QuoteUDPClient {

    public static void main(String[] args) {
	try (DatagramSocket socket = new DatagramSocket()) {
	    Scanner sc = new Scanner(System.in);
	    while (true) {
		System.out.print("Write GET for a quote or exit: ");
		String msg = sc.nextLine();
		byte[] sendBuf = msg.getBytes();
		DatagramPacket packet = new DatagramPacket(sendBuf, sendBuf.length, InetAddress.getByName("localhost"), 8080);
		socket.send(packet);
		if (msg.equalsIgnoreCase("exit"))
		    break;
		byte[] buffer = new byte[1024];
		DatagramPacket response = new DatagramPacket(buffer, buffer.length);
		socket.receive(response);
		String quote = new String(response.getData(), 0, response.getLength());
		System.out.println("Quote: " + quote);
	    }
	} catch (Exception e) {
	    System.out.println(e.getMessage());
	}
    }
}