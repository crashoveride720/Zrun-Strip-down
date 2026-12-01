package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceContacts {
    private int index;
    private String name;
    private String phoneNum;
    private int total;

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }

    public int getTotal() {
        return this.total;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPhoneNum(String str) {
        this.phoneNum = str;
    }

    public void setTotal(int i10) {
        this.total = i10;
    }

    public String toString() {
        return "DeviceContacts{total=" + this.total + ", index=" + this.index + ", name=" + this.name + ", phoneNum=" + this.phoneNum + '}';
    }
}
