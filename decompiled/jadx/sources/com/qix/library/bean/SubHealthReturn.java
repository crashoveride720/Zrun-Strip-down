package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class SubHealthReturn {
    private int dataType;
    private int dataValue;

    public SubHealthReturn(int i10, int i11) {
        this.dataType = i10;
        this.dataValue = i11;
    }

    public int getDataType() {
        return this.dataType;
    }

    public int getDataValue() {
        return this.dataValue;
    }

    public void setDataType(int i10) {
        this.dataType = i10;
    }

    public void setDataValue(int i10) {
        this.dataValue = i10;
    }

    public String toString() {
        return "SubHealthBean{dataType=" + this.dataType + ", dataValue=" + this.dataValue + '}';
    }
}
