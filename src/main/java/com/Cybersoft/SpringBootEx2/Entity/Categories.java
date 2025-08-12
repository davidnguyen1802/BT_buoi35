package com.Cybersoft.SpringBootEx2.Entity;

import java.util.List;

public class Categories {
    private String name;
    private List<Product> product;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Product> getProduct() {
        return product;
    }

    public void setProduct(List<Product> product) {
        this.product = product;
    }
}
