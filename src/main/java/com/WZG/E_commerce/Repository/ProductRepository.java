package com.WZG.E_commerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.WZG.E_commerce.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

}
