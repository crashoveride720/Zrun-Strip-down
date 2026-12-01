package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.hp */
/* JADX INFO: loaded from: classes.dex */
public class C3191hp {

    /* JADX INFO: renamed from: xe */
    private long f15127xe;

    /* JADX INFO: renamed from: xd */
    private int f15126xd = 100;

    /* JADX INFO: renamed from: xf */
    private long f15128xf = 0;

    /* JADX INFO: renamed from: kQ */
    private boolean f15125kQ = false;

    public C3191hp(long j10) {
        this.f15127xe = j10;
    }

    /* JADX INFO: renamed from: fw */
    public boolean m14020fw() {
        return this.f15125kQ;
    }

    /* JADX INFO: renamed from: h */
    public void m14021h(long j10) {
        this.f15128xf = j10;
        this.f15125kQ = true;
    }

    /* JADX INFO: renamed from: i */
    public int m14022i(long j10) {
        long j11 = this.f15127xe;
        if (j11 == 0) {
            return 0;
        }
        long j12 = this.f15128xf;
        if (j12 == 0) {
            return 0;
        }
        return (int) (((j10 - j12) * ((double) this.f15126xd)) / j11);
    }
}
