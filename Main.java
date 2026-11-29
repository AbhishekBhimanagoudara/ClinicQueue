import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClinicManager clinic = new ClinicManager();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Clinic Manager Menu ===");
            System.out.println("1. Book Patient Appointment");
            System.out.println("2. Display Scheduled Appointments");
            System.out.println("3. Check-In Patient (Add to Live Queue)");
            System.out.println("4. Display Live Queue");
            System.out.println("5. Call Next Patient");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline character
            
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: "); String id = scanner.nextLine();
                    System.out.print("Enter Name: "); String name = scanner.nextLine();
                    System.out.print("Enter Age: "); int age = scanner.nextInt();
                    System.out.print("Enter Priority (1-Urgent, 2-Medium, 3-Routine): "); int prio = scanner.nextInt();
                    clinic.bookAppointment(new Patient(id, name, age, prio));
                    break;
                case 2:
                    clinic.displayAppointments();
                    break;
                case 3:
                    System.out.print("Enter Patient ID to check-in: ");
                    String checkId = scanner.nextLine();
                    clinic.checkInPatient(checkId);
                    break;
                case 4:
                    clinic.displayQueue();
                    break;
                case 5:
                    clinic.callNextPatient();
                    break;
                case 6:
                    System.out.println("Exiting System. All appointments stored safely in appointments.txt!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}