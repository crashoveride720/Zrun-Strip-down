package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class p74 implements Iterator {

    /* JADX INFO: renamed from: a */
    public Map.Entry f54263a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Iterator f54264b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ q74 f54265c;

    public p74(q74 q74Var, Iterator it) {
        this.f54264b = it;
        Objects.requireNonNull(q74Var);
        this.f54265c = q74Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54264b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f54264b.next();
        this.f54263a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        g64.m49638i(this.f54263a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f54263a.getValue();
        this.f54264b.remove();
        int size = collection.size();
        a84 a84Var = this.f54265c.f54858b;
        a84Var.m46092s(a84Var.m46091r() - size);
        collection.clear();
        this.f54263a = null;
    }
}
