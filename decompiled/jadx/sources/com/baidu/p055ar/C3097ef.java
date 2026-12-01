package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.ef */
/* JADX INFO: loaded from: classes.dex */
public class C3097ef {
    private int mState = 0;

    /* JADX INFO: renamed from: rf */
    private a f14776rf;

    /* JADX INFO: renamed from: com.baidu.ar.ef$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.baidu.ar.ef$b */
    public static class b {

        /* JADX INFO: renamed from: rg */
        public static C3097ef f14777rg = new C3097ef();
    }

    /* JADX INFO: renamed from: dA */
    public static C3097ef m13635dA() {
        return b.f14777rg;
    }

    public void release() {
        this.f14776rf = null;
        C3095ed.shutdown();
    }
}
