package com.pojo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {
    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
                new Student(1, "Bob", 18),
                new Student(2, "Alice", 18),
                new Student(3, "Bob", 20)
        );

        // 1. 按姓名降序（不区分大小写）
        list.sort(Comparator.comparing(Student::getName,
                String.CASE_INSENSITIVE_ORDER).reversed());
        System.out.println("姓名降序: " + list);

        // 2. 年龄升序，年龄相同时姓名降序
        Comparator<Student> multiComparator = Comparator
                .comparingInt(Student::getAge)          // 年龄升序
                .thenComparing(Student::getName,
                        Comparator.reverseOrder());     // 姓名降序
        list.sort(multiComparator);
        System.out.println("年龄升序+姓名降序: " + list);
    }
}