package com.jieli.jl_audio_decode.opus.model;

/* JADX INFO: loaded from: classes4.dex */
public class OpusOption {
    private boolean hasHead;
    private int channel = 1;
    private int sampleRate = 16000;
    private int packetSize = 40;

    public int getChannel() {
        return this.channel;
    }

    public int getPacketSize() {
        return this.packetSize;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public boolean isHasHead() {
        return this.hasHead;
    }

    public OpusOption setChannel(int i10) {
        if (i10 != 1 && i10 != 2) {
            return this;
        }
        this.channel = i10;
        return this;
    }

    public OpusOption setHasHead(boolean z10) {
        this.hasHead = z10;
        return this;
    }

    public OpusOption setPacketSize(int i10) {
        if (i10 >= 0) {
            this.packetSize = i10;
        }
        return this;
    }

    public OpusOption setSampleRate(int i10) {
        if (i10 != 8000 && i10 != 12000 && i10 != 16000 && i10 != 24000 && i10 != 48000) {
            return this;
        }
        this.sampleRate = i10;
        return this;
    }

    public String toString() {
        return "OpusOption{hasHead=" + this.hasHead + ", channel=" + this.channel + ", sampleRate=" + this.sampleRate + ", packetSize=" + this.packetSize + '}';
    }
}
