package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class ResponseState {
    private boolean state;
    private byte type;

    public ResponseState(byte b10, boolean z10) {
        this.type = b10;
        this.state = z10;
    }

    public byte getType() {
        return this.type;
    }

    public boolean isState() {
        return this.state;
    }

    public String toString() {
        return "ResponseState{type=" + ((int) this.type) + ", state=" + this.state + '}';
    }
}
