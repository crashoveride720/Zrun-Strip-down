package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.hd */
/* JADX INFO: loaded from: classes.dex */
public class C3179hd {
    private long mTimestamp;

    /* JADX INFO: renamed from: vU */
    private boolean f15069vU;

    /* JADX INFO: renamed from: vV */
    private String f15070vV;

    /* JADX INFO: renamed from: vW */
    private boolean f15071vW;

    /* JADX INFO: renamed from: vX */
    private long f15072vX;

    public C3179hd(long j10) {
        this.mTimestamp = j10;
    }

    /* JADX INFO: renamed from: C */
    public void m13926C(boolean z10) {
        this.f15069vU = z10;
    }

    /* JADX INFO: renamed from: D */
    public void m13927D(boolean z10) {
        this.f15071vW = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m13928f(long j10) {
        this.f15072vX = j10;
    }

    public String getFileName() {
        return this.f15070vV;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public void setFileName(String str) {
        this.f15070vV = str;
    }

    public void setTimestamp(long j10) {
        this.mTimestamp = j10;
    }
}
