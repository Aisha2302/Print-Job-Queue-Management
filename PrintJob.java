package AssQuene;

public class PrintJob {
    String jobId;
    String studentName;
    String documentName;
    int pages;

    public PrintJob(String jobId, String studentName, String documentName, int pages) {
        this.jobId = jobId;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    @Override
    public String toString() {
        return jobId + " - " + studentName + " - " + documentName + " (" + pages + " pages)";
    }
}