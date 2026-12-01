package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import p527oo.InterfaceC16999a;

/* JADX INFO: loaded from: classes4.dex */
public final class lc5 implements Iterator, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f51938a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Iterator f51939b;

    public lc5(Iterator it) {
        this.f51939b = it;
        this.f51938a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f51938a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new nc5((Map.Entry) this.f51939b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
