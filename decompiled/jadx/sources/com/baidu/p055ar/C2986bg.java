package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.bg */
/* JADX INFO: loaded from: classes.dex */
public class C2986bg {

    /* JADX INFO: renamed from: ka */
    private int f14293ka;

    /* JADX INFO: renamed from: kb */
    private int f14294kb = 0;

    /* JADX INFO: renamed from: kc */
    private long f14295kc = 0;

    public C2986bg(int i10) {
        this.f14293ka = 33;
        if (i10 > 0) {
            this.f14293ka = 1000 / i10;
        }
    }

    /* JADX INFO: renamed from: bH */
    public boolean m13157bH() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f14295kc == 0) {
            this.f14295kc = jCurrentTimeMillis;
        }
        long j10 = jCurrentTimeMillis % 1000;
        if (jCurrentTimeMillis / 1000 != this.f14295kc / 1000) {
            this.f14295kc = jCurrentTimeMillis;
            this.f14294kb = 0;
        }
        int i10 = this.f14294kb;
        if (this.f14293ka * i10 >= j10) {
            return false;
        }
        this.f14294kb = i10 + 1;
        return true;
    }
}
