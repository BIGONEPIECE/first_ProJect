package com.pojo;

import lombok.Data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Data
public class Student implements Comparable<Student> {
    private int id;
    private String name;
    private int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // 核心：实现 compareTo 方法
    @Override
    public int compareTo(Student other) {
        // 1. 先按年龄比较
        int ageCompare = Integer.compare(this.age, other.age);
        if (ageCompare != 0) {
            return ageCompare; // 年龄不同，直接返回结果
        }
        // 2. 年龄相同，再按学号比较
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', age=" + age + "}";
    }

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(3, "Alice", 20));
        list.add(new Student(1, "Bob", 18));
        list.add(new Student(2, "Charlie", 18));
        list.add(new Student(4, "David", 20));

        Collections.sort(list); // 触发 compareTo
        System.out.println(list);
    }
}
