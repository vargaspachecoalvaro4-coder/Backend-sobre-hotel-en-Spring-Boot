package com.alvaro.demo.repository;

import com.alvaro.demo.model.Huesped;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HuespedRepository extends JpaRepository<Huesped, Long> {
}
