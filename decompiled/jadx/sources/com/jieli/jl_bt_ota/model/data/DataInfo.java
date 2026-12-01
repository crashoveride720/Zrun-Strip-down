package com.jieli.jl_bt_ota.model.data;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DataInfo {
    public static final int DATA_TYPE_RECEIVE = 1;
    public static final int DATA_TYPE_SEND = 0;
    private final int type;

    public DataInfo(int i10) {
        this.type = i10;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        return "DataInfo{type=" + this.type + '}';
    }
}
