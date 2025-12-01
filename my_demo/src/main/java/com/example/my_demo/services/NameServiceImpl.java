package com.example.my_demo.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.my_demo.repositories.NameRepository;

@Service
public class NameServiceImpl implements NameService {

    private final NameRepository repository;

    // constructor injection
    public NameServiceImpl(NameRepository nameRepository) {
        this.repository = nameRepository;
    }

    @Override
    public Integer addName(String name) {
        if (name == null) throw new IllegalArgumentException("Name cannot be null.");
        return repository.create(name);
    }

    @Override
    public Optional<String> getNameById(Integer id) {
        String name = repository.readById(id);
        return Optional.ofNullable(name);
    }

    @Override
    public List<String> getAllNames() {
        return repository.readAll().stream().collect(Collectors.toList());
    }

    @Override
    public String updateName(Integer id, String name) {
        if (name == null) throw new IllegalArgumentException("Name cannot be null.");
        return repository.update(id, name);
    }

    @Override
    public boolean removeName(Integer id) {
        return repository.delete(id);
    }
}
