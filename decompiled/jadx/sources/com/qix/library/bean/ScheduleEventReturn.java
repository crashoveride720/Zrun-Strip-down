package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class ScheduleEventReturn {
    public int action;
    public int type;

    public ScheduleEventReturn(int i10, int i11) {
        this.type = i10;
        this.action = i11;
    }

    public int getAction() {
        return this.action;
    }

    public int getType() {
        return this.type;
    }

    public void setAction(int i10) {
        this.action = i10;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public String toString() {
        return "ScheduleEventReturn [type=" + this.type + ", action=" + this.action + "]";
    }
}
