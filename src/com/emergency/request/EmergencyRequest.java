package com.emergency.request;

/**
 * Base class for all emergency requests.
 */
public class EmergencyRequest {
    protected String requestId;
    protected String requesterName;
    protected String contactNumber;
    protected String city;
    protected String requestType;
    protected String urgencyLevel; // CRITICAL, HIGH, MEDIUM
    protected String status;       // PENDING, MATCHED, CANCELLED

    public EmergencyRequest(String requestId, String requesterName, String contactNumber,
                            String city, String requestType, String urgencyLevel) {
        this.requestId = requestId;
        this.requesterName = requesterName;
        this.contactNumber = contactNumber;
        this.city = city;
        this.requestType = requestType;
        this.urgencyLevel = urgencyLevel;
        this.status = "PENDING";
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(String urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayRequestDetails() {
        System.out.println("Req ID    : " + requestId);
        System.out.println("Type      : " + requestType);
        System.out.println("Requester : " + requesterName);
        System.out.println("Contact   : " + contactNumber);
        System.out.println("City      : " + city);
        System.out.println("Urgency   : " + urgencyLevel);
        System.out.println("Status    : " + status);
    }

    @Override
    public String toString() {
        return "[" + requestType + "] ID: " + requestId + " | Requester: " + requesterName +
                " | City: " + city + " | Urgency: " + urgencyLevel + " | Status: " + status;
    }
}
