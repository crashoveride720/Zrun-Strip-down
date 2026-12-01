package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class pb4 extends w94 {

    /* JADX INFO: renamed from: h */
    public static final Object[] f54365h;

    /* JADX INFO: renamed from: i */
    public static final pb4 f54366i;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f54367c;

    /* JADX INFO: renamed from: d */
    public final transient int f54368d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f54369e;

    /* JADX INFO: renamed from: f */
    public final transient int f54370f;

    /* JADX INFO: renamed from: g */
    public final transient int f54371g;

    static {
        Object[] objArr = new Object[0];
        f54365h = objArr;
        f54366i = new pb4(objArr, 0, objArr, 0, 0);
    }

    public pb4(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f54367c = objArr;
        this.f54368d = i10;
        this.f54369e = objArr2;
        this.f54370f = i11;
        this.f54371g = i12;
    }

    @Override // com.google.android.gms.internal.ads.w94
    /* JADX INFO: renamed from: A */
    public final boolean mo54210A() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.w94
    /* JADX INFO: renamed from: C */
    public final m94 mo51763C() {
        return m94.m52733C(this.f54367c, this.f54371g);
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f54369e;
            if (objArr.length != 0) {
                int iM48639b = e94.m48639b(obj);
                while (true) {
                    int i10 = iM48639b & this.f54370f;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM48639b = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.w94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public final cc4 iterator() {
        return mo50274j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: g */
    public final Object[] mo50271g() {
        return this.f54367c;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: h */
    public final int mo50272h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.w94, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f54368d;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: i */
    public final int mo50273i() {
        return this.f54371g;
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return mo50274j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: o */
    public final int mo50276o(Object[] objArr, int i10) {
        Object[] objArr2 = this.f54367c;
        int i11 = this.f54371g;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f54371g;
    }
}
