package AssQuene;

public class CircularQueue {
    private PrintJob[] jobs;
    private int front;
    private int rear;
    private int size;
    private int capacity;
    private int nextIdNumber = 101;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        this.jobs = new PrintJob[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public String generateJobId() {
        String id = "J" + nextIdNumber;
        nextIdNumber++;
        return id;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }

    private boolean isValidJob(PrintJob job) {
        if (job == null) {
            System.out.println("Invalid job: null.");
            return false;
        }
        if (job.jobId == null || job.jobId.trim().isEmpty()) {
            System.out.println("Invalid job ID.");
            return false;
        }
        if (job.studentName == null || job.studentName.trim().isEmpty()) {
            System.out.println("Invalid student name.");
            return false;
        }
        if (job.documentName == null || job.documentName.trim().isEmpty()) {
            System.out.println("Invalid document name.");
            return false;
        }
        if (job.pages <= 0) {
            System.out.println("Pages must be a positive whole number.");
            return false;
        }
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % capacity;
            if (jobs[idx].jobId.equalsIgnoreCase(job.jobId)) {
                System.out.println("Duplicate job ID: " + job.jobId);
                return false;
            }
        }
        return true;
    }

    public void enqueue(PrintJob job) {
        if (!isValidJob(job)) {
            return;
        }
        if (isFull()) {
            expandCapacity();
        }
        rear = (rear + 1) % capacity;
        jobs[rear] = job;
        size++;
    }

    public PrintJob dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Nothing to print.");
            return null;
        }
        PrintJob removed = jobs[front];
        jobs[front] = null;
        front = (front + 1) % capacity;
        size--;

        if (isEmpty()) {
            front = 0;
            rear = -1;
        }
        return removed;
    }

    public void expandCapacity() {
        int newCapacity = capacity * 2;
        PrintJob[] newJobs = new PrintJob[newCapacity];

        for (int i = 0; i < size; i++) {
            newJobs[i] = jobs[(front + i) % capacity];
        }

        jobs = newJobs;
        front = 0;
        rear = (size == 0) ? -1 : size - 1;
        capacity = newCapacity;
        System.out.println("Expanded capacity to " + capacity);
    }

    public void displayAll() {
        if (isEmpty()) {
            System.out.println("  No jobs waiting");
            return;
        }
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.println("  " + (i + 1) + ". " + jobs[index]);
        }
    }

    public void showState() {
        System.out.println("Size: " + size + " | Capacity: " + capacity + " | Front: " + front + " | Rear: " + rear);
    }
}