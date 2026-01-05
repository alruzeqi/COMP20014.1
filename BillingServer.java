import java.io.*;
import java.net.*;
import java.sql.*;

public class BillingServer extends Thread {
    
    public void run() {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server started...");
            
            Socket socket = serverSocket.accept();
            System.out.println("Client connected");
            
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            
            String clientData = in.readLine();
            String[] data = clientData.split(",");
            
            String patientId = data[0];
            String visitDate = data[1];
            String patientType = data[2];
            String serviceCode = data[3];
            
            String url = "jdbc:derby:C:/Users/xdzzl/Desktop/asng/server/MediCare_Oman";
            Connection conn = DriverManager.getConnection(url, "app", "app");
            
            String query = "SELECT patient_name, insurance_plan FROM Patient WHERE patient_id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, patientId);
            ResultSet rs = stmt.executeQuery();
            
            String patientName = "";
            String insurancePlan = "";
            if (rs.next()) {
                patientName = rs.getString("patient_name");
                insurancePlan = rs.getString("insurance_plan");
            }
            
            double serviceAmount = 0;
            if (serviceCode.equals("CONS100")) serviceAmount = 12.00;
            if (serviceCode.equals("LAB210")) serviceAmount = 8.50;
            if (serviceCode.equals("IMG330")) serviceAmount = 25.00;
            if (serviceCode.equals("US400")) serviceAmount = 35.00;
            if (serviceCode.equals("MRI700")) serviceAmount = 180.00;
            
            double percentDiscount = 0;
            double perVisitDiscount = 0;
            if (insurancePlan.equals("Premium")) {
                percentDiscount = serviceAmount * 0.15;
                perVisitDiscount = 5.00;
            }
            if (insurancePlan.equals("Standard")) {
                percentDiscount = serviceAmount * 0.10;
                perVisitDiscount = 8.00;
            }
            if (insurancePlan.equals("Basic")) {
                percentDiscount = 0;
                perVisitDiscount = 10.00;
            }
            
            double insuranceDiscount = percentDiscount + perVisitDiscount;
            double afterDiscount = serviceAmount - insuranceDiscount;
            
            double extraCharge = 0;
            if (patientType.equals("Inpatient")) extraCharge = afterDiscount * 0.05;
            if (patientType.equals("Emergency")) extraCharge = afterDiscount * 0.15;
            
            double finalBill = afterDiscount + extraCharge;
            
            String insertQuery = "INSERT INTO PatientBill (patient_id, visit_date, bill_amount) VALUES (?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setString(1, patientId);
            insertStmt.setString(2, visitDate);
            insertStmt.setDouble(3, finalBill);
            insertStmt.executeUpdate();
            
            String response = patientId + "," + patientName + "," + insurancePlan + "," + serviceAmount + "," + insuranceDiscount + "," + extraCharge + "," + finalBill;
            out.println(response);
            
            conn.close();
            socket.close();
            serverSocket.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        BillingServer server = new BillingServer();
        server.start();
    }
}
