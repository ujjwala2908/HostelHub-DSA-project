public class Complaint {

    private int complaintId;
    private String issue;
    private int priority;

    public Complaint(int complaintId, String issue, int priority) {
        this.complaintId = complaintId;
        this.issue = issue;
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

    public int getComplaintId() {
        return complaintId;
    }

    @Override
    public String toString() {
        return "Complaint ID: " + complaintId +
                ", Issue: " + issue +
                ", Priority: " + priority;
    }
}