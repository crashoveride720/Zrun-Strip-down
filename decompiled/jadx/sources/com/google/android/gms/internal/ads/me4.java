package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class me4 extends ke4 {
    public /* synthetic */ me4(byte[] bArr) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.ke4
    /* JADX INFO: renamed from: a */
    public final void mo51788a(ne4 ne4Var, Set set, Set set2) {
        synchronized (ne4Var) {
            try {
                if (ne4Var.f53292h == null) {
                    ne4Var.f53292h = set2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ke4
    /* JADX INFO: renamed from: b */
    public final int mo51789b(ne4 ne4Var) {
        int i10;
        synchronized (ne4Var) {
            i10 = ne4Var.f53293i - 1;
            ne4Var.f53293i = i10;
        }
        return i10;
    }
}
