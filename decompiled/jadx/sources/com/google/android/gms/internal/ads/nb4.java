package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class nb4 extends m94 {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f53243c;

    /* JADX INFO: renamed from: d */
    public final transient int f53244d;

    /* JADX INFO: renamed from: e */
    public final transient int f53245e;

    public nb4(Object[] objArr, int i10, int i11) {
        this.f53243c = objArr;
        this.f53244d = i10;
        this.f53245e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        g64.m49641l(i10, this.f53245e, "index");
        Object obj = this.f53243c[i10 + i10 + this.f53244d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53245e;
    }
}
