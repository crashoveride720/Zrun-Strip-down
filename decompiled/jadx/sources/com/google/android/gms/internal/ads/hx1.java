package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class hx1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f49525a = "sendMessageToNativeJs";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f49526b;

    public hx1(px1 px1Var, String str, Map map) {
        this.f49526b = map;
        Objects.requireNonNull(px1Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        ((sv0) obj).mo54430i(this.f49525a, this.f49526b);
    }
}
