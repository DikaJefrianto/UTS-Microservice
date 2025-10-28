package com.dika.nasabah.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dika.nasabah.model.Nasabah;

public interface NasabahRepository extends JpaRepository<Nasabah, Long> {
}