package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "system_para")
@Data                   // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor      // no-args constructor
@AllArgsConstructor     // all-args constructor
@Builder                // builder pattern support
public class SystemPara {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    private Float voltage;
    private Float current;
    private Float power;
    private Float energy;
    private Float battery;

    @Column(name = "timestamp", nullable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime timestamp;
}
