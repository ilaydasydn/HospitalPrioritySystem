import java.util.Random;

public class PatientGenerator {

    public static Patient[] generatePatients(int size) {

        if (size <= 0) {
            throw new IllegalArgumentException(
                    "Dataset size must be positive.");
        }

        Patient[] patients = new Patient[size];
        Random random = new Random(42);

        int arrivalTime = 0;

        for (int i = 0; i < size; i++) {

            int id = i + 1;
            String name = "Patient " + id;
            int urgency = random.nextInt(5) + 1;

            arrivalTime += random.nextInt(5) + 1;

            patients[i] = new Patient(
                    id, name, urgency, arrivalTime);
        }

        return patients;
    }
    public static void main(String[] args)
            throws java.io.IOException {

        Patient[] patients = generatePatients(100);

        try (java.io.PrintWriter writer =
                     new java.io.PrintWriter("patients.csv")) {

            writer.println("ID,Name,Urgency,ArrivalTime,Status");

            for (Patient p : patients) {
                writer.println(
                        p.getId() + "," +
                                p.getName() + "," +
                                p.getUrgency() + "," +
                                p.getArrivalTime() + "," +
                                p.getStatus()
                );
            }
        }

        System.out.println("Dataset created successfully.");
    }
}
