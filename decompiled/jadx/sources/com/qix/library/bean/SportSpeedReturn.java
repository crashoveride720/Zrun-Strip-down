package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class SportSpeedReturn {
    private long startTimestamp;
    private int times;

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getTimes() {
        return this.times;
    }

    public void setStartTimestamp(long j10) {
        this.startTimestamp = j10;
    }

    public void setTimes(int i10) {
        this.times = i10;
    }

    public String toString() {
        return "SportSpeedReturn{startTimestamp=" + this.startTimestamp + ", times=" + this.times + '}';
    }
}
