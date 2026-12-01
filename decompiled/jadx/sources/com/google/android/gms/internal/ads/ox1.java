package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ox1 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f54102a;

    /* JADX INFO: renamed from: b */
    public final String f54103b;

    /* JADX INFO: renamed from: c */
    public final eb0 f54104c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ px1 f54105d;

    public /* synthetic */ ox1(px1 px1Var, WeakReference weakReference, String str, eb0 eb0Var, byte[] bArr) {
        Objects.requireNonNull(px1Var);
        this.f54105d = px1Var;
        this.f54102a = weakReference;
        this.f54103b = str;
        this.f54104c = eb0Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        Object obj2 = this.f54102a.get();
        if (obj2 == null) {
            this.f54105d.m54463e(this.f54103b, this);
        } else {
            this.f54104c.mo46122a(obj2, map);
        }
    }
}
