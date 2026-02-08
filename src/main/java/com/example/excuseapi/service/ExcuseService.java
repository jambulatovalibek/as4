
package com.example.excuseapi.service;
import com.example.excuseapi.model.Excuse;
import java.util.List;
public interface ExcuseService {
    List<Excuse> getAll();
    Excuse getById(Long id);
    Excuse save(Excuse excuse);
    void delete(Long id);
    List<Excuse> search(String situation);
}
