package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class TempDetectReturn {
    private boolean enable;
    private int interval;

    public int getInterval() {
        return this.interval;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setInterval(int i10) {
        this.interval = i10;
    }

    public String toString() {
        return "TempDetectReturn{enable=" + this.enable + ", interval=" + this.interval + '}';
    }
}
