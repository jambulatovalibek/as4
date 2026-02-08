
package com.example.excuseapi.service.impl;
import com.example.excuseapi.model.Excuse;
import com.example.excuseapi.repository.ExcuseRepository;
import com.example.excuseapi.service.ExcuseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ExcuseServiceImpl implements ExcuseService {
    private final ExcuseRepository repo;
    public List<Excuse> getAll() { return repo.findAll(); }
    public Excuse getById(Long id) { return repo.findById(id).orElseThrow(); }
    public Excuse save(Excuse excuse) { return repo.save(excuse); }
    public void delete(Long id) { repo.deleteById(id); }
    public List<Excuse> search(String situation) { return repo.findBySituationContainingIgnoreCase(situation); }
}
