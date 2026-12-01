package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class BatteryReturn {
    private int battery;
    private int statu;

    public int getBattery() {
        return this.battery;
    }

    public int getStatu() {
        return this.statu;
    }

    public void setBattery(int i10) {
        this.battery = i10;
    }

    public void setStatu(int i10) {
        this.statu = i10;
    }

    public String toString() {
        return "BatteryReturn{statu=" + this.statu + ", battery=" + this.battery + '}';
    }
}
