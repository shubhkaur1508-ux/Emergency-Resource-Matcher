package com.emergency.request;

/**
 * Handles emergency volunteer requests.
 */
public class VolunteerRequest extends EmergencyRequest {
    private String taskDescription;
    private int requiredVolunteersCount;

    public VolunteerRequest(String requestId, String requesterName, String contactNumber, String city,
                            String urgencyLevel, String taskDescription, int requiredVolunteersCount) {
        super(requestId, requesterName, contactNumber, city, "VOLUNTEER", urgencyLevel);
        this.taskDescription = taskDescription;
        this.requiredVolunteersCount = requiredVolunteersCount;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public int getRequiredVolunteersCount() {
        return requiredVolunteersCount;
    }

    public void setRequiredVolunteersCount(int requiredVolunteersCount) {
        this.requiredVolunteersCount = requiredVolunteersCount;
    }

    @Override
    public void displayRequestDetails() {
        super.displayRequestDetails();
        System.out.println("Task      : " + taskDescription);
        System.out.println("Count Req : " + requiredVolunteersCount);
    }

    @Override
    public String toString() {
        return super.toString() + " | Task: " + taskDescription + " (Needed: " + requiredVolunteersCount + ")";
    }
}
