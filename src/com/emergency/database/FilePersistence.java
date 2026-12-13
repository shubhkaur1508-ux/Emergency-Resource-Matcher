package com.emergency.database;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import com.emergency.resource.Ambulance;
import com.emergency.resource.BloodDonor;
import com.emergency.resource.OxygenSupplier;
import com.emergency.resource.Resource;
import com.emergency.resource.Volunteer;
import com.emergency.user.EmergencyContact;
import com.emergency.user.User;

public class FilePersistence {
    private static final String DATA_DIR = "data";

    public static void saveUsers(List<User> users) throws IOException {
        ensureDataDir();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "/users.csv"))) {
            writer.write("userId,fullName,phone,city,contactName,relationship,contactPhone");
            writer.newLine();
            for (User u : users) {
                EmergencyContact ec = u.getEmergencyContact();
                String line = String.join(",",
                        safe(u.getUserId()),
                        safe(u.getFullName()),
                        safe(u.getPhoneNumber()),
                        safe(u.getCity()),
                        ec != null ? safe(ec.getContactName()) : "",
                        ec != null ? safe(ec.getRelationship()) : "",
                        ec != null ? safe(ec.getContactNumber()) : "");
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static void loadUsers(UserDatabase userDb) throws IOException {
        File file = new File(DATA_DIR + "/users.csv");
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 7 && !userDb.isUserExists(parts[0])) {
                    EmergencyContact ec = new EmergencyContact(parts[4], parts[5], parts[6]);
                    userDb.addUser(new User(parts[0], parts[1], parts[2], parts[3], ec));
                }
            }
        }
    }

    public static void saveResources(List<Resource> resources) throws IOException {
        ensureDataDir();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "/resources.csv"))) {
            writer.write("resourceId,type,name,phone,city,available,detail1,detail2");
            writer.newLine();
            for (Resource r : resources) {
                String d1 = "";
                String d2 = "";
                if (r instanceof BloodDonor) {
                    BloodDonor bd = (BloodDonor) r;
                    d1 = bd.getBloodGroup();
                    d2 = String.valueOf(bd.getAge());
                } else if (r instanceof OxygenSupplier) {
                    OxygenSupplier os = (OxygenSupplier) r;
                    d1 = String.valueOf(os.getCylinderCapacityLiters());
                    d2 = String.valueOf(os.getAvailableCylinders());
                } else if (r instanceof Ambulance) {
                    Ambulance amb = (Ambulance) r;
                    d1 = amb.getVehicleNumber();
                    d2 = amb.getAmbulanceType();
                } else if (r instanceof Volunteer) {
                    Volunteer vol = (Volunteer) r;
                    d1 = vol.getSkillArea();
                    d2 = vol.getAvailabilityHours();
                }
                String line = String.join(",",
                        safe(r.getResourceId()),
                        safe(r.getResourceType()),
                        safe(r.getName()),
                        safe(r.getContactNumber()),
                        safe(r.getCity()),
                        String.valueOf(r.isAvailable()),
                        safe(d1),
                        safe(d2));
                writer.write(line);
                writer.newLine();
            }
        }
    }

    private static void ensureDataDir() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private static String safe(String val) {
        return val == null ? "" : val.replace(",", " ").trim();
    }
}
