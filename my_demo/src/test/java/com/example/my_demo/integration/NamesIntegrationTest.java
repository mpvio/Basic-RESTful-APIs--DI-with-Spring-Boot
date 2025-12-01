package com.example.my_demo.integration;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;
import static org.junit.jupiter.api.Assertions.*;

import com.example.my_demo.controllers.NameController;
import com.example.my_demo.controllers.HelloController;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class NamesIntegrationTest {

    @Autowired
    private NameController nameController;

    @Autowired
    private HelloController helloController;

    @Test
    void fullNamesFlowAndHello() throws Exception {
        // Assign
        // add
        // Act
        ResponseEntity<Map<String, Object>> post = nameController.add(Map.of("name", "Integration"));
        // Assert
        assertEquals(200, post.getStatusCode().value());

        // Act
        Map<String, Object> resp = (Map<String, Object>) post.getBody();
        Number idNum = (Number) resp.get("id");
        Integer id = idNum.intValue();

        // Act
        ResponseEntity<?> getById = nameController.getName(id);
        // Assert
        assertEquals(200, getById.getStatusCode().value());
        @SuppressWarnings("unchecked")
        Map<String, Object> body1 = (Map<String, Object>) getById.getBody();
        assertEquals("Integration", body1.get("name"));

        // Act
        ResponseEntity<Map<String, Object>> all = nameController.getAllNames();
        // Assert
        assertEquals(200, all.getStatusCode().value());
        Number count = (Number) all.getBody().get("count");
        assertEquals(1, count.intValue());

        // Act
        ResponseEntity<Map<String, Object>> update = nameController.update(id, "NewName");
        // Assert
        assertEquals(200, update.getStatusCode().value());
        assertTrue(((String) update.getBody().get("outcome")).contains("Integration"));

        // Act
        ResponseEntity<Map<String, Object>> deleted = nameController.delete(id);
        // Assert
        assertEquals(200, deleted.getStatusCode().value());
        assertEquals("deleted", deleted.getBody().get("outcome"));

        // Act
        ResponseEntity<?> after = nameController.getName(id);
        // Assert
        assertEquals(404, after.getStatusCode().value());

        // Act (hello endpoint direct call)
        String hello = helloController.helloWorld();
        // Assert
        assertEquals("Hello, World!", hello);
        Object broken = helloController.brokenHello();
        @SuppressWarnings("unchecked")
        Map<String, Object> brokenMap = new com.fasterxml.jackson.databind.ObjectMapper().convertValue(broken, Map.class);
        // Assert
        assertEquals("Hello, ", brokenMap.get("hello"));
        assertEquals("World!", brokenMap.get("world"));
    }
}
