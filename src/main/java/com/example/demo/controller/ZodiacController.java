package com.example.demo.controller;

import com.example.demo.entity.Zodiac;
import com.example.demo.repository.ZodiacRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zodiacs")
public class ZodiacController {

    private final ZodiacRepository zodiacRepository;

    public ZodiacController(ZodiacRepository zodiacRepository) {
        this.zodiacRepository = zodiacRepository;
    }

    // CREATE
    @PostMapping
    public Zodiac createZodiac(@RequestBody Zodiac zodiac) {
        return zodiacRepository.save(zodiac);
    }

    // CREATE banyak zodiac sekaligus
    @PostMapping
    public List<Zodiac> createZodiacs(@RequestBody List<Zodiac> zodiacs) {
        return zodiacRepository.saveAll(zodiacs);
    }


    // READ ALL
    @GetMapping
    public List<Zodiac> getAllZodiacs() {
        return zodiacRepository.findAll();
    }

    // READ by ID
    @GetMapping("/{id}")
    public ResponseEntity<Zodiac> getZodiacById(@PathVariable Long id) {
        return zodiacRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Zodiac> updateZodiac(@PathVariable Long id, @RequestBody Zodiac zodiacDetails) {
        return zodiacRepository.findById(id)
                .map(zodiac -> {
                    zodiac.setNama(zodiacDetails.getNama());
                    zodiac.setBerita_baik(zodiacDetails.getBerita_baik());
                    zodiac.setBerita_buruk(zodiacDetails.getBerita_buruk());
                    return ResponseEntity.ok(zodiacRepository.save(zodiac));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteZodiac(@PathVariable Long id) {
        return zodiacRepository.findById(id)
                .map(zodiac -> {
                    zodiacRepository.delete(zodiac);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
