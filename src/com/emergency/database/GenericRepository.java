package com.emergency.database;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Reusable type-safe generic repository for storing and managing
 * emergency domain objects (such as resources, users, or requests).
 *
 * @param <T> the type of objects managed by this repository
 */
public class GenericRepository<T> {
    private final List<T> items;

    public GenericRepository() {
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        if (item != null) {
            items.add(item);
        }
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public T findFirst(Predicate<T> predicate) {
        if (predicate == null) {
            return null;
        }
        for (T item : items) {
            if (predicate.test(item)) {
                return item;
            }
        }
        return null;
    }

    public List<T> filter(Predicate<T> predicate) {
        if (predicate == null) {
            return new ArrayList<>();
        }
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public boolean remove(T item) {
        if (item == null) {
            return false;
        }
        return items.remove(item);
    }

    public boolean removeIf(Predicate<T> predicate) {
        if (predicate == null) {
            return false;
        }
        return items.removeIf(predicate);
    }

    public int count() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}
