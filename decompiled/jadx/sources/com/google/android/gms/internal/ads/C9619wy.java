package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wy */
/* JADX INFO: loaded from: classes4.dex */
public final class C9619wy implements InterfaceC9169kx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9730zy f59421a;

    public C9619wy(C9730zy c9730zy) {
        Objects.requireNonNull(c9730zy);
        this.f59421a = c9730zy;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9169kx
    /* JADX INFO: renamed from: X */
    public final void mo46843X(boolean z10) {
        C9730zy c9730zy = this.f59421a;
        if (z10) {
            c9730zy.m58835f();
        } else {
            c9730zy.m58836g();
        }
    }
}
