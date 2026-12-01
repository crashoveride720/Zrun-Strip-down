package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class SleepsReturn {
    private int day;
    private int month;
    private ArrayList<Sleep> sleepList;
    private int year;

    public class Sleep {
        private String dataStr;
        private int mode;
        private int timestamp;

        public Sleep() {
        }

        public String getDataStr() {
            return this.dataStr;
        }

        public int getMode() {
            return this.mode;
        }

        public int getTimestamp() {
            return this.timestamp;
        }

        public void setDataStr(String str) {
            this.dataStr = str;
        }

        public void setMode(int i10) {
            this.mode = i10;
        }

        public void setTimestamp(int i10) {
            this.timestamp = i10;
        }

        public String toString() {
            return "Sleep{timestamp=" + this.timestamp + ", mode=" + this.mode + '}';
        }
    }

    public int getDay() {
        return this.day;
    }

    public int getMonth() {
        return this.month;
    }

    public ArrayList<Sleep> getSleepList() {
        return this.sleepList;
    }

    public int getYear() {
        return this.year;
    }

    public void setDay(int i10) {
        this.day = i10;
    }

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setSleepList(ArrayList<Sleep> arrayList) {
        this.sleepList = arrayList;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "SleepsReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", sleepList=" + this.sleepList.size() + '}';
    }
}
