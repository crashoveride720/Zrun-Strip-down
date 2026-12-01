package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class HRAlarmReturn {
    private boolean enable;
    private int highValue;
    private int lowValue;

    public int getHighValue() {
        return this.highValue;
    }

    public int getLowValue() {
        return this.lowValue;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setHighValue(int i10) {
        this.highValue = i10;
    }

    public void setLowValue(int i10) {
        this.lowValue = i10;
    }

    public String toString() {
        return "HRAlarmReturn{enable=" + this.enable + ", lowValue=" + this.lowValue + ", highValue=" + this.highValue + '}';
    }
}
