package com.google.android.gms.internal.ads;

import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ck1 implements ai1 {

    /* JADX INFO: renamed from: a */
    public int f45387a = ((Integer) C19327a0.m93451c().m58502d(b40.f43795a2)).intValue();

    /* JADX INFO: renamed from: b */
    public int f45388b = ((Integer) C19327a0.m93451c().m58502d(b40.f43739We)).intValue();

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final synchronized void mo46270N(l53 l53Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43813b2)).booleanValue()) {
            try {
                c53 c53Var = l53Var.f51866b.f51171b;
                this.f45387a = c53Var.f45118c;
                this.f45388b = c53Var.f45119d;
            } catch (NullPointerException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m47816a() {
        return this.f45387a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m47817b() {
        return this.f45388b;
    }
}
