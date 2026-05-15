package com.trainingmug.ecommerce.factory;

import com.trainingmug.ecommerce.controller.ProductController;
import com.trainingmug.ecommerce.repository.ProductRepository;
import com.trainingmug.ecommerce.service.ProductService;
import com.trainingmug.ecommerce.service.ProductServiceImpl;
import com.trainingmug.ecommerce.util.CsvParser;

import java.io.IOException;

/*
 * AppFactory is a Factory class that creates and manages all object instances
 * (dependencies) in the application using the Singleton pattern.
 *
 * Instead of using Spring/framework dependency injection, this project manually
 * wires objects together here so you understand how layered architecture works.
 *
 * Creation order:
 *   CsvParser  →  ProductRepository  →  ProductService  →  ProductController
 *
 * Each object is only created ONCE (lazy singleton) — if already created, the
 * existing instance is returned.
 */
public class AppFactory {

    /*
     * TODO: Declare the following private static fields (all start as null):
     *
     *   private static CsvParser csvParser;
     *   private static ProductRepository productRepository;
     *   private static ProductService productService;
     *   private static ProductController productController;
     *
     * These are static so they are shared across all calls (singleton behaviour).
     */


    /*
     * TODO: Implement getCsvParser()
     *
     *  - If csvParser is null, create a new CsvParser() and assign it.
     *  - Return csvParser.
     *  - This is the lazy singleton pattern: create only when first needed.
     *
     *  Method signature:
     *    public static CsvParser getCsvParser() { ... }
     */


    /*
     * TODO: Implement getProductRepository()
     *
     *  - If productRepository is null, create:
     *      new ProductRepository(getCsvParser())
     *  - Return productRepository.
     *
     *  Method signature:
     *    public static ProductRepository getProductRepository() throws IOException { ... }
     */


    /*
     * TODO: Implement getProductService()
     *
     *  - If productService is null, create:
     *      new ProductServiceImpl(getProductRepository())
     *  - Return productService.
     *
     *  Method signature:
     *    public static ProductService getProductService() throws IOException { ... }
     */


    /*
     * TODO: Implement getProductController()
     *
     *  - If productController is null, create:
     *      new ProductController(getProductService())
     *  - Return productController.
     *
     *  Method signature:
     *    public static ProductController getProductController() throws IOException { ... }
     */

}