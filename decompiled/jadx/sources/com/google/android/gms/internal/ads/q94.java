package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class q94 extends cc4 {

    /* JADX INFO: renamed from: a */
    public final Iterator f54881a;

    /* JADX INFO: renamed from: b */
    public Object f54882b;

    /* JADX INFO: renamed from: c */
    public Iterator f54883c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ u94 f54884d;

    public q94(u94 u94Var) {
        Objects.requireNonNull(u94Var);
        this.f54884d = u94Var;
        this.f54881a = u94Var.f57838d.entrySet().mo50274j().listIterator(0);
        this.f54882b = null;
        this.f54883c = ca4.f45221d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54883c.hasNext() || this.f54881a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.f54883c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f54881a.next();
            this.f54882b = entry.getKey();
            this.f54883c = ((h94) entry.getValue()).iterator();
        }
        Object obj = this.f54882b;
        Objects.requireNonNull(obj);
        return new AbstractMap.SimpleImmutableEntry(obj, this.f54883c.next());
    }
}
