package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.jw */
/* JADX INFO: loaded from: classes.dex */
public class C3254jw {

    /* JADX INFO: renamed from: Bz */
    private int f15441Bz = -1;

    /* JADX INFO: renamed from: BA */
    private int f15440BA = -1;

    /* JADX INFO: renamed from: X */
    public boolean m14342X(boolean z10) {
        int i10 = this.f15440BA;
        if (i10 != -1) {
            this.f15441Bz = i10;
            this.f15440BA = !z10 ? 1 : 0;
        } else if (z10) {
            this.f15441Bz = i10;
            this.f15440BA = 0;
        }
        return this.f15440BA != -1;
    }

    /* JADX INFO: renamed from: gC */
    public boolean m14343gC() {
        int i10 = this.f15441Bz;
        return (i10 == 1 || i10 == -1) && this.f15440BA == 0;
    }

    /* JADX INFO: renamed from: gD */
    public boolean m14344gD() {
        return this.f15441Bz == 0 && this.f15440BA == 1;
    }

    public void reset() {
        this.f15441Bz = -1;
        this.f15440BA = -1;
    }
}
