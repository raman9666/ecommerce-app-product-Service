package com.productService.controller;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productService.entity.Product;
import com.productService.service.ProductService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveProduct(@RequestBody Product product) {
		Product saveProduct = productService.saveProduct(product);
		Map<String, Object> response = new LinkedHashMap<>();
		response.put("timeStamp", LocalDateTime.now());
		response.put("status", HttpStatus.CREATED.value());
		response.put("message", "product saved succussfully");
		response.put("account", saveProduct);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/getProduct/{id}")
	public Product getProductById(@PathVariable Long id) {
		Product product = productService.getProduct(id);
		return product;
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<Map<String, Object>> updateProductById(@PathVariable Long id, @RequestBody Product product) {
		Product updateProduct = productService.updateProduct(id, product);

		Map<String, Object> response = new LinkedHashMap<>();
		response.put("timeStamp", LocalDateTime.now());
		response.put("status", HttpStatus.CREATED.value());
		response.put("message", "product saved succussfully");
		response.put("account", updateProduct);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/getAll")
	public ResponseEntity<Page<Product>> getAllProducts(
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "4") int size) {
		PageRequest pageRequest = PageRequest.of(page, size);
		Page<Product> allAccounts = productService.getAllProduct(pageRequest);
		return ResponseEntity.ok(allAccounts);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteProductById(@PathVariable Long id) {
		productService.deleteProduct(id);

		Map<String, Object> response = new LinkedHashMap<>();
		response.put("timeStamp", LocalDateTime.now());
		response.put("status", HttpStatus.CREATED.value());
		response.put("message", "product deleted succussfully");
		response.put("prodcuct id", id);

		return ResponseEntity.ok(response);
	}

}
