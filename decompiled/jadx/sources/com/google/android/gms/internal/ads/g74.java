package com.google.android.gms.internal.ads;

import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g74 extends dc4 {

    /* JADX INFO: renamed from: a */
    public final int f48186a;

    /* JADX INFO: renamed from: b */
    public int f48187b;

    public g74(int i10, int i11) {
        g64.m49642m(i11, i10, "index");
        this.f48186a = i10;
        this.f48187b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo47704a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f48187b < this.f48186a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f48187b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f48187b;
        this.f48187b = i10 + 1;
        return mo47704a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f48187b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f48187b - 1;
        this.f48187b = i10;
        return mo47704a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f48187b - 1;
    }
}
