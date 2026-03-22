package com.boot.Rest.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.boot.Rest.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

}
