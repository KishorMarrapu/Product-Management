package com.WZG.E_commerce.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.WZG.E_commerce.DTO.ProductDTO;
import com.WZG.E_commerce.Entity.Product;
import com.WZG.E_commerce.Mapper.ProductMapper;
import com.WZG.E_commerce.Service.ProductService;

@RestController
@RequestMapping("/Product")
public class ProductController {
	
    private final ProductService productService;
    private final ProductMapper productMapper; 

    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }
	
	
	@PostMapping("/saveProduct")
	public   ProductDTO   saveProduct(@RequestBody Product product) {
	  Product createdProduct=	productService.saveProduct(product);
	  return productMapper.toDto(createdProduct);
	}
}
