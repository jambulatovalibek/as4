
package com.example.excuseapi.controller;
import com.example.excuseapi.model.Excuse;
import com.example.excuseapi.service.ExcuseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/excuses")
@RequiredArgsConstructor
public class ExcuseController {
    private final ExcuseService service;
    @GetMapping public List<Excuse> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Excuse getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public Excuse create(@RequestBody Excuse excuse) { return service.save(excuse); }
    @PutMapping("/{id}") public Excuse update(@PathVariable Long id, @RequestBody Excuse excuse) { excuse.setId(id); return service.save(excuse); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
    @GetMapping("/search") public List<Excuse> search(@RequestParam String situation) { return service.search(situation); }
}
