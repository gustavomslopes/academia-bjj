package com.academia.jiujitsu.repository;

import com.academia.jiujitsu.model.Atleta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtletaRepository extends JpaRepository<Atleta, Integer> {
}