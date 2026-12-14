package com.emergency.request;

/**
 * Handles emergency oxygen requests.
 */
public class OxygenRequest extends EmergencyRequest {
    private double litersRequired;
    private boolean prescriptionVerified;

    public OxygenRequest(String requestId, String requesterName, String contactNumber, String city,
                         String urgencyLevel, double litersRequired, boolean prescriptionVerified) {
        super(requestId, requesterName, contactNumber, city, "OXYGEN", urgencyLevel);
        this.litersRequired = litersRequired;
        this.prescriptionVerified = prescriptionVerified;
    }

    public double getLitersRequired() {
        return litersRequired;
    }

    public void setLitersRequired(double litersRequired) {
        this.litersRequired = litersRequired;
    }

    public boolean isPrescriptionVerified() {
        return prescriptionVerified;
    }

    public void setPrescriptionVerified(boolean prescriptionVerified) {
        this.prescriptionVerified = prescriptionVerified;
    }

    @Override
    public void displayRequestDetails() {
        super.displayRequestDetails();
        System.out.println("Liters Req: " + litersRequired + " L");
        System.out.println("Rx Valid  : " + (prescriptionVerified ? "YES" : "NO"));
    }

    @Override
    public String toString() {
        return super.toString() + " | Oxygen Needed: " + litersRequired + "L (Rx: " + (prescriptionVerified ? "Verified" : "Pending") + ")";
    }
}
