package com.springbootapp.mcpmi_events_api.repositories;

import com.springbootapp.mcpmi_events_api.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

}
