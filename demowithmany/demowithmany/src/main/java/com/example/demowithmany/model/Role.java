package com.example.demowithmany.model;

import jakarta.persistence.*;

@Entity
public class Role {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;  // e.g. "ROLE_USER", "ROLE_ADMIN"
	public Role() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Role(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
    
	
}
