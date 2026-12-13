package com.emergency.database;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import com.emergency.resource.Resource;

/**
 * In-memory storage layer for resources using ArrayList collection.
 */
public class ResourceDatabase {
    private ArrayList<Resource> resourceList;

    public ResourceDatabase() {
        this.resourceList = new ArrayList<Resource>();
    }

    public void addResource(Resource resource) {
        if (resource != null) {
            resourceList.add(resource);
        }
    }

    public ArrayList<Resource> getAllResources() {
        return resourceList;
    }

    public Resource findResourceById(String resourceId) {
        for (int i = 0; i < resourceList.size(); i++) {
            Resource r = resourceList.get(i);
            if (r.getResourceId().equalsIgnoreCase(resourceId)) {
                return r;
            }
        }
        return null;
    }

    public ArrayList<Resource> getResourcesByType(String resourceType) {
        ArrayList<Resource> filtered = new ArrayList<Resource>();
        for (int i = 0; i < resourceList.size(); i++) {
            Resource r = resourceList.get(i);
            if (r.getResourceType().equalsIgnoreCase(resourceType)) {
                filtered.add(r);
            }
        }
        return filtered;
    }

    public int getResourceCount() {
        return resourceList.size();
    }

    public ArrayList<Resource> filterAvailableByCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            return new ArrayList<Resource>();
        }
        String targetCity = city.trim();
        return resourceList.stream()
                .filter(r -> r.isAvailable() && r.getCity() != null && r.getCity().equalsIgnoreCase(targetCity))
                .sorted((a, b) -> {
                    String nameA = a.getName() != null ? a.getName() : "";
                    String nameB = b.getName() != null ? b.getName() : "";
                    return nameA.compareToIgnoreCase(nameB);
                })
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public List<String> getDistinctCities() {
        return resourceList.stream()
                .map(Resource::getCity)
                .filter(c -> c != null && !c.trim().isEmpty())
                .distinct()
                .sorted(String::compareToIgnoreCase)
                .collect(Collectors.toList());
    }
}
