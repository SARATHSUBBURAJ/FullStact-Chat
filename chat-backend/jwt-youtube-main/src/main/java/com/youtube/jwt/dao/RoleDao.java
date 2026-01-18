package com.youtube.jwt.dao;

import com.youtube.jwt.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleDao extends JpaRepository<Role, String> {
}
