import java.io.*;
import java.net.*;
import java.util.Scanner;

public class BillingClient extends Thread {
    
    public void run() {
        try {
            Socket socket = new Socket("localhost", 5000);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in);
            
            System.out.print("Enter Patient ID: ");
            String patientId = scanner.nextLine();
            
            System.out.print("Enter Visit Date: ");
            String visitDate = scanner.nextLine();
            
            System.out.print("Enter Patient Type: ");
            String patientType = scanner.nextLine();
            
            System.out.print("Enter Service Code: ");
            String serviceCode = scanner.nextLine();
            
            String data = patientId + "," + visitDate + "," + patientType + "," + serviceCode;
            out.println(data);
            
            String response = in.readLine();
            String[] result = response.split(",");
            
            System.out.println("Patient ID: " + result[0]);
            System.out.println("Patient Name: " + result[1]);
            System.out.println("Insurance Plan: " + result[2]);
            System.out.println("Service Amount: " + result[3]);
            System.out.println("Insurance Discount: " + result[4]);
            System.out.println("Extra Charge: " + result[5]);
            System.out.println("Final Bill: " + result[6]);
            
            socket.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        BillingClient client = new BillingClient();
        client.start();
    }
}
