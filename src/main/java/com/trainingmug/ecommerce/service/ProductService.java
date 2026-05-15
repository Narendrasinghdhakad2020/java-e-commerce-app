package com.trainingmug.ecommerce.service;

import com.trainingmug.ecommerce.exception.ProductExistsException;
import com.trainingmug.ecommerce.exception.ProductNotFoundException;
import com.trainingmug.ecommerce.model.Product;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/*
 * ProductService defines the contract (interface) for all product-related
 * business operations. ProductServiceImpl must implement every method here.
 *
 * An interface only declares method signatures — no method bodies.
 * The implementing class provides the actual logic.
 */
public interface ProductService {

 // =========================
 // CRUD OPERATIONS
 // =========================

 /*
  * TODO: Declare the following CRUD method signatures:
  *
  *   Product save(Product product) throws ProductExistsException;
  *       → Saves a new product; throws exception if product ID already exists.
  *
  *   Product getById(int id) throws ProductNotFoundException;
  *       → Retrieves a product by its ID; throws exception if not found.
  *
  *   List<Product> getAll();
  *       → Returns all products in the system.
  *
  *   Product update(int id, Product product) throws ProductNotFoundException;
  *       → Updates the product with the given ID; throws exception if not found.
  *
  *   void delete(int id) throws ProductNotFoundException;
  *       → Deletes the product with the given ID; throws exception if not found.
  */


 // =========================
 // FILTER OPERATIONS
 // =========================

 /*
  * TODO: Declare the following filter method signatures:
  *
  *   List<Product> getProductsByAvailability(boolean isAvailable);
  *       → Returns products filtered by their availability status.
  *
  *   List<Product> getProductsByCategory(String category);
  *       → Returns products that belong to the specified category.
  *
  *   List<Product> getProductsByPriceGreaterThan(int price);
  *       → Returns products whose MRP is greater than the given price.
  *
  *   List<Product> getProductsByPriceLessThan(int price);
  *       → Returns products whose MRP is less than the given price.
  *
  *   List<Product> getProductsAfterYear(int year);
  *       → Returns products manufactured after the specified year.
  *
  *   List<Product> getAvailableProductsAbovePrice(double price);
  *       → Returns products that are available AND priced above the given value.
  */


 // =========================
 // BASIC INFO OPERATIONS
 // =========================

 /*
  * TODO: Declare the following basic info method signatures:
  *
  *   List<String> getAllProductNames();
  *       → Returns a list of all product names.
  *
  *   long countProductsBasedOnAvailability(boolean availableStatus);
  *       → Counts how many products match the given availability status.
  *
  *   boolean hasProductFromCompany(String company);
  *       → Returns true if at least one product belongs to the given company.
  *
  *   boolean areAllProductsAvailable();
  *       → Returns true only if every product is currently available.
  *
  *   Optional<Product> findFirstProduct();
  *       → Returns the first product in the list, wrapped in Optional.
  *
  *   List<String> getUniqueCategories();
  *       → Returns a list of distinct category names (no duplicates).
  */


 // =========================
 // SORTING & TOP N
 // =========================

 /*
  * TODO: Declare the following sorting method signatures:
  *
  *   List<Product> getTopNExpensiveProducts(int n);
  *       → Returns the top N most expensive products, sorted by price descending.
  *
  *   List<Product> sortProductsByPriceAsc();
  *       → Returns all products sorted by MRP from lowest to highest.
  *
  *   List<Product> sortProductsByNameDesc();
  *       → Returns all products sorted by name in reverse alphabetical order.
  */


 // =========================
 // AGGREGATION OPERATIONS
 // =========================

 /*
  * TODO: Declare the following aggregation method signatures:
  *
  *   Integer getTotalInventoryValue();
  *       → Returns the sum of MRP of all products.
  *
  *   double getTotalDiscountedValue();
  *       → Returns the total discount value across all products.
  *         Formula per product: maxRetailPrice * discountPercentage / 100
  */


 // =========================
 // GROUPING & PARTITIONING
 // =========================

 /*
  * TODO: Declare the following grouping method signatures:
  *
  *   Map<String, Long> countProductsByCategory();
  *       → Returns a map of category → count of products in that category.
  *
  *   Map<String, List<Product>> groupProductsByCategory();
  *       → Groups all products by their category.
  *
  *   Map<String, List<Product>> groupProductsByCompany();
  *       → Groups all products by their company/brand.
  *
  *   Map<Boolean, List<Product>> partitionByAvailability();
  *       → Partitions products into two groups: true (available) and false (not available).
  */


 // =========================
 // MIN / MAX
 // =========================

 /*
  * TODO: Declare the following min/max method signatures:
  *
  *   Product getMaxPricedProduct() throws ProductNotFoundException;
  *       → Returns the product with the highest MRP.
  *
  *   Product getMinPricedProduct() throws ProductNotFoundException;
  *       → Returns the product with the lowest MRP.
  */


 // =========================
 // MAP OPERATIONS
 // =========================

 /*
  * TODO: Declare the following map method signatures:
  *
  *   Map<Integer, Product> getProductMapById();
  *       → Returns a map where key = product ID, value = Product object.
  *
  *   Map<String, Double> getAveragePriceByCategory();
  *       → Returns a map of category → average MRP of products in that category.
  *
  *   Map<String, List<Product>> getTop3ProductsByCategory();
  *       → Returns a map of category → top 3 most expensive products in that category.
  */

}