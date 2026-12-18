package com.sunbeam.dao;
import java.util.List;
import com.sunbeam.entities.ProductCategory;
import com.sunbeam.entities.Product;
import java.time.LocalDate;
import java.util.List;
import com.sunbeam.dto.ProductDTO;
public interface ProductDao {
//add a method for candidate signup
	String addProduct(Product newProduct);
	//add a method for getting user details by id
	Product findByPrimaryKey(Long productId);
	
	// 1. Get products by price range and category
	List<Product> getProductsByPriceRangeAndCategory(
	        Double minPrice, Double maxPrice, ProductCategory category);
	
	// 2. Get product details manufactured before a specific date
	List<ProductDTO> getProductsBeforeDate(LocalDate date);
	
	// 3. Change product price using product name
	String updateProductPrice(String productName, Double newPrice);
	// 4. Delete all products belonging to a category
	String deleteProductsByCategory(ProductCategory category);
}
