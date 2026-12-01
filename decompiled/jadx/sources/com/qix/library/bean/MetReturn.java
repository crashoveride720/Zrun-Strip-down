package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class MetReturn {
    private int day;
    private ArrayList<Met> metArrayList;
    private int month;
    private int year;

    public class Met {
        private int timestamp;
        private int value;

        public Met() {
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
            return "Met{timestamp=" + this.timestamp + ", value=" + this.value + '}';
        }
    }

    public int getDay() {
        return this.day;
    }

    public ArrayList<Met> getMetArrayList() {
        return this.metArrayList;
    }

    public int getMonth() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    public void setDay(int i10) {
        this.day = i10;
    }

    public void setMetArrayList(ArrayList<Met> arrayList) {
        this.metArrayList = arrayList;
    }

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "MetReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", metArrayList=" + this.metArrayList + '}';
    }
}
