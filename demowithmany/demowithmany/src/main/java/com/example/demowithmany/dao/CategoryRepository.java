package com.example.demowithmany.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demowithmany.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> { }
