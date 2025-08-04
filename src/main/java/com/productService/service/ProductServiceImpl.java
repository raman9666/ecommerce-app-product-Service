package com.productService.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.productService.entity.Product;
import com.productService.exception.ProductNotFoundException;
import com.productService.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Override
	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}

	@Override
	public Product getProduct(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with productId: " + id));
	}

	@Override
	public Product updateProduct(Long id, Product product) {

		Product product1 = productRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("product not found with this productId: " + id));

		product1.setName(product.getName());
		product1.setPrice(product.getPrice());

		// Product product2 = productRepository.save(product1);

		return productRepository.save(product1);
	}

	@Override
	public Page<Product> getAllProduct(Pageable pageable) {

		Page<Product> allProducts = productRepository.findAll(pageable);
		if (allProducts.isEmpty()) {
			throw new ProductNotFoundException("No products available in the catalog.");
		}
		return allProducts;
	}

	@Override
	public void deleteProduct(Long id) {

		if (!productRepository.existsById(id)) {
			throw new ProductNotFoundException("product not found with this id: " + id);
		}
		productRepository.deleteById(id);
	}

}
