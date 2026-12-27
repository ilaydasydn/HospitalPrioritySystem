import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HospitalSystem hospital = new HospitalSystem();
        Simulation simulation = new Simulation();

        while (true) {

            System.out.println("\n===== HOSPITAL PRIORITY SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Treat Next Patient");
            System.out.println("3. Display Waiting Patients");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Treated Patients");
            System.out.println("6. Waiting Time Report");
            System.out.println("7. Sort Patients by Waiting Time");
            System.out.println("8. Longest Waiting Patient");
            System.out.println("9. Compare Priority Queue and FIFO");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter patient ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter patient name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter urgency (1-5): ");
                        int urgency = Integer.parseInt(scanner.nextLine());

                        hospital.registerPatient(id, name, urgency);
                        break;

                    case 2:
                        hospital.treatNextPatient();
                        break;

                    case 3:
                        hospital.displayWaitingPatients();
                        break;

                    case 4:
                        System.out.print("Enter patient ID: ");
                        int searchId = Integer.parseInt(scanner.nextLine());
                        hospital.searchPatient(searchId);
                        break;

                    case 5:
                        hospital.displayTreatedPatients();
                        break;

                    case 6:
                        hospital.waitingTimeReport();
                        break;

                    case 7:
                        hospital.displaySortedPatients();
                        break;

                    case 8:
                        hospital.displayLongestWaitingPatient();
                        break;

                    case 9:
                        System.out.print("Enter dataset size (minimum 100): ");
                        int size = Integer.parseInt(scanner.nextLine());

                        if (size < 100) {
                            System.out.println("Minimum dataset size is 100.");
                        } else {
                            simulation.compare(size);
                        }
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
