package com.example.my_demo.services;

import java.util.List;
import java.util.Optional;

public interface INameService {
    Integer addName(String name);
    Optional<String> getNameById(Integer id);
    List<String> getAllNames();
    String updateName(Integer id, String name);
    boolean removeName(Integer id);
}
