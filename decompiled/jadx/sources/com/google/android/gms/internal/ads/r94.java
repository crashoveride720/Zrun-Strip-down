package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class r94 extends cc4 {

    /* JADX INFO: renamed from: a */
    public final Iterator f55408a;

    /* JADX INFO: renamed from: b */
    public Iterator f55409b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ u94 f55410c;

    public r94(u94 u94Var) {
        Objects.requireNonNull(u94Var);
        this.f55410c = u94Var;
        this.f55408a = ((m94) u94Var.f57838d.values()).listIterator(0);
        this.f55409b = ca4.f45221d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55409b.hasNext() || this.f55408a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f55409b.hasNext()) {
            this.f55409b = ((h94) this.f55408a.next()).iterator();
        }
        return this.f55409b.next();
    }
}
