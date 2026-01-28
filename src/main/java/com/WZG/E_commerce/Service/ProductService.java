package com.WZG.E_commerce.Service;

import org.springframework.stereotype.Service;

import com.WZG.E_commerce.Entity.Product;
import com.WZG.E_commerce.Repository.ProductRepository;

@Service
public class ProductService {
	
	private ProductRepository productRepository;  
	
	public ProductService(ProductRepository repo) {
		this.productRepository = repo;	
	}


	public Product saveProduct(Product product) {
		
	Product savedProduct=	productRepository.save(product);
	
	return savedProduct;
	
	}
   


}
