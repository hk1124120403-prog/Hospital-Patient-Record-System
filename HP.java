import java.util.ArrayList;
import java.util.Scanner;

class Patient {
    int id;
    String name;
    int age;
    String gender;
    String medicalHistory;

    Patient(int id, String name, int age, String gender, String medicalHistory) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.medicalHistory = medicalHistory;
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("Gender    : " + gender);
        System.out.println("Medical History: " + medicalHistory);
        System.out.println("-----------------------------------");
    }
}

public class HP {

    static ArrayList<Patient> patients = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOSPITAL PATIENT RECORD SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Update Medical History");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    viewPatients();
                    break;
                case 3:
                    updatePatient();
                    break;
                case 4:
                    deletePatient();
                    break;
                case 5:
                    System.out.println("Exiting System... Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    // ADD
    static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Patient p : patients) {
            if (p.id == id) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Medical History: ");
        String history = sc.nextLine();

        patients.add(new Patient(id, name, age, gender, history));
        System.out.println("Patient Added Successfully!");
    }

    // VIEW
    static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No Patient Records Found!");
            return;
        }

        for (Patient p : patients) {
            p.display();
        }
    }

    // UPDATE
    static void updatePatient() {
        System.out.print("Enter Patient ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Patient p : patients) {
            if (p.id == id) {
                System.out.print("Enter New Medical History: ");
                p.medicalHistory = sc.nextLine();
                System.out.println("Medical History Updated Successfully!");
                return;
            }
        }

        System.out.println("Patient Not Found!");
    }

    // DELETE
    static void deletePatient() {
        System.out.print("Enter Patient ID to Delete: ");
        int id = sc.nextInt();

        for (Patient p : patients) {
            if (p.id == id) {
                patients.remove(p);
                System.out.println("Patient Deleted Successfully!");
                return;
            }
        }

        System.out.println("Patient Not Found!");
    }
}