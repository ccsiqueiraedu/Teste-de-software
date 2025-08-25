package org.example.library;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/library")
public class LibraryController {
    private final Map<String,Integer> catalog = new HashMap<>();

    public LibraryController() {
        catalog.put("book1", 2);
        catalog.put("book2", 1);
    }

    @PostMapping("/reserve")
    public ResponseEntity<Map<String,Object>> reserve(@RequestParam String id) {
        int available = catalog.getOrDefault(id,0);
        if (available <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error","unavailable"));
        }
        catalog.put(id, available-1);
        return ResponseEntity.ok(Map.of("reserved",id,"remaining",available-1));
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<Map<String,Object>> status(@PathVariable String id) {
        return ResponseEntity.ok(Map.of("id",id,"available",catalog.getOrDefault(id,0)));
    }
}
