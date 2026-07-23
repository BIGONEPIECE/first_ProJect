package com.bigdata;

import com.pojo.LinkMan;

import java.util.ArrayList;
import java.util.Collections;

/**
 * @基本功能:
 * @program:LinkedMan2
 * @author: 闫哥
 * @create:2024-01-10 12:10:34
 **/
public class TestRemove {


    public static void main(String[] args) {
        ArrayList<LinkMan> list = new ArrayList<>();
        list.add(new LinkMan("zhangsan",20,"男","18638147931"));
        list.add(new LinkMan("zhangsan",21,"男","18638147931"));
        list.add(new LinkMan("zhangsan3",22,"男","18638147931"));
        list.add(new LinkMan("zhangsan4",24,"男","18638147931"));
        list.add(new LinkMan("zhangsan5",25,"男","18638147931"));

        // 一个集合不能边删除编循环： 一个集合在循环的时候，数据的量不能变，变了就报错！
        // 以下是错误演示，请谨记
        for (LinkMan linkMan : list) {
            if(linkMan.getName().equals("zhangsan")){
                list.remove(linkMan);
            }
        }

        System.out.println(list);

    }
}