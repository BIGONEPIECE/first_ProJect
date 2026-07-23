package com.pojo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Employee {
    private String name;
    private String department;

    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getDepartment() { return department; }

    @Override
    public String toString() { return name + "(" + department + ")"; }
}

public class NullSafeCompare {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee("张三", "研发"),
                new Employee("李四", null),
                new Employee("王五", "销售"),
                new Employee("赵六", null)
        );

        // null 排在最前，非 null 按部门升序
        list.sort(Comparator.comparing(
                Employee::getDepartment,
                Comparator.nullsFirst(String::compareTo)
        ));

        System.out.println(list);
    }
}
