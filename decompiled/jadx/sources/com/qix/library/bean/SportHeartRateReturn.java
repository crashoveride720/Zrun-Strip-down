package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class SportHeartRateReturn {
    private long startTimestamp;
    private int timestamp;
    private int value;

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getTimestamp() {
        return this.timestamp;
    }

    public int getValue() {
        return this.value;
    }

    public void setStartTimestamp(long j10) {
        this.startTimestamp = j10;
    }

    public void setTimestamp(int i10) {
        this.timestamp = i10;
    }

    public void setValue(int i10) {
        this.value = i10;
    }

    public String toString() {
        return "SportHeartRateReturn{startTimestamp=" + this.startTimestamp + ", timestamp=" + this.timestamp + ", value=" + this.value + '}';
    }
}
