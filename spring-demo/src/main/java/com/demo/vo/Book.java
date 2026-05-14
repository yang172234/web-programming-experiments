package com.demo.vo;

public class Book {
    private int id;
    private String name;
    private double price;

    // 无参构造
    public Book() {}

    // 有参构造
    public Book(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Setter方法（用于Setter注入）
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }

    // Getter方法
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void show() {
        System.out.println("图书信息：ID=" + id + ", 名称=" + name + ", 价格=" + price);
    }
}