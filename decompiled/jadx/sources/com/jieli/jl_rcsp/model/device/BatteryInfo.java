package com.jieli.jl_rcsp.model.device;

/* JADX INFO: loaded from: classes4.dex */
public class BatteryInfo {
    private int battery;

    public BatteryInfo(int i10) {
        setBattery(i10);
    }

    public int getBattery() {
        return this.battery;
    }

    public void setBattery(int i10) {
        this.battery = i10;
    }

    public String toString() {
        return "BatteryInfo{battery=" + this.battery + '}';
    }

    public BatteryInfo() {
    }
}
