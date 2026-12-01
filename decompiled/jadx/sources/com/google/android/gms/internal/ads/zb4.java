package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class zb4 extends w94 {

    /* JADX INFO: renamed from: c */
    public final transient Object f60979c;

    public zb4(Object obj) {
        obj.getClass();
        this.f60979c = obj;
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f60979c.equals(obj);
    }

    @Override // com.google.android.gms.internal.ads.w94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public final cc4 iterator() {
        return new ea4(this.f60979c);
    }

    @Override // com.google.android.gms.internal.ads.w94, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f60979c.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new ea4(this.f60979c);
    }

    @Override // com.google.android.gms.internal.ads.w94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: j */
    public final m94 mo50274j() {
        return m94.m52736s(this.f60979c);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: o */
    public final int mo50276o(Object[] objArr, int i10) {
        objArr[i10] = this.f60979c;
        return i10 + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f60979c.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 2);
        sb2.append("[");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
