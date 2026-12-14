package com.emergency.request;

import java.util.LinkedList;
import com.emergency.database.RequestDatabase;
import com.emergency.database.RequestStatusStore;
import com.emergency.exceptions.InvalidRequestException;

/**
 * Registers and manages emergency requests in the queue and status store.
 */
public class RequestManager {
    private RequestDatabase requestDatabase;
    private RequestStatusStore requestStatusStore;
    private RequestHistory requestHistory;

    public RequestManager(RequestDatabase requestDatabase, RequestStatusStore requestStatusStore, RequestHistory requestHistory) {
        this.requestDatabase = requestDatabase;
        this.requestStatusStore = requestStatusStore;
        this.requestHistory = requestHistory;
    }

    public void registerBloodRequest(String reqId, String name, String phone, String city,
                                     String urgency, String bloodGroup, int units)
            throws InvalidRequestException {
        validateCommon(reqId, name, phone, city);
        if (bloodGroup == null || bloodGroup.trim().isEmpty()) {
            throw new InvalidRequestException("Blood group is required.");
        }
        if (units <= 0) {
            throw new InvalidRequestException("Blood units must be greater than 0.");
        }

        BloodRequest req = new BloodRequest(reqId.toUpperCase(), name, phone, city, urgency.toUpperCase(), bloodGroup.toUpperCase(), units);
        enqueue(req);
    }

    public void registerOxygenRequest(String reqId, String name, String phone, String city,
                                      String urgency, double liters, boolean rx)
            throws InvalidRequestException {
        validateCommon(reqId, name, phone, city);
        if (liters <= 0) {
            throw new InvalidRequestException("Liters of oxygen must be positive.");
        }

        OxygenRequest req = new OxygenRequest(reqId.toUpperCase(), name, phone, city, urgency.toUpperCase(), liters, rx);
        enqueue(req);
    }

    public void registerAmbulanceRequest(String reqId, String name, String phone, String city,
                                         String urgency, String condition, String pickup, String hospital)
            throws InvalidRequestException {
        validateCommon(reqId, name, phone, city);
        if (pickup == null || pickup.trim().isEmpty() || hospital == null || hospital.trim().isEmpty()) {
            throw new InvalidRequestException("Pickup address and hospital destination are required.");
        }

        AmbulanceRequest req = new AmbulanceRequest(reqId.toUpperCase(), name, phone, city, urgency.toUpperCase(), condition, pickup, hospital);
        enqueue(req);
    }

    public void registerVolunteerRequest(String reqId, String name, String phone, String city,
                                         String urgency, String task, int count)
            throws InvalidRequestException {
        validateCommon(reqId, name, phone, city);
        if (task == null || task.trim().isEmpty()) {
            throw new InvalidRequestException("Task description is required.");
        }
        if (count <= 0) {
            throw new InvalidRequestException("Required volunteers count must be at least 1.");
        }

        VolunteerRequest req = new VolunteerRequest(reqId.toUpperCase(), name, phone, city, urgency.toUpperCase(), task, count);
        enqueue(req);
    }

    private void validateCommon(String reqId, String name, String phone, String city) throws InvalidRequestException {
        if (reqId == null || reqId.trim().isEmpty()) {
            throw new InvalidRequestException("Request ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidRequestException("Requester name cannot be empty.");
        }
        if (phone == null || phone.trim().length() < 7) {
            throw new InvalidRequestException("Valid contact phone number is required.");
        }
        if (city == null || city.trim().isEmpty()) {
            throw new InvalidRequestException("City cannot be empty.");
        }
    }

    private void enqueue(EmergencyRequest req) {
        requestDatabase.enqueueRequest(req);
        requestStatusStore.updateStatus(req.getRequestId(), "QUEUED_PENDING");
    }

    public void displayPendingRequests() {
        LinkedList<EmergencyRequest> queue = requestDatabase.getAllPendingRequests();
        if (queue.isEmpty()) {
            System.out.println("No pending emergency requests in the queue.");
            return;
        }

        System.out.println("========== PENDING REQUEST QUEUE (LinkedList - " + queue.size() + ") ==========");
        for (int i = 0; i < queue.size(); i++) {
            EmergencyRequest req = queue.get(i);
            System.out.println((i + 1) + ". " + req.toString());
        }
        System.out.println("==============================================================");
    }

    public RequestDatabase getRequestDatabase() {
        return requestDatabase;
    }

    public RequestStatusStore getRequestStatusStore() {
        return requestStatusStore;
    }

    public RequestHistory getRequestHistory() {
        return requestHistory;
    }
}
