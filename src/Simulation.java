import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Queue;

public class Simulation {

    public void compare(int size) {

        Patient[] patients =
                PatientGenerator.generatePatients(size);

        runSimulation(patients, true);
        runSimulation(patients, false);
    }

    private void runSimulation(Patient[] patients,
                               boolean usePriority) {

        MinPQ<Patient> priorityQueue =
                new MinPQ<>(new PatientComparator());

        Queue<Patient> fifoQueue = new Queue<>();

        int[] total = new int[6];
        int[] count = new int[6];
        int[] maximum = new int[6];

        int currentTime = 0;
        int index = 0;

        long startTime = System.nanoTime();

        while (index < patients.length
                || !priorityQueue.isEmpty()
                || !fifoQueue.isEmpty()) {

            while (index < patients.length
                    && patients[index].getArrivalTime()
                    <= currentTime) {

                if (usePriority) {
                    priorityQueue.insert(patients[index]);
                } else {
                    fifoQueue.enqueue(patients[index]);
                }

                index++;
            }

            if (priorityQueue.isEmpty()
                    && fifoQueue.isEmpty()) {

                if (index < patients.length) {
                    currentTime =
                            patients[index].getArrivalTime();
                }

                continue;
            }

            Patient patient;

            if (usePriority) {
                patient = priorityQueue.delMin();
            } else {
                patient = fifoQueue.dequeue();
            }

            int waitingTime =
                    currentTime - patient.getArrivalTime();

            int urgency = patient.getUrgency();

            total[urgency] += waitingTime;
            count[urgency]++;

            maximum[urgency] = Math.max(
                    maximum[urgency], waitingTime);

            currentTime += 10;
        }

        long endTime = System.nanoTime();

        System.out.println();

        if (usePriority) {
            System.out.println("PRIORITY QUEUE RESULTS");
        } else {
            System.out.println("FIFO QUEUE RESULTS");
        }

        for (int i = 1; i <= 5; i++) {

            if (count[i] > 0) {

                double average =
                        (double) total[i] / count[i];

                System.out.printf(
                        "Urgency %d | Average: %.2f min"
                                + " | Maximum: %d min%n",
                        i, average, maximum[i]);

            } else {
                System.out.println(
                        "Urgency " + i + " | No patients");
            }
        }

        System.out.println("Execution time: "
                + (endTime - startTime) / 1000000.0
                + " ms");
    }
}