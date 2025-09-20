package com.example.demo.Model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SystemParaRepository extends JpaRepository<SystemPara, Long> {
    List<SystemPara> findByProductId(Long productId);
}
