package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class m74 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f52481a;

    /* JADX INFO: renamed from: b */
    public Collection f52482b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n74 f52483c;

    public m74(n74 n74Var) {
        Objects.requireNonNull(n74Var);
        this.f52483c = n74Var;
        this.f52481a = n74Var.f53166c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f52481a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f52481a.next();
        this.f52482b = (Collection) entry.getValue();
        return this.f52483c.m53303b(entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        g64.m49638i(this.f52482b != null, "no calls to next() since the last call to remove()");
        this.f52481a.remove();
        int size = this.f52482b.size();
        a84 a84Var = this.f52483c.f53167d;
        a84Var.m46092s(a84Var.m46091r() - size);
        this.f52482b.clear();
        this.f52482b = null;
    }
}
