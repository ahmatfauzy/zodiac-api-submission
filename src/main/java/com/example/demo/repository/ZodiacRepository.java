package com.example.demo.repository;

import com.example.demo.entity.Zodiac;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ZodiacRepository extends JpaRepository<Zodiac, Long> {
}
