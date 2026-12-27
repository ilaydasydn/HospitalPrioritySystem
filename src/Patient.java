public class Patient {

    private int id;
    private String name;
    private int urgency;
    private int arrivalTime;
    private String status;
    private int waitingTime;
    private static long nextOrder = 0;
    private final long registrationOrder = nextOrder++;

    public Patient(int id, String name, int urgency,
                   int arrivalTime) {
        this.id = id;
        this.name = name;
        this.urgency = urgency;
        this.arrivalTime = arrivalTime;
        this.status = "Waiting";
        this.waitingTime = 0;
    }
    public long getRegistrationOrder() {
        return registrationOrder;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUrgency() {
        return urgency;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public String getStatus() {
        return status;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Name: " + name
                + " | Urgency: " + urgency
                + " | Arrival: " + arrivalTime
                + " | Status: " + status
                + " | Waiting Time: " + waitingTime;
    }
}
