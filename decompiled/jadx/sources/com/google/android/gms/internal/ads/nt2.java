package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class nt2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f53515a;

    /* JADX INFO: renamed from: b */
    public final boolean f53516b;

    public nt2(String str, boolean z10) {
        this.f53515a = str;
        this.f53516b = z10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("gct", this.f53515a);
        if (this.f53516b) {
            bundle.putString("de", "1");
        }
    }
}
