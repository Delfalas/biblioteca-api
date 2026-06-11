package com.javanauta.biblioteca_api.repository;

import com.javanauta.biblioteca_api.entity.Obra;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObraRepository extends JpaRepository<Obra, Long> {
}
