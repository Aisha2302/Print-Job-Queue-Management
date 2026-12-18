package AssQuene;

public class Main {
    public static void main(String[] args) {
        CircularQueue jobs = new CircularQueue(4);

        // Step 1: Check new queue; dequeue on empty queue
        System.out.println("--Step 1 ---- initial queue:");
        System.out.println("All jobs: " + jobs.size());
        System.out.println("isEmpty: " + jobs.isEmpty());
        System.out.println("--------------");
        System.out.println("processed job (empty test):");
        System.out.println(jobs.dequeue());
        System.out.println("--------------");

        // Step 2: Enqueue J101-J104
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Warsame", "Assignment.docx", 5));
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Ayisha", "Lab1.pdf", 8));
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Abdalle", "Slides.pptx", 12));
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Ayaan", "Report.docx", 10));

        System.out.println("---Step 2 --- All jobs: " + jobs.size());
        System.out.println("isFull: " + jobs.isFull());
        jobs.showState();
        System.out.println("display jobs:");
        jobs.displayAll();
        System.out.println("--------------");

        // Step 3: Dequeue twice
        System.out.println("---Step 3 ---- processed job 1:");
        System.out.println(jobs.dequeue());
        System.out.println("--------------");
        System.out.println("processed job 2:");
        System.out.println(jobs.dequeue());
        System.out.println("--------------");
        System.out.println("remaining jobs:");
        System.out.println(jobs.size());
        jobs.showState();
        System.out.println("--------------");

        // Step 4: Enqueue J105 and J106 (wrapped)
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Fadumo", "Notes.pdf", 6));
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Omar", "Diagram.png", 2));

        System.out.println("-----Step 4 ----");
        jobs.showState();
        System.out.println("display jobs:");
        jobs.displayAll();
        System.out.println("--------------");

        // Step 5: Enqueue J107 (capacity 8, size 5, FIFO J103-J107)
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Nuur", "Thesis.pdf", 20));

        System.out.println("----Step 5----");
        jobs.showState();
        System.out.println("display jobs:");
        jobs.displayAll();
        System.out.println("--------------");

        // Step 6: Display all, then dequeue all
        System.out.println("---Step 6 ---- display all before clearing:");
        jobs.displayAll();
        System.out.println("--------------");
        System.out.println("dequeue all jobs:");
        while (!jobs.isEmpty()) {
            System.out.println(jobs.dequeue());
        }
        System.out.println("--------------");
        System.out.println("remaining jobs:");
        System.out.println(jobs.size());
        System.out.println("isEmpty: " + jobs.isEmpty());
        jobs.showState();
        System.out.println("--------------");

        // Step 7: Call expandCapacity() separately
        jobs.enqueue(new PrintJob(jobs.generateJobId(), "Sahra", "Quiz.docx", 3));
        System.out.println("-----Step 7 ---- before separate expandCapacity:");
        jobs.showState();
        jobs.expandCapacity();
        System.out.println("after separate expandCapacity:");
        jobs.showState();
        System.out.println("display jobs:");
        jobs.displayAll();
        System.out.println("--------------");
    }
}