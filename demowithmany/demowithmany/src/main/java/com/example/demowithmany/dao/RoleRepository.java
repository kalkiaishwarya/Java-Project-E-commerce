package com.example.demowithmany.dao;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demowithmany.model.*;

public interface RoleRepository extends JpaRepository<Role, Long> {

	
	 Optional<Role> findByName(String name);

}
