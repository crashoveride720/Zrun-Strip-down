package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.mb */
/* JADX INFO: loaded from: classes.dex */
public class C3320mb {

    /* JADX INFO: renamed from: Fk */
    private C3516y f15706Fk;
    private long mTimestamp;

    /* JADX INFO: renamed from: vW */
    private boolean f15707vW;

    public C3320mb(long j10) {
        this.mTimestamp = j10;
    }

    /* JADX INFO: renamed from: D */
    public void m14683D(boolean z10) {
        this.f15707vW = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m14684a(C3516y c3516y) {
        this.f15706Fk = c3516y;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    /* JADX INFO: renamed from: ii */
    public C3516y m14685ii() {
        return this.f15706Fk;
    }

    public boolean isTracked() {
        return this.f15707vW;
    }
}
