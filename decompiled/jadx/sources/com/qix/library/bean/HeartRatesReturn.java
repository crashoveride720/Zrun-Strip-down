package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class HeartRatesReturn {
    private String dataStr = "";
    private int day;
    private ArrayList<HeartRate> hrList;
    private int month;
    private int year;

    public class HeartRate {
        private int timestamp;
        private int value;

        public HeartRate() {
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
            return "HeartRate{timestamp=" + this.timestamp + ", value=" + this.value + '}';
        }
    }

    public String getDataStr() {
        return this.dataStr;
    }

    public int getDay() {
        return this.day;
    }

    public ArrayList<HeartRate> getHrList() {
        return this.hrList;
    }

    public int getMonth() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    public void setDataStr(String str) {
        this.dataStr = str;
    }

    public void setDay(int i10) {
        this.day = i10;
    }

    public void setHrList(ArrayList<HeartRate> arrayList) {
        this.hrList = arrayList;
    }

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "HeartRatesReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", hrList=" + this.hrList.size() + '}';
    }
}
