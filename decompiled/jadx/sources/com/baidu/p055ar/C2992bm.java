package com.baidu.p055ar;

import android.view.Surface;

/* JADX INFO: renamed from: com.baidu.ar.bm */
/* JADX INFO: loaded from: classes.dex */
class C2992bm {

    /* JADX INFO: renamed from: ay */
    private DuMixOutput f14318ay;

    /* JADX INFO: renamed from: iJ */
    private Surface f14319iJ;

    /* JADX INFO: renamed from: kw */
    private String f14320kw;

    public C2992bm(DuMixOutput duMixOutput) {
        this.f14318ay = duMixOutput;
    }

    /* JADX INFO: renamed from: M */
    public void m13177M(String str) {
        this.f14320kw = str;
    }

    /* JADX INFO: renamed from: bQ */
    public String m13178bQ() {
        return this.f14320kw;
    }

    public Surface getSurface() {
        return this.f14319iJ;
    }

    public void setSurface(Surface surface) {
        this.f14319iJ = surface;
    }
}
