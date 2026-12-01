package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class l94 extends m94 {

    /* JADX INFO: renamed from: c */
    public final transient int f51898c;

    /* JADX INFO: renamed from: d */
    public final transient int f51899d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ m94 f51900e;

    public l94(m94 m94Var, int i10, int i11) {
        Objects.requireNonNull(m94Var);
        this.f51900e = m94Var;
        this.f51898c = i10;
        this.f51899d = i11;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: g */
    public final Object[] mo50271g() {
        return this.f51900e.mo50271g();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        g64.m49641l(i10, this.f51899d, "index");
        return this.f51900e.get(i10 + this.f51898c);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: h */
    public final int mo50272h() {
        return this.f51900e.mo50272h() + this.f51898c;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: i */
    public final int mo50273i() {
        return this.f51900e.mo50272h() + this.f51898c + this.f51899d;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.m94
    /* JADX INFO: renamed from: q */
    public final m94 subList(int i10, int i11) {
        g64.m49643n(i10, i11, this.f51899d);
        int i12 = this.f51898c;
        return this.f51900e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f51899d;
    }

    @Override // com.google.android.gms.internal.ads.m94, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
