package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "system_para")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemPara {


    @Id
    @Column(unique = true, nullable = false)  // ensures only one row per productId
    private String productId;

    private Float voltage;
    private Float current;
    private Float power;
    private Float energy;
    private Float battery;

    private Float temperature;
    private Float humidity;
    private Float vibration;
    private Float light;
    private Float ammonia;
    private Float co2;

    @Column(name = "timestamp")
    private LocalDateTime timestamp = LocalDateTime.now();
}
