package com.emergency.request;

import java.util.ArrayList;

/**
 * Stores and displays previous/completed emergency requests.
 */
public class RequestHistory {
    private ArrayList<EmergencyRequest> historyList;

    public RequestHistory() {
        this.historyList = new ArrayList<EmergencyRequest>();
    }

    public void addCompletedRequest(EmergencyRequest req) {
        if (req != null) {
            historyList.add(req);
        }
    }

    public ArrayList<EmergencyRequest> getHistoryList() {
        return historyList;
    }

    public void displayHistory() {
        if (historyList.isEmpty()) {
            System.out.println("No processed request history available yet.");
            return;
        }

        System.out.println("========== PROCESSED REQUEST HISTORY (" + historyList.size() + ") ==========");
        for (int i = 0; i < historyList.size(); i++) {
            EmergencyRequest r = historyList.get(i);
            System.out.println((i + 1) + ". " + r.toString());
        }
        System.out.println("=========================================================");
    }
}
