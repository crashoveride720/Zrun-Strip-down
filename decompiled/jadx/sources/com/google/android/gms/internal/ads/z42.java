package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class z42 implements gm1 {

    /* JADX INFO: renamed from: a */
    public final Bundle f60702a = new Bundle();

    @Override // com.google.android.gms.internal.ads.gm1
    /* JADX INFO: renamed from: G0 */
    public final void mo48768G0() {
    }

    @Override // com.google.android.gms.internal.ads.gm1
    /* JADX INFO: renamed from: S */
    public final void mo48769S(String str) {
    }

    @Override // com.google.android.gms.internal.ads.gm1
    /* JADX INFO: renamed from: a */
    public final synchronized void mo48770a(String str, String str2) {
        this.f60702a.putInt(str, 3);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Bundle m58510b() {
        return new Bundle(this.f60702a);
    }

    @Override // com.google.android.gms.internal.ads.gm1
    /* JADX INFO: renamed from: h */
    public final synchronized void mo48771h(String str) {
        this.f60702a.putInt(str, 1);
    }

    @Override // com.google.android.gms.internal.ads.gm1
    /* JADX INFO: renamed from: i */
    public final void mo48772i() {
    }

    @Override // com.google.android.gms.internal.ads.gm1
    /* JADX INFO: renamed from: o */
    public final synchronized void mo48773o(String str) {
        this.f60702a.putInt(str, 2);
    }
}
