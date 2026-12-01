package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class u94<K, V> extends e84<K, V> implements Serializable {

    /* JADX INFO: renamed from: d */
    public final transient p94<K, ? extends h94<V>> f57838d;

    /* JADX INFO: renamed from: e */
    public final transient int f57839e;

    public u94(p94 p94Var, int i10) {
        this.f57838d = p94Var;
        this.f57839e = i10;
    }

    @Override // com.google.android.gms.internal.ads.va4
    @Deprecated
    /* JADX INFO: renamed from: G0 */
    public final void mo46078G0() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.d84, com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: Q0 */
    public final /* bridge */ /* synthetic */ Collection mo48111Q0() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.d84
    /* JADX INFO: renamed from: a */
    public final Set mo48112a() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.android.gms.internal.ads.d84
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Collection mo46079b() {
        return new t94(this);
    }

    @Override // com.google.android.gms.internal.ads.va4
    @Deprecated
    /* JADX INFO: renamed from: c */
    public final boolean mo46080c(Object obj, Object obj2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.d84
    /* JADX INFO: renamed from: e */
    public final Map mo48113e() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.android.gms.internal.ads.d84
    /* JADX INFO: renamed from: f */
    public final boolean mo48114f(Object obj) {
        return obj != null && super.mo48114f(obj);
    }

    @Override // com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: j */
    public final int mo46084j() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.d84, com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: m */
    public /* synthetic */ Map mo48116m() {
        return this.f57838d;
    }
}
