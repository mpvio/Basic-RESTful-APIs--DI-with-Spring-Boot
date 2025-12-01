package com.example.my_demo.repositories;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Repository;

@Repository
public class NameRepository {
    private final ConcurrentHashMap<Integer, String> storage = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public Integer create(String name) {
        Integer id = idCounter.getAndIncrement();
        storage.put(id, name);
        return id;
    }

    public String readById(Integer id) {
        return storage.get(id);
    }

    public Collection<String> readAll() {
        return storage.values();
    }

    public String update(Integer id, String newName) {
        String oldName = readById(id);
        if (oldName == null) {
            return null;
        }
        storage.put(id, newName);
        return String.format("%s -> %s", oldName, newName);
    }

    public boolean delete(Integer id) {
        return storage.remove(id) != null;
    }
}
