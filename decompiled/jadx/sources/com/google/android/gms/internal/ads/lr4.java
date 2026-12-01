package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class lr4 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f52153a;

    /* JADX INFO: renamed from: b */
    public final Iterator f52154b;

    public /* synthetic */ lr4(Iterator it, Iterator it2, byte[] bArr) {
        this.f52153a = it;
        this.f52154b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f52153a.hasNext() || this.f52154b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it = this.f52153a;
        return it.hasNext() ? it.next() : this.f52154b.next();
    }
}
