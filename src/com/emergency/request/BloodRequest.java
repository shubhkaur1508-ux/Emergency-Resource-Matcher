package com.emergency.request;

/**
 * Handles emergency blood requests.
 */
public class BloodRequest extends EmergencyRequest {
    private String requiredBloodGroup;
    private int unitsNeeded;

    public BloodRequest(String requestId, String requesterName, String contactNumber, String city,
                        String urgencyLevel, String requiredBloodGroup, int unitsNeeded) {
        super(requestId, requesterName, contactNumber, city, "BLOOD", urgencyLevel);
        this.requiredBloodGroup = requiredBloodGroup;
        this.unitsNeeded = unitsNeeded;
    }

    public String getRequiredBloodGroup() {
        return requiredBloodGroup;
    }

    public void setRequiredBloodGroup(String requiredBloodGroup) {
        this.requiredBloodGroup = requiredBloodGroup;
    }

    public int getUnitsNeeded() {
        return unitsNeeded;
    }

    public void setUnitsNeeded(int unitsNeeded) {
        this.unitsNeeded = unitsNeeded;
    }

    @Override
    public void displayRequestDetails() {
        super.displayRequestDetails();
        System.out.println("Blood Grp : " + requiredBloodGroup);
        System.out.println("Units Req : " + unitsNeeded);
    }

    @Override
    public String toString() {
        return super.toString() + " | Blood: " + requiredBloodGroup + " (" + unitsNeeded + " units)";
    }
}
