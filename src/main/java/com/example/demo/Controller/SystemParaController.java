package com.example.demo.Controller;

import com.example.demo.Model.SystemPara;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Model.SystemParaRepository;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/req/system")
@CrossOrigin(origins = "http://localhost:8080")
@RequiredArgsConstructor
public class SystemParaController {

    private final SystemParaRepository systemParaRepository;

    @PostMapping("/update")
    public SystemPara saveOrUpdateSystemPara(@RequestBody SystemPara para) {
        return systemParaRepository.findByProductId(para.getProductId())
                .map(existing -> {
                    // update existing product row
                    existing.setVoltage(para.getVoltage());
                    existing.setCurrent(para.getCurrent());
                    existing.setPower(para.getPower());
                    existing.setEnergy(para.getEnergy());
                    existing.setBattery(para.getBattery());
                    existing.setTimestamp(LocalDateTime.now());
                    existing.setTemperature(para.getTemperature());
                    existing.setHumidity(para.getHumidity());
                    existing.setVibration(para.getVibration());
                    existing.setLight(para.getLight());
                    existing.setAmmonia(para.getAmmonia());
                    existing.setCo2(para.getCo2());

                    return systemParaRepository.save(existing);
                })
                .orElseGet(() -> {
                    // create new row if productId does not exist
                    para.setTimestamp(LocalDateTime.now());
                    return systemParaRepository.save(para);
                });
    }

    @GetMapping("/{productId}")
    public SystemPara getSystemPara(@PathVariable String productId) {
        return systemParaRepository.findByProductId(productId).orElse(null);
    }
}
