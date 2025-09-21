package com.example.demo.Model;

import com.example.demo.Model.SystemPara;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SystemParaRepository extends JpaRepository<SystemPara, String> {
    Optional<SystemPara> findByProductId(String productId);
}
