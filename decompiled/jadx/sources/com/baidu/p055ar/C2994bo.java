package com.baidu.p055ar;

import android.os.Looper;

/* JADX INFO: renamed from: com.baidu.ar.bo */
/* JADX INFO: loaded from: classes.dex */
public class C2994bo {

    /* JADX INFO: renamed from: kB */
    private C3025cd f14324kB;

    /* JADX INFO: renamed from: kC */
    private C2993bn f14325kC;

    /* JADX INFO: renamed from: com.baidu.ar.bo$a */
    public static class a {

        /* JADX INFO: renamed from: kD */
        private static C2994bo f14326kD = new C2994bo();
    }

    private C2994bo() {
        this.f14324kB = new C3025cd();
        this.f14325kC = new C2993bn();
    }

    /* JADX INFO: renamed from: bR */
    public static C2994bo m13179bR() {
        return a.f14326kD;
    }

    /* JADX INFO: renamed from: a */
    public void m13180a(Looper looper) {
        this.f14324kB.m13327b(looper);
    }
}
