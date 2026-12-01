package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jt */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9128jt implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50977a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9203lt f50978b;

    public RunnableC9128jt(C9203lt c9203lt, int i10, boolean z10) {
        this.f50977a = i10;
        Objects.requireNonNull(c9203lt);
        this.f50978b = c9203lt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9572vp c9572vpM47819a;
        int i10 = this.f50977a;
        C9203lt c9203lt = this.f50978b;
        if (i10 > 0) {
            try {
                Thread.sleep(i10 * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            Context context = c9203lt.f52176a;
            c9572vpM47819a = ck3.m47819a(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused2) {
            c9572vpM47819a = null;
        }
        C9203lt c9203lt2 = this.f50978b;
        c9203lt2.m52460s(c9572vpM47819a);
        int i11 = this.f50977a;
        if (i11 < 4) {
            if (c9572vpM47819a != null && c9572vpM47819a.m57099g1() && !c9572vpM47819a.m57101h1().equals("0000000000000000000000000000000000000000000000000000000000000000") && c9572vpM47819a.m57109l1() && c9572vpM47819a.m57111m1().m53590f0() && c9572vpM47819a.m57111m1().m53591g0() != -2) {
                return;
            }
            c9203lt2.m52457p(i11 + 1, true);
        }
    }
}
