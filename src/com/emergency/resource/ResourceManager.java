package com.emergency.resource;

import com.emergency.database.ResourceDatabase;
import com.emergency.database.ResourceIdStore;
import com.emergency.exceptions.DuplicateResourceException;
import com.emergency.exceptions.InvalidResourceException;
import java.util.ArrayList;

/**
 * Manages adding, querying, and displaying emergency resources.
 */
public class ResourceManager {
    private ResourceDatabase resourceDatabase;
    private ResourceIdStore resourceIdStore;

    public ResourceManager(ResourceDatabase resourceDatabase, ResourceIdStore resourceIdStore) {
        this.resourceDatabase = resourceDatabase;
        this.resourceIdStore = resourceIdStore;
    }

    public void addBloodDonor(String id, String name, String phone, String city, String bloodGroup, int age)
            throws DuplicateResourceException, InvalidResourceException {
        ResourceValidator.validateBasicResource(id, name, phone, city);
        ResourceValidator.validateBloodDonor(bloodGroup, age);
        checkDuplicateId(id);

        BloodDonor donor = new BloodDonor(id.toUpperCase(), name, phone, city, bloodGroup.toUpperCase(), age);
        resourceDatabase.addResource(donor);
        resourceIdStore.addResourceId(id);
    }

    public void addOxygenSupplier(String id, String name, String phone, String city, double capacity, int cylinders)
            throws DuplicateResourceException, InvalidResourceException {
        ResourceValidator.validateBasicResource(id, name, phone, city);
        ResourceValidator.validateOxygenSupplier(capacity, cylinders);
        checkDuplicateId(id);

        OxygenSupplier supplier = new OxygenSupplier(id.toUpperCase(), name, phone, city, capacity, cylinders);
        resourceDatabase.addResource(supplier);
        resourceIdStore.addResourceId(id);
    }

    public void addAmbulance(String id, String name, String phone, String city, String vehicleNo, String type)
            throws DuplicateResourceException, InvalidResourceException {
        ResourceValidator.validateBasicResource(id, name, phone, city);
        ResourceValidator.validateAmbulance(vehicleNo, type);
        checkDuplicateId(id);

        Ambulance ambulance = new Ambulance(id.toUpperCase(), name, phone, city, vehicleNo, type);
        resourceDatabase.addResource(ambulance);
        resourceIdStore.addResourceId(id);
    }

    public void addVolunteer(String id, String name, String phone, String city, String skill, String shift)
            throws DuplicateResourceException, InvalidResourceException {
        ResourceValidator.validateBasicResource(id, name, phone, city);
        ResourceValidator.validateVolunteer(skill, shift);
        checkDuplicateId(id);

        Volunteer volunteer = new Volunteer(id.toUpperCase(), name, phone, city, skill, shift);
        resourceDatabase.addResource(volunteer);
        resourceIdStore.addResourceId(id);
    }

    private void checkDuplicateId(String id) throws DuplicateResourceException {
        if (resourceIdStore.containsId(id)) {
            throw new DuplicateResourceException("Resource with ID '" + id + "' already registered in Set storage!");
        }
    }

    public void displayAllResources() {
        ArrayList<Resource> list = resourceDatabase.getAllResources();
        if (list.isEmpty()) {
            System.out.println("No emergency resources registered yet.");
            return;
        }

        System.out.println("========== ALL REGISTERED RESOURCES (" + list.size() + ") ==========");
        for (int i = 0; i < list.size(); i++) {
            Resource r = list.get(i);
            System.out.println((i + 1) + ". " + r.toString());
        }
        System.out.println("=================================================");
    }

    public ResourceDatabase getResourceDatabase() {
        return resourceDatabase;
    }

    public ResourceIdStore getResourceIdStore() {
        return resourceIdStore;
    }
} 
