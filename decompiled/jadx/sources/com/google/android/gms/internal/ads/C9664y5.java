package com.google.android.gms.internal.ads;

import java.io.IOException;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.y5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9664y5 implements InterfaceC9293o7 {

    /* JADX INFO: renamed from: a */
    public final byte[] f60096a = new byte[4096];

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: b */
    public final void mo47478b(lv5 lv5Var) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: e */
    public final void mo47479e(long j10, int i10, int i11, int i12, C9218m7 c9218m7) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: f */
    public final void mo47480f(rq2 rq2Var, int i10, int i11) {
        rq2Var.m55241J(i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: g */
    public final int mo47481g(ti5 ti5Var, int i10, boolean z10, int i11) throws IOException {
        int iMo46821U0 = ti5Var.mo46821U0(this.f60096a, 0, Math.min(4096, i10));
        if (iMo46821U0 != -1) {
            return iMo46821U0;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }
}
