import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.MaxPQ;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.SeparateChainingHashST;

public class HospitalSystem {

    private MinPQ<Patient> waitingPatients;
    private Queue<Patient> treatedPatients;
    private SeparateChainingHashST<Integer, Patient> patients;
    private int currentTime;

    public HospitalSystem() {
        waitingPatients = new MinPQ<>(new PatientComparator());
        treatedPatients = new Queue<>();
        patients = new SeparateChainingHashST<>();
        currentTime = 0;
    }

    public void registerPatient(int id, String name, int urgency) {

        if (id <= 0 || name == null || name.isBlank()) {
            System.out.println("Invalid patient information.");
            return;
        }

        if (urgency < 1 || urgency > 5) {
            System.out.println("Urgency must be between 1 and 5.");
            return;
        }

        if (patients.contains(id)) {
            System.out.println("Patient ID already exists.");
            return;
        }

        Patient patient = new Patient(id, name, urgency, currentTime);

        patients.put(id, patient);
        waitingPatients.insert(patient);

        System.out.println("Patient registered successfully.");
    }

    public void treatNextPatient() {

        if (waitingPatients.isEmpty()) {
            System.out.println("No patients waiting.");
            return;
        }

        Patient patient = waitingPatients.delMin();

        patient.setWaitingTime(
                currentTime - patient.getArrivalTime());

        patient.setStatus("Treated");
        treatedPatients.enqueue(patient);

        currentTime += 10;

        System.out.println("Patient treated: " + patient.getName());
    }

    public void displayWaitingPatients() {

        if (waitingPatients.isEmpty()) {
            System.out.println("No patients waiting.");
            return;
        }

        System.out.println("Waiting Patients:");

        for (Patient patient : waitingPatients) {
            System.out.println(patient);
        }
    }

    public void searchPatient(int id) {

        if (!patients.contains(id)) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println(patients.get(id));
    }

    public void displayTreatedPatients() {

        if (treatedPatients.isEmpty()) {
            System.out.println("No treated patients.");
            return;
        }

        System.out.println("Treated Patients:");

        for (Patient patient : treatedPatients) {
            System.out.println(patient);
        }
    }
    public void waitingTimeReport() {

        if (treatedPatients.isEmpty()) {
            System.out.println("No treated patients.");
            return;
        }

        int[] total = new int[6];
        int[] count = new int[6];

        for (Patient patient : treatedPatients) {

            int urgency = patient.getUrgency();

            total[urgency] += patient.getWaitingTime();
            count[urgency]++;
        }

        System.out.println("Waiting Time Report:");

        for (int i = 1; i <= 5; i++) {

            if (count[i] > 0) {
                double average = (double) total[i] / count[i];

                System.out.println("Urgency " + i
                        + " | Average waiting time: "
                        + average + " minutes");
            }
        }
    }
    public void insertionSort(Patient[] array) {
        for (int i = 1; i < array.length; i++) {
            Patient key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j].getWaitingTime() < key.getWaitingTime()) {

                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }
    public void displaySortedPatients() {

        Patient[] array = new Patient[treatedPatients.size()];

        int index = 0;

        for (Patient patient : treatedPatients) {
            array[index++] = patient;
        }

        insertionSort(array);

        System.out.println("Patients Sorted by Waiting Time:");

        for (Patient patient : array) {
            System.out.println(patient);
        }
    }
    public void displayLongestWaitingPatient() {

        if (treatedPatients.isEmpty()) {
            System.out.println("No treated patients.");
            return;
        }

        MaxPQ<Patient> maxPQ = new MaxPQ<>(
                java.util.Comparator.comparingInt(
                        Patient::getWaitingTime));

        for (Patient patient : treatedPatients) {
            maxPQ.insert(patient);
        }

        System.out.println("Longest Waiting Patient:");
        System.out.println(maxPQ.max());
    }
}