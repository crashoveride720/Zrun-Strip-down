package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.r8 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9406r8 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9293o7 f55392a;

    public AbstractC9406r8(InterfaceC9293o7 interfaceC9293o7) {
        this.f55392a = interfaceC9293o7;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo52159a(rq2 rq2Var) throws C8896dj;

    /* JADX INFO: renamed from: b */
    public abstract boolean mo52160b(rq2 rq2Var, long j10) throws C8896dj;

    /* JADX INFO: renamed from: c */
    public final boolean m55001c(rq2 rq2Var, long j10) throws C8896dj {
        return mo52159a(rq2Var) && mo52160b(rq2Var, j10);
    }
}
