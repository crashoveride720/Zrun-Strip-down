package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class hh5 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f49284a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ih5 f49285b;

    public hh5(ih5 ih5Var) {
        this.f49285b = ih5Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f49284a;
        ih5 ih5Var = this.f49285b;
        return i10 < ih5Var.f49923a.size() || ih5Var.f49924b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f49284a;
        ih5 ih5Var = this.f49285b;
        List list = ih5Var.f49923a;
        if (i10 >= list.size()) {
            list.add(ih5Var.f49924b.next());
            return next();
        }
        int i11 = this.f49284a;
        this.f49284a = i11 + 1;
        return list.get(i11);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
