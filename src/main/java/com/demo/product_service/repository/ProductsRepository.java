package com.demo.product_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.product_service.entity.Product;

@Repository
public interface ProductsRepository extends JpaRepository<Product, Long>{

}
