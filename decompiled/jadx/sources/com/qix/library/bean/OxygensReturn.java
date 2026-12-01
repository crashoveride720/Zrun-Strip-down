package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class OxygensReturn {
    private String dataStr = "";
    private int day;
    private int month;
    private ArrayList<Oxygen> oxygenList;
    private int year;

    public class Oxygen {
        private int timestamp;
        private int value;

        public Oxygen() {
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
            return "Oxygen{timestamp=" + this.timestamp + ", value=" + this.value + '}';
        }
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

    public ArrayList<Oxygen> getOxygenList() {
        return this.oxygenList;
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

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setOxygenList(ArrayList<Oxygen> arrayList) {
        this.oxygenList = arrayList;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "OxygensReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", oxygenList=" + this.oxygenList.size() + ", dataStr=" + this.dataStr + '}';
    }
}
