package com.emergency.resource;

import com.emergency.exceptions.InvalidResourceException;

/**
 * Validates resource fields to ensure data integrity.
 */
public class ResourceValidator {

    public static void validateBasicResource(String resourceId, String name, String contactNumber, String city)
            throws InvalidResourceException {
        if (resourceId == null || resourceId.trim().isEmpty()) {
            throw new InvalidResourceException("Resource ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidResourceException("Resource name cannot be empty.");
        }
        if (contactNumber == null || contactNumber.trim().length() < 7) {
            throw new InvalidResourceException("Valid contact number (at least 7 digits) is required.");
        }
        if (city == null || city.trim().isEmpty()) {
            throw new InvalidResourceException("City cannot be empty.");
        }
    }

    public static void validateBloodDonor(String bloodGroup, int age) throws InvalidResourceException {
        if (bloodGroup == null || bloodGroup.trim().isEmpty()) {
            throw new InvalidResourceException("Blood group cannot be empty.");
        }
        String bg = bloodGroup.trim().toUpperCase();
        if (!bg.equals("A+") && !bg.equals("A-") &&
            !bg.equals("B+") && !bg.equals("B-") &&
            !bg.equals("AB+") && !bg.equals("AB-") &&
            !bg.equals("O+") && !bg.equals("O-")) {
            throw new InvalidResourceException("Invalid blood group! Allowed: A+, A-, B+, B-, AB+, AB-, O+, O-");
        }
        if (age < 18 || age > 65) {
            throw new InvalidResourceException("Donor age must be between 18 and 65 years.");
        }
    }

    public static void validateOxygenSupplier(double capacity, int cylinders) throws InvalidResourceException {
        if (capacity <= 0) {
            throw new InvalidResourceException("Oxygen cylinder capacity must be greater than 0.");
        }
        if (cylinders <= 0) {
            throw new InvalidResourceException("Number of available cylinders must be at least 1.");
        }
    }

    public static void validateAmbulance(String vehicleNumber, String ambulanceType) throws InvalidResourceException {
        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new InvalidResourceException("Ambulance vehicle number cannot be empty.");
        }
        if (ambulanceType == null || ambulanceType.trim().isEmpty()) {
            throw new InvalidResourceException("Ambulance type cannot be empty.");
        }
    }

    public static void validateVolunteer(String skillArea, String availability) throws InvalidResourceException {
        if (skillArea == null || skillArea.trim().isEmpty()) {
            throw new InvalidResourceException("Volunteer skill area cannot be empty.");
        }
        if (availability == null || availability.trim().isEmpty()) {
            throw new InvalidResourceException("Availability hours cannot be empty.");
        }
    }
}
