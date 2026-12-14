package com.emergency.test;

import com.emergency.database.FilePersistence;
import com.emergency.database.GenericRepository;
import com.emergency.database.RequestDatabase;
import com.emergency.database.RequestStatusStore;
import com.emergency.database.ResourceDatabase;
import com.emergency.database.ResourceIdStore;
import com.emergency.database.UserDatabase;
import com.emergency.exceptions.DuplicateResourceException;
import com.emergency.exceptions.DuplicateUserException;
import com.emergency.exceptions.InvalidResourceException;
import com.emergency.exceptions.ResourceNotFoundException;
import com.emergency.matching.EmergencyAssignment;
import com.emergency.matching.ResourceMatcher;
import com.emergency.request.BloodRequest;
import com.emergency.request.RequestHistory;
import com.emergency.request.RequestManager;
import com.emergency.resource.BloodDonor;
import com.emergency.resource.Resource;
import com.emergency.resource.ResourceManager;
import com.emergency.threads.RequestBuffer;
import com.emergency.threads.RequestProcessor;
import com.emergency.user.AdminVerification;
import com.emergency.user.UserManager;

public class ProjectTest {

    public static void main(String[] args) throws Exception {
        testUserManagement();
        testResourceAndExceptions();
        testMatchingAndThreads();
        testGenericsStreamsAndBuffer();
        testFilePersistence();
        System.out.println("ALL PROJECT TESTS PASSED SUCCESSFULLY!");
    }

    private static void testUserManagement() throws Exception {
        UserDatabase udb = new UserDatabase();
        UserManager um = new UserManager(udb);

        um.registerUser("U101", "Rahul Sharma", "9876543210", "Delhi", "Pooja", "Sister", "9876500001");
        assert um.loginUser("U101") : "Registered user should log in";
        assert !um.loginUser("U999") : "Unknown user should fail login";

        boolean dupCaught = false;
        try {
            um.registerUser("U101", "Rahul", "9876543210", "Delhi", "Pooja", "Sister", "9876500001");
        } catch (DuplicateUserException e) {
            dupCaught = true;
        }
        assert dupCaught : "DuplicateUserException must be thrown";

        boolean invalidPhone = false;
        try {
            um.registerUser("U102", "Test", "123", "Delhi", "Pooja", "Sister", "9876500001");
        } catch (IllegalArgumentException e) {
            invalidPhone = true;
        }
        assert invalidPhone : "Invalid phone must throw IllegalArgumentException";
    }

    private static void testResourceAndExceptions() throws Exception {
        ResourceDatabase rdb = new ResourceDatabase();
        ResourceIdStore idStore = new ResourceIdStore();
        ResourceManager rm = new ResourceManager(rdb, idStore);

        rm.addBloodDonor("RES-B1", "Dr. Amit", "9123456780", "Delhi", "O+", 29);

        boolean dupResource = false;
        try {
            rm.addBloodDonor("RES-B1", "Other", "9123456781", "Delhi", "A+", 25);
        } catch (DuplicateResourceException e) {
            dupResource = true;
        }
        assert dupResource : "DuplicateResourceException must be thrown";

        boolean invalidAge = false;
        try {
            rm.addBloodDonor("RES-B2", "Young", "9123456781", "Delhi", "A+", 15);
        } catch (InvalidResourceException e) {
            invalidAge = true;
        }
        assert invalidAge : "InvalidResourceException must be thrown for age < 18";

        AdminVerification av = new AdminVerification(rdb);
        assert av.approveProvider("RES-B1") && av.isApproved("RES-B1");
        assert av.rejectProvider("RES-B1") && !av.isApproved("RES-B1");
    }

    private static void testMatchingAndThreads() throws Exception {
        ResourceDatabase rdb = new ResourceDatabase();
        ResourceIdStore idStore = new ResourceIdStore();
        ResourceManager rm = new ResourceManager(rdb, idStore);
        rm.addBloodDonor("RES-B1", "Dr. Amit", "9123456780", "Delhi", "O+", 29);

        RequestDatabase reqDb = new RequestDatabase();
        RequestStatusStore statusStore = new RequestStatusStore();
        RequestHistory history = new RequestHistory();
        RequestManager reqMgr = new RequestManager(reqDb, statusStore, history);
        ResourceMatcher matcher = new ResourceMatcher(rdb);
        RequestProcessor processor = new RequestProcessor(reqDb, statusStore, history, matcher);

        reqMgr.registerBloodRequest("REQ-B1", "Meera", "9876543999", "Delhi", "CRITICAL", "O+", 2);
        processor.processNextPendingRequest();

        assert history.getHistoryList().size() == 1 : "History should record processed request";
        assert "MATCHED".equals(history.getHistoryList().get(0).getStatus()) : "Request should be MATCHED";

        boolean notFound = false;
        try {
            matcher.match(new BloodRequest("REQ-B2", "Suresh", "9876543000", "Delhi", "HIGH", "AB-", 1));
        } catch (ResourceNotFoundException e) {
            notFound = true;
        }
        assert notFound : "ResourceNotFoundException expected when no compatible donor is available";
    }

    private static void testGenericsStreamsAndBuffer() throws Exception {
        GenericRepository<BloodDonor> repo = new GenericRepository<>();
        repo.add(new BloodDonor("R1", "Amit", "9876543210", "Delhi", "O+", 28));
        repo.add(new BloodDonor("R2", "Neha", "9876543211", "Mumbai", "A+", 26));
        assert repo.count() == 2;
        assert repo.filter(d -> d.getCity().equalsIgnoreCase("Delhi")).size() == 1;

        ResourceDatabase rdb = new ResourceDatabase();
        rdb.addResource(new BloodDonor("R1", "Amit", "9876543210", "Delhi", "O+", 28));
        rdb.addResource(new BloodDonor("R2", "Neha", "9876543211", "Mumbai", "A+", 26));
        assert rdb.getDistinctCities().size() == 2;
        assert rdb.filterAvailableByCity("Delhi").size() == 1;

        RequestBuffer buffer = new RequestBuffer(2);
        BloodRequest sample = new BloodRequest("REQ-BUF", "Test", "9876543210", "Delhi", "HIGH", "O+", 1);
        Thread producer = new Thread(() -> {
            try {
                buffer.produce(sample);
            } catch (InterruptedException ignored) {
            }
        });
        producer.start();
        assert buffer.consume().getRequestId().equals("REQ-BUF");
        producer.join();
    }

    private static void testFilePersistence() throws Exception {
        UserDatabase udb = new UserDatabase();
        UserManager um = new UserManager(udb);
        um.registerUser("U501", "File User", "9876543210", "Pune", "Contact", "Friend", "9876543211");
        FilePersistence.saveUsers(udb.getAllUsers());

        UserDatabase loadedDb = new UserDatabase();
        FilePersistence.loadUsers(loadedDb);
        assert loadedDb.isUserExists("U501") : "Saved user should load back from CSV";
    }
}
