import java.io.*;
import java.util.*;

public class ClinicManager {
    private PriorityQueue<Patient> patientQueue;
    private Map<String, Patient> appointmentBook;
    private final String FILE_NAME = "appointments.txt";

    public ClinicManager() {
        // Sort priority queue by priority ASC (1=highest), then insertion order
        this.patientQueue = new PriorityQueue<>(Comparator.comparingInt(Patient::getPriority));
        this.appointmentBook = new HashMap<>();
        loadFromFile(); // Automatically load data on startup
    }

    // Book appointment and save changes
    public void bookAppointment(Patient patient) {
        appointmentBook.put(patient.getId(), patient);
        System.out.println("Appointment booked successfully for: " + patient.getName());
        saveToFile();
    }

    // Check-in patient (Move from appointment list to active queue)
    public void checkInPatient(String patientId) {
        Patient patient = appointmentBook.get(patientId);
        if (patient != null) {
            patientQueue.add(patient);
            appointmentBook.remove(patientId);
            System.out.println(patient.getName() + " has checked in and is now in the queue.");
            saveToFile();
        } else {
            System.out.println("Error: No appointment found for Patient ID: " + patientId);
        }
    }

    // Call next patient
    public void callNextPatient() {
        Patient nextPatient = patientQueue.poll();
        if (nextPatient != null) {
            System.out.println("\n>>> Calling Patient: " + nextPatient.getName() + " to the doctor's cabin.");
        } else {
            System.out.println("The queue is currently empty.");
        }
    }

    // Display current active queue
    public void displayQueue() {
        if (patientQueue.isEmpty()) {
            System.out.println("No patients currently waiting in the active queue.");
            return;
        }
        System.out.println("\n--- Current Patient Queue ---");
        for (Patient p : patientQueue) {
            System.out.println(p);
        }
    }

    // Option to view current pending appointments
    public void displayAppointments() {
        if (appointmentBook.isEmpty()) {
            System.out.println("No scheduled appointments.");
            return;
        }
        System.out.println("\n--- Scheduled Appointments ---");
        for (Patient p : appointmentBook.values()) {
            System.out.println(p);
        }
    }

    // SAVE DATA TO FILE
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Patient p : appointmentBook.values()) {
                writer.println(p.getId() + "," + p.getName() + "," + p.getAge() + "," + p.getPriority());
            }
        } catch (IOException e) {
            System.out.println("Error saving system data: " + e.getMessage());
        }
    }

    // LOAD DATA FROM FILE
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // Skip if no saved data exists yet

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String id = parts[0];
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    int priority = Integer.parseInt(parts[3]);
                    appointmentBook.put(id, new Patient(id, name, age, priority));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading appointment files: " + e.getMessage());
        }
    }
}