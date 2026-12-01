package com.google.android.gms.internal.ads;

import java.util.Iterator;
import p527oo.InterfaceC16999a;

/* JADX INFO: loaded from: classes4.dex */
public final class kc5 implements Iterator, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f51319a;

    public kc5(Iterator it) {
        it.getClass();
        this.f51319a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f51319a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f51319a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
