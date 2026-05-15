package com.trainingmug.ecommerce.ui;

import com.trainingmug.ecommerce.controller.ProductController;
import com.trainingmug.ecommerce.factory.AppFactory;
import com.trainingmug.ecommerce.model.Product;

import java.util.List;

/*
 * ProductUI is the console-based user interface layer.
 * It reads user input and delegates all operations to ProductController.
 *
 * Flow:
 *   User types input  →  ProductUI reads it  →  ProductController handles it
 *
 * This class is partially implemented for you.
 * Complete the TODO sections below.
 */
public class ProductUI {

    /*
     * TODO: Declare a private field:
     *   private ProductController productController;
     *
     * This will hold the controller instance obtained from AppFactory.
     */


    /*
     * TODO: Implement the constructor (no parameters).
     *
     *  - Inside a try/catch block, call:
     *      productController = AppFactory.getProductController();
     *  - In the catch block, call e.printStackTrace()
     *
     *  Constructor signature:
     *    public ProductUI() { ... }
     */


    /*
     * TODO: Implement the menu() method.
     *
     *  - Print the following menu options:
     *      1. Add New Product
     *      2. Get Product Details
     *      3. Get All Products
     *      4. Update Product
     *      5. Delete Product
     *
     *  - Read the user's choice using: InputUtil.getInt("Enter choice: ")
     *
     *  - Use a switch expression to call the correct private method:
     *      case 1 -> addProduct();
     *      case 2 -> getProduct();
     *      case 3 -> getAllProducts();
     *      case 4 -> updateProduct();
     *      case 5 -> deleteProduct();
     *
     *  Method signature:
     *    public void menu() { ... }
     */


    /*
     * TODO: Implement the private addProduct() method.
     *
     *  Inside a try/catch block:
     *   1. Create a new Product using builder: Product.builder().build()
     *   2. Set name:              product.setName(InputUtil.getString("Name: "))
     *   3. Set maxRetailPrice:    product.setMaxRetailPrice(InputUtil.getInt("MRP: "))
     *   4. Set discountPercentage: product.setDiscountPercentage(InputUtil.getFloat("Discount: "))
     *   5. Set company:           product.setCompany(InputUtil.getString("Company: "))
     *   6. Call:                  productController.save(product)
     *   7. Print:                 "Product added!"
     *  In catch: print e.getMessage()
     */


    /*
     * TODO: Implement the private getProduct() method.
     *
     *  Inside a try/catch block:
     *   1. Read an integer id: int id = InputUtil.getInt("Enter Product ID: ")
     *   2. Call: printProduct(productController.getById(id))
     *  In catch: print e.getMessage()
     */


    /*
     * TODO: Implement the private getAllProducts() method.
     *
     *  - Call: productController.getAll() to get List<Product>
     *  - Pass the list to: printProductList(list)
     */


    /*
     * TODO: Implement the private updateProduct() method.
     *
     *  Inside a try/catch block:
     *   1. Read id: InputUtil.getInt("Enter Product ID: ")
     *   2. Get the product: productController.getById(id)
     *   3. Set new name: product.setName(InputUtil.getString("New Name: "))
     *   4. Call: productController.update(id, product)
     *   5. Print: "Updated!"
     *  In catch: print e.getMessage()
     */


    /*
     * TODO: Implement the private deleteProduct() method.
     *
     *  Inside a try/catch block:
     *   1. Read id: InputUtil.getInt("Enter Product ID: ")
     *   2. Call: productController.delete(id)
     *   3. Print: "Deleted!"
     *  In catch: print e.getMessage()
     */


    // =========================
    // DISPLAY HELPERS — PROVIDED
    // These are given to you. Do not modify.
    // =========================

    public static void printProductHeader() {
        System.out.printf(
                "%-5s %-20s %-10s %-10s %-10s %-12s %-15s %-15s %-8s%n",
                "ID", "Name", "MRP", "Discount%", "FinalPrice",
                "Available", "Company", "Category", "Year"
        );
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    private static String trim(String value, int max) {
        if (value == null) return "";
        return value.length() > max ? value.substring(0, max - 3) + "..." : value;
    }

    public void printProductList(List<Product> products) {
        printProductHeader();
        for (Product p : products) {
            printProduct(p);
        }
        System.out.println("-----------------------------------------------------------------------------------------------\n");
    }

    public void printProduct(Product p) {
        printProductHeader();
        int finalPrice = (int) (p.getMaxRetailPrice() -
                (p.getMaxRetailPrice() * p.getDiscountPercentage() / 100));
        System.out.printf(
                "%-5d %-20s %-10d %-10.2f %-10d %-12s %-15s %-15s %-8d%n",
                p.getId(),
                trim(p.getName(), 20),
                p.getMaxRetailPrice(),
                p.getDiscountPercentage(),
                finalPrice,
                p.isAvailable() ? "YES" : "NO",
                trim(p.getCompany(), 15),
                trim(p.getCategory(), 15),
                p.getManufacturedYear()
        );
    }
}