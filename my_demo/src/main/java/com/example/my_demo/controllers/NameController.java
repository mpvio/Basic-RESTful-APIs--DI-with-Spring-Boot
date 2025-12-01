package com.example.my_demo.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.my_demo.services.NameService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/names")
public class NameController {

	private final NameService service;

	// field injection
	public NameController(NameService nameService) {
		this.service = nameService;
	}

	@PostMapping
	public ResponseEntity<Map<String, Object>> add(@RequestBody Map<String, String> request) {	
		String name = request.get("name");
		Integer id = service.addName(name);

		return ResponseEntity.ok(Map.of (
			"id", id,
			"name", name
		));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getName(@PathVariable Integer id) {
		return service.getNameById(id).map(name -> ResponseEntity.ok(Map.of(
			"id", id,
			"name", name
		))).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
			"error", "id not found"
		)));
	}

	@GetMapping
	public ResponseEntity<Map<String, Object>> getAllNames() {
		List<String> names = service.getAllNames();
		return ResponseEntity.ok(Map.of(
			"names", names,
			"count", names.size()
		));
	}

	@PutMapping("/{id}/name/{name}")
	public ResponseEntity<Map<String, Object>> update(@PathVariable Integer id, @PathVariable String name) {
		String result = service.updateName(id, name);
		
		return ResponseEntity.ok(Map.of(
			"outcome", result
		));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, Object>> delete(@PathVariable Integer id) {
		var outcome = service.removeName(id) ? "deleted" : "id not found";

		return ResponseEntity.ok(Map.of(
			"outcome", outcome
		));
	}
	
	

}
