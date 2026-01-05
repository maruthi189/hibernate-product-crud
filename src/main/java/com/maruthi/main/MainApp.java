package com.maruthi.main;

import com.maruthi.dao.ProductDAO;
import com.maruthi.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        Product p1 = new Product("Laptop", "Dell i5", 65000, 10);
        Product p2 = new Product("Mouse", "Wireless", 800, 50);

        dao.saveProduct(p1);
        dao.saveProduct(p2);

        // FETCH
        Product p = dao.getProduct(1);
        if (p != null) {
            System.out.println("Fetched: " + p.getName());
        }

        // UPDATE
        p.setPrice(62000);
        dao.updateProduct(p);

        // DELETE
        dao.deleteProduct(2);

        System.out.println("CRUD operations completed");
    }
}
