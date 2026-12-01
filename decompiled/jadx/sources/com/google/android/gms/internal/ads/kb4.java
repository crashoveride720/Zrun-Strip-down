package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class kb4 extends w94 {

    /* JADX INFO: renamed from: c */
    public final transient p94 f51307c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f51308d;

    /* JADX INFO: renamed from: e */
    public final transient int f51309e;

    public kb4(p94 p94Var, Object[] objArr, int i10, int i11) {
        this.f51307c = p94Var;
        this.f51308d = objArr;
        this.f51309e = i11;
    }

    @Override // com.google.android.gms.internal.ads.w94
    /* JADX INFO: renamed from: C */
    public final m94 mo51763C() {
        return new jb4(this);
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ Object[] m51764I() {
        return this.f51308d;
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ int m51765J() {
        return this.f51309e;
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f51307c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.w94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public final cc4 iterator() {
        return mo50274j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return mo50274j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: o */
    public final int mo50276o(Object[] objArr, int i10) {
        return mo50274j().mo50276o(objArr, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f51309e;
    }
}
