package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ImportRecord;

@Repository
public interface ImportRecordRepository extends JpaRepository<ImportRecord, Long> {

}