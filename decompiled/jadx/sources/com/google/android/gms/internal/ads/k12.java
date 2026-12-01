package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class k12 implements ja3 {

    /* JADX INFO: renamed from: a */
    public final Map f51084a;

    /* JADX INFO: renamed from: b */
    public final C9396qz f51085b;

    public k12(C9396qz c9396qz, Map map) {
        this.f51084a = map;
        this.f51085b = c9396qz;
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: E */
    public final void mo51092E(ca3 ca3Var, String str) {
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: J */
    public final void mo51093J(ca3 ca3Var, String str) {
        Map map = this.f51084a;
        if (map.containsKey(ca3Var)) {
            this.f51085b.m54892c(((j12) map.get(ca3Var)).f50573b);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: K */
    public final void mo51094K(ca3 ca3Var, String str, Throwable th2) {
        Map map = this.f51084a;
        if (map.containsKey(ca3Var)) {
            this.f51085b.m54892c(((j12) map.get(ca3Var)).f50574c);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: n */
    public final void mo51096n(ca3 ca3Var, String str) {
        Map map = this.f51084a;
        if (map.containsKey(ca3Var)) {
            this.f51085b.m54892c(((j12) map.get(ca3Var)).f50572a);
        }
    }
}
