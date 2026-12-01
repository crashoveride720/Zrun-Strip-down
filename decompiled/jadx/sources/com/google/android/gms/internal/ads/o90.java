package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class o90 extends t80 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ q90 f53738a;

    public /* synthetic */ o90(q90 q90Var, byte[] bArr) {
        Objects.requireNonNull(q90Var);
        this.f53738a = q90Var;
    }

    @Override // com.google.android.gms.internal.ads.u80
    /* JADX INFO: renamed from: h3 */
    public final void mo53762h3(k80 k80Var, String str) {
        q90 q90Var = this.f53738a;
        if (q90Var.m54635d() == null) {
            return;
        }
        q90Var.m54635d().mo45068g(q90Var.m54636e(k80Var), str);
    }
}
