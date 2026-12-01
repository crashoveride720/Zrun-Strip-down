package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.n2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9251n2 {

    /* JADX INFO: renamed from: a */
    public lv5 f53090a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9288o2 f53091b;

    public /* synthetic */ C9251n2(C9288o2 c9288o2, byte[] bArr) {
        Objects.requireNonNull(c9288o2);
        this.f53091b = c9288o2;
    }

    /* JADX INFO: renamed from: a */
    public final void m53246a(final df0 df0Var) {
        gt5 gt5Var = new gt5();
        gt5Var.m49952B0(df0Var.f45925a);
        gt5Var.m49954C0(df0Var.f45926b);
        gt5Var.m50022u0("video/raw");
        this.f53090a = gt5Var.m50013q();
        this.f53091b.m53708c().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.m2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f52374a.f53091b.m53707b().mo55980a(df0Var);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m53247b(long j10, long j11, boolean z10) {
        if (z10) {
            C9288o2 c9288o2 = this.f53091b;
            if (c9288o2.m53706a() != null) {
                c9288o2.m53708c().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.k2
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f51094a.f53091b.m53707b().mo55982p();
                    }
                });
            }
        }
        lv5 lv5VarM50013q = this.f53090a;
        if (lv5VarM50013q == null) {
            lv5VarM50013q = new gt5().m50013q();
        }
        lv5 lv5Var = lv5VarM50013q;
        C9288o2 c9288o3 = this.f53091b;
        c9288o3.m53709d().mo47119e(j11, j10, lv5Var, null);
        ((InterfaceC9514u4) c9288o3.m53711f().remove()).mo47564a(j10);
    }
}
