package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class l74 extends qa4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ n74 f51879a;

    public l74(n74 n74Var) {
        Objects.requireNonNull(n74Var);
        this.f51879a = n74Var;
    }

    @Override // com.google.android.gms.internal.ads.qa4, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return i84.m50645a(this.f51879a.f53166c.entrySet(), obj);
    }

    @Override // com.google.android.gms.internal.ads.qa4
    /* JADX INFO: renamed from: e */
    public final Map mo52156e() {
        return this.f51879a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new m74(this.f51879a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        n74 n74Var = this.f51879a;
        n74Var.f53167d.m46089p(entry.getKey());
        return true;
    }
}
