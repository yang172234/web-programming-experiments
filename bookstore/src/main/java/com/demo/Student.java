package com.demo;

public class Student {
    private String sno;   // 学号
    private String name;  // 姓名

    public Student() {
        super();
    }

    public Student(String sno, String name) {
        this.sno = sno;
        this.name = name;
    }

    public String getSno() {
        return sno;
    }

    public void setSno(String sno) {
        this.sno = sno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}