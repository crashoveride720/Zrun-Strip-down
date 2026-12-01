package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class c84 extends AbstractCollection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ d84 f45179a;

    public c84(d84 d84Var) {
        Objects.requireNonNull(d84Var);
        this.f45179a = d84Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f45179a.mo46078G0();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f45179a.mo48114f(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f45179a.mo46081d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f45179a.mo46084j();
    }
}
