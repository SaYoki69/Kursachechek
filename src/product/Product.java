/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package product;

import java.util.ArrayList;
import java.util.List;
        
public class Product {
 private String productId;         // Личный номер товара
    private String productName;       // Название товара
    private String productStore;      // нахождение товара на складе
    private String productType;       // Тип товара
    private String productConformity; // соответствие/несоответствие товара
    private String productReturn;     // Возврат товара 

    // Конструктор
    public Product (String productId, String productName,
                         String productStore, String productType,
                         String productConformity, String productReturn) {
        this.productId = productId;
        this.productName = productName;
        this.productStore = productStore;
        this.productType = productType;
        this.productConformity = productConformity;
        this.productReturn = productReturn;
    }

    // Геттеры
    public String getproductId() { return productId; }
    public String getproductName() { return productName; }
    public String getproductStore() { return productStore; }
    public String getproductType() { return productType; }
    public String getproductConformity() { return productConformity; }
    public String getproductReturn() { return productReturn; }

    // Сеттеры
    public void setDeliveryStatus(String deliveryStatus) {
        this.productConformity = productConformity;
    }

    public void setResultStatus(String resultStatus) {
        this.productReturn = productReturn;
    }

    // toString под твой формат
    @Override
    public String toString() {
        return "Личный номер товара: " + productId +
               ", Название товара: " + productName +
               ", НАхождение товара на складе: " + productStore +
               ", Тип товара: " + productType +
               ", Соответствие/несоответствие товара: " + productConformity +
               ", Подлежит/не подлежит возврату: " + productReturn;
    }
}
