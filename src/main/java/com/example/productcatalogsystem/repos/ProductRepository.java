package com.example.productcatalogsystem.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productcatalogsystem.models.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
