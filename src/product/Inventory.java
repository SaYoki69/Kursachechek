/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package product;

/**
 *
 * @author б
 */
import java.util.ArrayList;
import java.util.List;

public class Inventory {
private List<Product> products = new ArrayList<>();


    // Добавить технику
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Добавлена техника: " + product.getproductId());
    }


    // Удалить по инвентарному номеру
    public boolean removeProduct(String productId) {
        return products.removeIf(c -> c.getproductId().equals(productId));
    }


    // Найти по инвентарному номеру
    public Product findProduct(String productId) {
        for (Product c : products) {
            if (c.getproductId().equals(productId)) {
                return c;
            }
        }
        return null;
    }


    // Вывести весь список
    public void printAll() {
        if (products.isEmpty()) {
            System.out.println("Склад пуст.");
            return;
        }
        System.out.println("=== Учет компьютерной техники ===");
        for (Product c : products) {
            System.out.println(c);
        }
    }
}

