package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.cg */
/* JADX INFO: loaded from: classes.dex */
final class C3028cg {

    /* JADX INFO: renamed from: mm */
    private C3027cf f14493mm;

    /* JADX INFO: renamed from: mn */
    private C3027cf f14494mn;

    /* JADX INFO: renamed from: cq */
    public synchronized C3027cf m13329cq() {
        C3027cf c3027cf;
        c3027cf = this.f14493mm;
        if (c3027cf != null) {
            C3027cf c3027cf2 = c3027cf.f14492ml;
            this.f14493mm = c3027cf2;
            if (c3027cf2 == null) {
                this.f14494mn = null;
            }
        }
        return c3027cf;
    }
}
