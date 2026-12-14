package com.emergency.threads;

import java.util.LinkedList;
import com.emergency.request.EmergencyRequest;

public class RequestBuffer {
    private final LinkedList<EmergencyRequest> buffer = new LinkedList<>();
    private final int capacity;

    public RequestBuffer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void produce(EmergencyRequest request) throws InterruptedException {
        while (buffer.size() >= capacity) {
            wait();
        }
        buffer.addLast(request);
        notifyAll();
    }

    public synchronized EmergencyRequest consume() throws InterruptedException {
        while (buffer.isEmpty()) {
            wait();
        }
        EmergencyRequest req = buffer.removeFirst();
        notifyAll();
        return req;
    }

    public synchronized int size() {
        return buffer.size();
    }
}
