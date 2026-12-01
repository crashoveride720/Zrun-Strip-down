package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ac4 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f42687a;

    public ac4(Iterator it) {
        it.getClass();
        this.f42687a = it;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo46168a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f42687a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo46168a(this.f42687a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f42687a.remove();
    }
}
