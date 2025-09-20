package com.example.demo.Controller;

import com.example.demo.Model.SystemPara;
import com.example.demo.Model.SystemParaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system-para")
@RequiredArgsConstructor   // auto constructor injection
public class SystemParaController {

    private final SystemParaService service;

    @PostMapping
    public ResponseEntity<SystemPara> create(@RequestBody SystemPara systemPara) {
        return ResponseEntity.ok(service.save(systemPara));
    }

    @GetMapping
    public ResponseEntity<List<SystemPara>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<SystemPara>> getByProductId(@PathVariable Long productId) {
        return ResponseEntity.ok(service.findByProductId(productId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SystemPara> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
