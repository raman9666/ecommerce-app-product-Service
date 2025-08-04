package com.productService.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.productService.entity.Product;

public interface ProductService {
	
	public Product saveProduct(Product product);
	public Product getProduct(Long id);
	public Product updateProduct(Long id, Product product);
	public Page<Product> getAllProduct(Pageable pageable);
	public void deleteProduct(Long id);
	

}
