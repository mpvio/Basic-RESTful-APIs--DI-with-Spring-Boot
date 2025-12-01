package com.example.my_demo.services;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.example.my_demo.repositories.NameRepository;

public class NameServiceImplTest {

    @Test
    void addGetUpdateDeleteFlow() {
        // Assign
        NameRepository repo = new NameRepository();
        NameServiceImpl service = new NameServiceImpl(repo);

        // Act
        Integer id = service.addName("Alice");

        // Assert
        assertNotNull(id);

        // Act
        String fetched = service.getNameById(id).orElse(null);
        // Assert
        assertEquals("Alice", fetched);

        // Act
        List<String> all = service.getAllNames();
        // Assert
        assertEquals(1, all.size());

        // Act
        String update = service.updateName(id, "Alicia");
        // Assert
        assertNotNull(update);
        assertTrue(update.contains("Alice"));

        // Act
        boolean removed = service.removeName(id);
        // Assert
        assertTrue(removed);

        // Act & Assert
        assertFalse(service.getNameById(id).isPresent());
    }

    @Test
    void nullNameThrows() {
        // Assign
        NameRepository repo = new NameRepository();
        NameServiceImpl service = new NameServiceImpl(repo);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.addName(null));
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.updateName(1, null));
    }
}
