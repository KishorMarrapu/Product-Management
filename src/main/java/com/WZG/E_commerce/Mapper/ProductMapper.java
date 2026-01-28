package com.WZG.E_commerce.Mapper;

import org.mapstruct.Mapper;

import com.WZG.E_commerce.DTO.ProductDTO;
import com.WZG.E_commerce.Entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {		
		ProductDTO toDto(Product product);
}



