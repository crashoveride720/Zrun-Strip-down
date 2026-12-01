package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class pu5 implements ps5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qu5 f54659a;

    public /* synthetic */ pu5(qu5 qu5Var, byte[] bArr) {
        Objects.requireNonNull(qu5Var);
        this.f54659a = qu5Var;
    }

    @Override // com.google.android.gms.internal.ads.ps5
    /* JADX INFO: renamed from: a */
    public final void mo54378a(Exception exc) {
        t82.m56038f("MediaCodecAudioRenderer", "Audio sink error", exc);
        this.f54659a.m54852H1().m50881k(exc);
    }
}
