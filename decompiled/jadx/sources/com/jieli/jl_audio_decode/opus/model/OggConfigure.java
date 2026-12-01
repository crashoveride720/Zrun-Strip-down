package com.jieli.jl_audio_decode.opus.model;

/* JADX INFO: loaded from: classes4.dex */
public class OggConfigure {
    private int pageFrameCount = 30;
    private int frameLen = 40;

    public int getFrameLen() {
        return this.frameLen;
    }

    public int getPageFrameCount() {
        return this.pageFrameCount;
    }

    public OggConfigure setFrameLen(int i10) {
        if (i10 > 0) {
            this.frameLen = i10;
        }
        return this;
    }

    public OggConfigure setPageFrameCount(int i10) {
        if (i10 > 0) {
            this.pageFrameCount = i10;
        }
        return this;
    }

    public String toString() {
        return "OggConfigure{pageFrameCount=" + this.pageFrameCount + ", frameLen=" + this.frameLen + '}';
    }
}
