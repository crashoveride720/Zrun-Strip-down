package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class SedentaryReturn {
    private boolean enable;
    private int endHour;
    private int endMinute;
    private int repeat;
    private int startHour;
    private int startMinute;
    private int time;

    public int getEndHour() {
        return this.endHour;
    }

    public int getEndMinute() {
        return this.endMinute;
    }

    public int getRepeat() {
        return this.repeat;
    }

    public int getStartHour() {
        return this.startHour;
    }

    public int getStartMinute() {
        return this.startMinute;
    }

    public int getTime() {
        return this.time;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setEndHour(int i10) {
        this.endHour = i10;
    }

    public void setEndMinute(int i10) {
        this.endMinute = i10;
    }

    public void setRepeat(int i10) {
        this.repeat = i10;
    }

    public void setStartHour(int i10) {
        this.startHour = i10;
    }

    public void setStartMinute(int i10) {
        this.startMinute = i10;
    }

    public void setTime(int i10) {
        this.time = i10;
    }

    public String toString() {
        return "SedentaryReturn{enable=" + this.enable + ", startHour=" + this.startHour + ", startMinute=" + this.startMinute + ", endHour=" + this.endHour + ", endMinute=" + this.endMinute + ", repeat=" + this.repeat + ", time=" + this.time + '}';
    }
}
