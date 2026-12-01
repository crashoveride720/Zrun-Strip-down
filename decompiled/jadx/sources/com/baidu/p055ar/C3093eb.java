package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.eb */
/* JADX INFO: loaded from: classes.dex */
public class C3093eb {
    public int mSampleRate;

    /* JADX INFO: renamed from: qi */
    public String f14749qi;

    /* JADX INFO: renamed from: qj */
    public int f14750qj;

    /* JADX INFO: renamed from: qk */
    public String f14751qk;

    /* JADX INFO: renamed from: ql */
    public String f14752ql;

    /* JADX INFO: renamed from: qm */
    public int f14753qm;

    /* JADX INFO: renamed from: qn */
    public short f14754qn;

    /* JADX INFO: renamed from: qo */
    public short f14755qo;

    /* JADX INFO: renamed from: qp */
    public int f14756qp;

    /* JADX INFO: renamed from: qq */
    public short f14757qq;

    /* JADX INFO: renamed from: qr */
    public short f14758qr;

    /* JADX INFO: renamed from: qs */
    public String f14759qs;

    /* JADX INFO: renamed from: qt */
    public int f14760qt;

    public String toString() {
        return "WavFileHeader{mChunkID='" + this.f14749qi + "', mChunkSize=" + this.f14750qj + ", mFormat='" + this.f14751qk + "', mSubChunk1ID='" + this.f14752ql + "', mSubChunk1Size=" + this.f14753qm + ", mAudioFormat=" + ((int) this.f14754qn) + ", mNumChannel=" + ((int) this.f14755qo) + ", mSampleRate=" + this.mSampleRate + ", mByteRate=" + this.f14756qp + ", mBlockAlign=" + ((int) this.f14757qq) + ", mBitsPerSample=" + ((int) this.f14758qr) + ", mSubChunk2ID='" + this.f14759qs + "', mSubChunk2Size=" + this.f14760qt + '}';
    }

    /* JADX INFO: renamed from: u */
    public int m13621u(int i10) {
        return (i10 * 1000) / this.f14756qp;
    }
}
