package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class BloodSugarReturn {
    private ArrayList<BloodSugar> bloodSugarList;
    private String dataStr = "";
    private int day;
    private int month;
    private int year;

    public class BloodSugar {
        private int timestamp;
        private int value;

        public BloodSugar() {
        }

        public int getTimestamp() {
            return this.timestamp;
        }

        public int getValue() {
            return this.value;
        }

        public void setTimestamp(int i10) {
            this.timestamp = i10;
        }

        public void setValue(int i10) {
            this.value = i10;
        }

        public String toString() {
            return "BloodSugar{timestamp=" + this.timestamp + ", value=" + this.value + '}';
        }
    }

    public ArrayList<BloodSugar> getBloodSugarList() {
        return this.bloodSugarList;
    }

    public String getDataStr() {
        return this.dataStr;
    }

    public int getDay() {
        return this.day;
    }

    public int getMonth() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    public void setBloodSugarList(ArrayList<BloodSugar> arrayList) {
        this.bloodSugarList = arrayList;
    }

    public void setDataStr(String str) {
        this.dataStr = str;
    }

    public void setDay(int i10) {
        this.day = i10;
    }

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "BloodSugarsReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", BloodSugarList=" + this.bloodSugarList.size() + ", dataStr=" + this.dataStr + '}';
    }
}
