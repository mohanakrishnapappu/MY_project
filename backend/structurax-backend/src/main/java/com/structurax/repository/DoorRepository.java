package com.structurax.repository;

import com.structurax.entity.Door;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoorRepository
        extends JpaRepository<Door, Long> {

    List<Door> findByDesignProjectId(Long designProjectId);
}