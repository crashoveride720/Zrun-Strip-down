package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class StressReturn {
    private int day;
    private int month;
    private ArrayList<Stress> stressArrayList;
    private int year;

    public class Stress {
        private int timestamp;
        private int value;

        public Stress() {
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

    public int getMonth() {
        return this.month;
    }

    public ArrayList<Stress> getStressArrayList() {
        return this.stressArrayList;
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

    public void setStressArrayList(ArrayList<Stress> arrayList) {
        this.stressArrayList = arrayList;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "StressReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", stressArrayList=" + this.stressArrayList + '}';
    }
}
