package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class AlarmClockReturn {
    private boolean enable;
    private int hour;
    private int minute;
    private int repeat;
    private boolean ringEnable;
    private int ringIndex;
    private int type;

    public int getHour() {
        return this.hour;
    }

    public int getMinute() {
        return this.minute;
    }

    public int getRepeat() {
        return this.repeat;
    }

    public boolean getRingEnable() {
        return this.ringEnable;
    }

    public int getRingIndex() {
        return this.ringIndex;
    }

    public int getType() {
        return this.type;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setHour(int i10) {
        this.hour = i10;
    }

    public void setMinute(int i10) {
        this.minute = i10;
    }

    public void setRepeat(int i10) {
        this.repeat = i10;
    }

    public void setRingEnable(boolean z10) {
        this.ringEnable = z10;
    }

    public void setRingIndex(int i10) {
        this.ringIndex = i10;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public String toString() {
        return "AlarmClockReturn{type=" + this.type + ", enable=" + this.enable + ", hour=" + this.hour + ", minute=" + this.minute + ", repeat=" + this.repeat + ", ringEnable=" + this.ringEnable + ", ringNumber=" + this.ringIndex + '}';
    }
}
