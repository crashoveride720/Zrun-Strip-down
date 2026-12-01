package com.qix.library.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class StepsReturn {
    private int day;
    private int month;
    private ArrayList<Step> stepList;
    private int year;

    public class Step {
        private int cal;
        private int distance;
        private int mode;
        private int step;
        private int time;
        private int timestamp;

        public Step() {
        }

        public int getCal() {
            return this.cal;
        }

        public int getDistance() {
            return this.distance;
        }

        public int getMode() {
            return this.mode;
        }

        public int getStep() {
            return this.step;
        }

        public int getTime() {
            return this.time;
        }

        public int getTimestamp() {
            return this.timestamp;
        }

        public void setCal(int i10) {
            this.cal = i10;
        }

        public void setDistance(int i10) {
            this.distance = i10;
        }

        public void setMode(int i10) {
            this.mode = i10;
        }

        public void setStep(int i10) {
            this.step = i10;
        }

        public void setTime(int i10) {
            this.time = i10;
        }

        public void setTimestamp(int i10) {
            this.timestamp = i10;
        }

        public String toString() {
            return "Step{timestamp=" + this.timestamp + ", mode=" + this.mode + ", time=" + this.time + ", step=" + this.step + ", distance=" + this.distance + ", cal=" + this.cal + '}';
        }
    }

    public int getDay() {
        return this.day;
    }

    public int getMonth() {
        return this.month;
    }

    public ArrayList<Step> getStepList() {
        return this.stepList;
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

    public void setStepList(ArrayList<Step> arrayList) {
        this.stepList = arrayList;
    }

    public void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        return "StepsReturn{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", stepList=" + this.stepList.size() + '}';
    }
}
