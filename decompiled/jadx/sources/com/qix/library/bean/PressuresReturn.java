package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class PressuresReturn {
    private String dataStr = "";
    private int day;
    private int month;
    private ArrayList<Pressure> pressureList;
    private int year;

    public class Pressure {
        private int highValue;
        private int lowValue;
        private int timestamp;

        public Pressure() {
        }

        public int getHighValue() {
            return this.highValue;
        }

        public int getLowValue() {
            return this.lowValue;
        }

        public int getTimestamp() {
            return this.timestamp;
        }

        public void setHighValue(int i10) {
            this.highValue = i10;
        }

        public void setLowValue(int i10) {
            this.lowValue = i10;
        }

        public void setTimestamp(int i10) {
            this.timestamp = i10;
        }

        public String toString() {
            return "Pressure{timestamp=" + this.timestamp + ", lowValue=" + this.lowValue + ", highValue=" + this.highValue + '}';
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

    public ArrayList<Pressure> getPressureList() {
        return this.pressureList;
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

    public void setPressureList(ArrayList<Pressure> arrayList) {
        this.pressureList = arrayList;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "PressuresReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", pressureList=" + this.pressureList.size() + ", dataStr=" + this.dataStr + '}';
    }
}
