package com.dailycodebuffer.spring_data_jpa.repository;

import com.dailycodebuffer.spring_data_jpa.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.UUID;

public interface RoleRepo extends JpaRepository<Role, UUID> {
}
