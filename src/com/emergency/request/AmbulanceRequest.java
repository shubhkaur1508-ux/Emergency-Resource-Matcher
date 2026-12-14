package com.emergency.request;

/**
 * Handles emergency ambulance requests.
 */
public class AmbulanceRequest extends EmergencyRequest {
    private String patientCondition;
    private String pickupAddress;
    private String hospitalDestination;

    public AmbulanceRequest(String requestId, String requesterName, String contactNumber, String city,
                            String urgencyLevel, String patientCondition, String pickupAddress, String hospitalDestination) {
        super(requestId, requesterName, contactNumber, city, "AMBULANCE", urgencyLevel);
        this.patientCondition = patientCondition;
        this.pickupAddress = pickupAddress;
        this.hospitalDestination = hospitalDestination;
    }

    public String getPatientCondition() {
        return patientCondition;
    }

    public void setPatientCondition(String patientCondition) {
        this.patientCondition = patientCondition;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getHospitalDestination() {
        return hospitalDestination;
    }

    public void setHospitalDestination(String hospitalDestination) {
        this.hospitalDestination = hospitalDestination;
    }

    @Override
    public void displayRequestDetails() {
        super.displayRequestDetails();
        System.out.println("Condition : " + patientCondition);
        System.out.println("Pickup    : " + pickupAddress);
        System.out.println("Hospital  : " + hospitalDestination);
    }

    @Override
    public String toString() {
        return super.toString() + " | Condition: " + patientCondition + " | Hospital: " + hospitalDestination;
    }
}
