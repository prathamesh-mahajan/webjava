package com.sunbeam.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.sunbeam.dto.ProductDTO;
import com.sunbeam.entities.Product;
import com.sunbeam.entities.ProductCategory;
import com.sunbeam.utils.HibernateUtils;

class TestProductDaoImpl {
	private ProductDao productDao;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		HibernateUtils.getFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		HibernateUtils.getFactory().close();
	}

	@BeforeEach
	void setUp() throws Exception {
		productDao=new ProductDaoImpl();
	}

	@AfterEach
	void tearDown() throws Exception {
		productDao=null;
	}

	
	@Test
	void testCandidateRegistration() {

	    Product newProduct = new Product(
	        "titan",
	        "good watch",
	        LocalDate.of(2026, 7, 8),
	        5000.0,
	        200
	    );

	    newProduct.setCategory(ProductCategory.STATIONARY);

	    String message = productDao.addProduct(newProduct);

	    System.out.println(message);

	    assertTrue(message.contains("Product added"));
	}
	@Test
	void testFindByPK() {
	    Product product = productDao.findByPrimaryKey(1L);

	    System.out.println(product);

	    assertNotNull(product);
	}
	
	@Test
	void testGetProductsByPriceRangeAndCategory() {

	    List<Product> products =
	            productDao.getProductsByPriceRangeAndCategory(
	                    10.0, 100.0, ProductCategory.STATIONARY);

	    products.forEach(System.out::println);

	    assertNotNull(products);
	    assertFalse(products.isEmpty());
	}
	
	@Test
	void testGetProductsBeforeDate() {

	    List<ProductDTO> products =
	            productDao.getProductsBeforeDate(
	                    LocalDate.of(2026, 5, 1));

	    products.forEach(System.out::println);

	    assertNotNull(products);
	    assertFalse(products.isEmpty());
	}
	@Test
	void testUpdateProductPrice() {

	    String message = productDao.updateProductPrice("Reynolds Pen", 25.0);

	    System.out.println(message);

	    assertTrue(message.contains("Successfully"));

	    // Verify updated price
	    Product product = productDao.findByPrimaryKey(1L);

	    assertNotNull(product);
	    assertEquals(25.0, product.getPrice());
	}
	@Test
	void testDeleteProductsByCategory() {

	    String message = productDao.deleteProductsByCategory(
	            ProductCategory.CATEGORY_PRODUCT);

	    System.out.println(message);

	    assertNotNull(message);
	    assertTrue(message.contains("Deleted Successfully")
	            || message.contains("No Products Found"));
	}

}
