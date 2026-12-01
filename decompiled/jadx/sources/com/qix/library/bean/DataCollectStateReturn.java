package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class DataCollectStateReturn {
    private int dataType;
    private int state;

    public int getDataType() {
        return this.dataType;
    }

    public int getState() {
        return this.state;
    }

    public void setDataType(int i10) {
        this.dataType = i10;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public String toString() {
        return "DataCollectStateReturn{state=" + this.state + ", dataType=" + this.dataType + '}';
    }
}
