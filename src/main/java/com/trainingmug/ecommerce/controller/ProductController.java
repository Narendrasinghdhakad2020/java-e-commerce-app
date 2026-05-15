package com.trainingmug.ecommerce.controller;


import com.trainingmug.ecommerce.exception.ProductExistsException;
import com.trainingmug.ecommerce.exception.ProductNotFoundException;
import com.trainingmug.ecommerce.model.Product;
import com.trainingmug.ecommerce.service.ProductService;
import com.trainingmug.ecommerce.service.ProductServiceImpl;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/*
 * ProductController is the entry point for all product operations
 * triggered from the UI layer (ProductUI).
 *
 * It does NOT contain business logic — it simply delegates every call
 * to the ProductService layer. This follows the MVC / layered architecture pattern.
 *
 *  UI  →  Controller  →  Service  →  Repository  →  CSV Data
 */
public class ProductController {

    /*
     * TODO: Declare a private final field:
     *   private final ProductService productService;
     *
     * This field holds the reference to the service layer.
     * It is injected via the constructor (Constructor Injection).
     */


    /*
     * TODO: Implement the constructor that accepts a ProductService parameter.
     *  - Assign it to the productService field.
     *
     *  Constructor signature:
     *    public ProductController(ProductService productService) throws IOException { ... }
     */


    // =========================
    // CRUD OPERATIONS
    // =========================

    /*
     * TODO: Implement save(Product product)
     *  - Delegate to: return productService.save(product);
     */

    /*
     * TODO: Implement getById(int id)
     *  - Delegate to: return productService.getById(id);
     */

    /*
     * TODO: Implement getAll()
     *  - Delegate to: return productService.getAll();
     */

    /*
     * TODO: Implement update(int id, Product product)
     *  - Delegate to: return productService.update(id, product);
     */

    /*
     * TODO: Implement delete(int id)
     *  - Delegate to: productService.delete(id);
     */



    // =========================
    // FILTER OPERATIONS
    // =========================

    /*
     * TODO: Implement the required filter methods.
     *       Each method simply delegates to the corresponding productService method.
     */



    // =========================
    // BASIC INFO OPERATIONS
    // =========================

    /*
     * TODO: Implement the required basic info methods.
     *       Each method simply delegates to the corresponding productService method.
     */



    // =========================
    // SORTING & TOP N
    // =========================

    /*
     * TODO: Implement the required sorting methods.
     *       Each method simply delegates to the corresponding productService method.
     */



    // =========================
    // AGGREGATION OPERATIONS
    // =========================

    /*
     * TODO: Implement the required aggregation methods.
     *       Each method simply delegates to the corresponding productService method.
     */




    // =========================
    // GROUPING & PARTITIONING
    // =========================

    /*
     * TODO: Implement the required grouping methods.
     *       Each method simply delegates to the corresponding productService method.
     */



    // =========================
    // MIN / MAX
    // =========================

    /*
     * TODO: Implement the required min/max methods.
     *       Each method simply delegates to the corresponding productService method.
     */



    // =========================
    // MAP OPERATIONS
    // =========================

    /*
     * TODO: Implement the required map methods.
     *       Each method simply delegates to the corresponding productService method.
     */

}
