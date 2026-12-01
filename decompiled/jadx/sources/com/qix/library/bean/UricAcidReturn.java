package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class UricAcidReturn {
    private String dataStr = "";
    private int day;
    private int month;
    private ArrayList<UricAcid> uricAcidList;
    private int year;

    public class UricAcid {
        private int timestamp;
        private int value;

        public UricAcid() {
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
            return "UricAcid{timestamp=" + this.timestamp + ", value=" + this.value + '}';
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

    public ArrayList<UricAcid> getUricAcidList() {
        return this.uricAcidList;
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

    public void setUricAcidList(ArrayList<UricAcid> arrayList) {
        this.uricAcidList = arrayList;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "UricAcidsReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", UricAcidList=" + this.uricAcidList.size() + ", dataStr=" + this.dataStr + '}';
    }
}
