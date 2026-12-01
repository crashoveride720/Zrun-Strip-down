package com.jieli.jl_bt_ota.model;

/* JADX INFO: loaded from: classes4.dex */
public class ReconnectParam {
    private int flag;
    private final String originalAddress;
    private final String reconnectAddress;
    private int state;
    private final int way;

    public ReconnectParam(String str, int i10, String str2) {
        this.originalAddress = str;
        this.way = i10;
        this.reconnectAddress = str2;
    }

    public int getFlag() {
        return this.flag;
    }

    public String getOriginalAddress() {
        return this.originalAddress;
    }

    public String getReconnectAddress() {
        return this.reconnectAddress;
    }

    public int getWay() {
        return this.way;
    }

    public ReconnectParam setFlag(int i10) {
        this.flag = i10;
        return this;
    }

    public String toString() {
        return "ReconnectParam{originalAddress='" + this.originalAddress + "', way=" + this.way + ", reconnectAddress='" + this.reconnectAddress + "', flag=" + this.flag + '}';
    }
}
