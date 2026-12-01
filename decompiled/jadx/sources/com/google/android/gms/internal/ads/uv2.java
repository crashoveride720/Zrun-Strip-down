package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class uv2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f58131a;

    public uv2(String str) {
        this.f58131a = str;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        ((Bundle) obj).putString("request_id", this.f58131a);
    }
}
