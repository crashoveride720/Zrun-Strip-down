package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import p306ef.AbstractC13350i;
import p306ef.C13351j;

/* JADX INFO: loaded from: classes4.dex */
public final class tx3 extends tj3 {

    /* JADX INFO: renamed from: f */
    public final vr3 f57443f;

    public tx3(Context context, Executor executor, vr3 vr3Var) {
        super(context, executor, new C13351j().m71776a(), false);
        this.f57443f = vr3Var;
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC13350i m56348i() {
        C13351j c13351j = new C13351j();
        c13351j.m71778c(Boolean.TRUE);
        return c13351j.m71776a();
    }

    @Override // com.google.android.gms.internal.ads.tj3
    /* JADX INFO: renamed from: b */
    public final AbstractC13350i mo56155b(int i10, long j10) {
        this.f57443f.mo46560c(i10, j10, null, null);
        return m56348i();
    }

    @Override // com.google.android.gms.internal.ads.tj3
    /* JADX INFO: renamed from: c */
    public final AbstractC13350i mo56156c(int i10, long j10, Exception exc) {
        this.f57443f.mo46560c(i10, j10, exc, null);
        return m56348i();
    }

    @Override // com.google.android.gms.internal.ads.tj3
    /* JADX INFO: renamed from: e */
    public final AbstractC13350i mo56158e(int i10, String str) {
        this.f57443f.mo46560c(i10, -1L, null, str);
        return m56348i();
    }
}
