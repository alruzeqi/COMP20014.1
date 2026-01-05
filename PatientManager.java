import java.util.*;

public class PatientManager {
    
    public static void main(String[] args) {
        
        ArrayList<String> patients = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        
        while (choice != 5) {
            System.out.println("\n1. Add Patient");
            System.out.println("2. Display Patients");
            System.out.println("3. Remove Patient");
            System.out.println("4. Iterate Patients");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 1) {
                System.out.print("Enter Patient ID: ");
                String id = scanner.nextLine();
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Age: ");
                String age = scanner.nextLine();
                System.out.print("Enter Insurance: ");
                String insurance = scanner.nextLine();
                
                String record = id + "," + name + "," + age + "," + insurance;
                patients.add(record);
                System.out.println("Patient added");
            }
            
            if (choice == 2) {
                System.out.println("\nPatients:");
                for (int i = 0; i < patients.size(); i++) {
                    System.out.println((i + 1) + ". " + patients.get(i));
                }
            }
            
            if (choice == 3) {
                System.out.println("\nPatients:");
                for (int i = 0; i < patients.size(); i++) {
                    System.out.println((i + 1) + ". " + patients.get(i));
                }
                System.out.print("Enter number to remove: ");
                int num = scanner.nextInt();
                patients.remove(num - 1);
                System.out.println("Patient removed");
            }
            
            if (choice == 4) {
                System.out.println("\nIterating:");
                Iterator<String> it = patients.iterator();
                int count = 1;
                while (it.hasNext()) {
                    System.out.println(count + ". " + it.next());
                    count++;
                }
            }
            
            if (choice == 5) {
                System.out.println("Goodbye");
            }
        }
    }
}
