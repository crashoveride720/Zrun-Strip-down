package com.jieli.jl_rcsp.model.device;

/* JADX INFO: loaded from: classes4.dex */
public class ChannelInfo {
    private float freq;
    private int index;

    public ChannelInfo(int i10, float f10) {
        setIndex(i10);
        setFreq(f10);
    }

    public float getFreq() {
        return this.freq;
    }

    public int getIndex() {
        return this.index;
    }

    public void setFreq(float f10) {
        this.freq = f10;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public String toString() {
        return "ChannelInfo{index=" + this.index + ", freq=" + this.freq + '}';
    }

    public ChannelInfo() {
    }
}
