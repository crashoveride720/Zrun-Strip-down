package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ht5 implements vt5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ot5 f49484a;

    public /* synthetic */ ht5(ot5 ot5Var, byte[] bArr) {
        Objects.requireNonNull(ot5Var);
        this.f49484a = ot5Var;
    }

    @Override // com.google.android.gms.internal.ads.vt5
    /* JADX INFO: renamed from: a */
    public final void mo50438a(long j10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 41);
        sb2.append("Ignoring impossibly large audio latency: ");
        sb2.append(j10);
        t82.m56035c("AudioTrackAudioOutput", sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.vt5
    /* JADX INFO: renamed from: b */
    public final void mo50439b(final long j10) {
        ot5 ot5Var = this.f49484a;
        if (ot5Var.m54015h().m55555b()) {
            s72 s72VarM54015h = ot5Var.m54015h();
            s72VarM54015h.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.ft5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj) {
                    ((gr5) obj).mo46584a(j10);
                }
            });
            s72VarM54015h.m55559f();
        }
    }
}
