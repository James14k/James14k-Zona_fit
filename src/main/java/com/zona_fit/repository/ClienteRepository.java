package com.zona_fit.repository;

import com.zona_fit.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente , Integer> {
}
