package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ib4 extends m94 {

    /* JADX INFO: renamed from: e */
    public static final m94 f49825e = new ib4(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f49826c;

    /* JADX INFO: renamed from: d */
    public final transient int f49827d;

    public ib4(Object[] objArr, int i10) {
        this.f49826c = objArr;
        this.f49827d = i10;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: g */
    public final Object[] mo50271g() {
        return this.f49826c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        g64.m49641l(i10, this.f49827d, "index");
        Object obj = this.f49826c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: h */
    public final int mo50272h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: i */
    public final int mo50273i() {
        return this.f49827d;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.m94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: o */
    public final int mo50276o(Object[] objArr, int i10) {
        Object[] objArr2 = this.f49826c;
        int i11 = this.f49827d;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f49827d;
    }
}
