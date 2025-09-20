package com.example.demo.Model;

import com.example.demo.Model.SystemPara;
import com.example.demo.Model.SystemParaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor   // generates constructor for final fields
public class SystemParaService {

    private final SystemParaRepository repository;

    public SystemPara save(SystemPara systemPara) {
        return repository.save(systemPara);
    }

    public List<SystemPara> findAll() {
        return repository.findAll();
    }

    public List<SystemPara> findByProductId(Long productId) {
        return repository.findByProductId(productId);
    }

    public Optional<SystemPara> findById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
