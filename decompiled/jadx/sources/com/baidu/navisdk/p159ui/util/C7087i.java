package com.baidu.navisdk.p159ui.util;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7087i {

    /* JADX INFO: renamed from: a */
    private long f34563a = 800;

    /* JADX INFO: renamed from: b */
    private long f34564b;

    /* JADX INFO: renamed from: a */
    public boolean m37841a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = jCurrentTimeMillis - this.f34564b;
        if (0 < j10 && j10 < this.f34563a) {
            return true;
        }
        this.f34564b = jCurrentTimeMillis;
        return false;
    }
}
