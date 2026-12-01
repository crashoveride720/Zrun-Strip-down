package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p743y0.C20364b;

/* JADX INFO: loaded from: classes4.dex */
public class w74 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f58956a;

    /* JADX INFO: renamed from: b */
    public final Collection f58957b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ x74 f58958c;

    public w74(x74 x74Var) {
        Objects.requireNonNull(x74Var);
        this.f58958c = x74Var;
        Collection collection = x74Var.f59631b;
        this.f58957b = collection;
        this.f58956a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: renamed from: a */
    public final void m57277a() {
        x74 x74Var = this.f58958c;
        x74Var.m57750e();
        if (x74Var.f59631b == this.f58957b) {
            return;
        }
        C20364b.m96000a();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m57277a();
        return this.f58956a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        m57277a();
        return this.f58956a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f58956a.remove();
        x74 x74Var = this.f58958c;
        a84 a84Var = x74Var.f59634e;
        a84Var.m46092s(a84Var.m46091r() - 1);
        x74Var.m57752p();
    }

    public w74(x74 x74Var, Iterator it) {
        Objects.requireNonNull(x74Var);
        this.f58958c = x74Var;
        this.f58957b = x74Var.f59631b;
        this.f58956a = it;
    }
}
