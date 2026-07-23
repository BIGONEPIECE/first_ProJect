package com.pojo;

import lombok.*;

import java.util.Objects;

/**
 * @基本功能:
 * @program:LinkedMan
 * @author: 闫哥
 * @create:2024-01-09 16:52:34
 **/

@AllArgsConstructor // 创建有参数的构造方法
@NoArgsConstructor // 创建无参数的构造法方法
//@Setter // 创建所有属性的set 方法
//@Getter  // 创建所有属性的get 方法
//@ToString // 创建toString 方法
@Data
public class LinkMan {

    private String name;
    private int age;
    private String sex;
    private String phoneNum;


    @Override
    public boolean equals(Object o) {

        LinkMan linkMan = (LinkMan) o;
        return phoneNum.equals(linkMan.getPhoneNum());
    }

    @Override
    public int hashCode() {
        return phoneNum.hashCode();
    }
}