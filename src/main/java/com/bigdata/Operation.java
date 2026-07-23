package com.bigdata;

import com.pojo.LinkMan;

import java.util.List;

// 接口就是 规范
// 接口中的方法默认都是 public  abstract 的
public interface Operation {

    //添加联系人
    List<LinkMan> addLinkMan(LinkMan linkMan, List<LinkMan> linkMans);

    //按姓名删除联系人
    List<LinkMan> deleteLinkManByName(String name, List<LinkMan> linkMans);

    //按联系号码删除联系人
    List<LinkMan> deleteLinkManByNumber(String number, List<LinkMan> linkMans);

    //按姓名修改联系人号码
    List<LinkMan> setLinkMan(String name, String number, List<LinkMan> linkMans);

    //按姓名查询联系人
    LinkMan searchLinkMan(String name, List<LinkMan> linkMans);

    //查询所有的联系人
    void searchA1l(List<LinkMan> linkMans);
}