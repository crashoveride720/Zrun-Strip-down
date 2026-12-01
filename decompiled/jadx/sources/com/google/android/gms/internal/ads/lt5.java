package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class lt5 extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ nt5 f52206a;

    public lt5(nt5 nt5Var) {
        Objects.requireNonNull(nt5Var);
        this.f52206a = nt5Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i10) {
        s72 s72VarM54015h = this.f52206a.f53520c.m54015h();
        s72VarM54015h.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.kt5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((gr5) obj).mo46587p();
            }
        });
        s72VarM54015h.m55559f();
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        s72 s72VarM54015h = this.f52206a.f53520c.m54015h();
        s72VarM54015h.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.it5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((gr5) obj).zzc();
            }
        });
        s72VarM54015h.m55559f();
    }

    public final void onTearDown(AudioTrack audioTrack) {
        s72 s72VarM54015h = this.f52206a.f53520c.m54015h();
        s72VarM54015h.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.jt5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((gr5) obj).mo46587p();
            }
        });
        s72VarM54015h.m55559f();
    }
}
