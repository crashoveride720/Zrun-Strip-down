package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class mb5 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ nb5 f52545a;

    public /* synthetic */ mb5(nb5 nb5Var, byte[] bArr) {
        Objects.requireNonNull(nb5Var);
        this.f52545a = nb5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f52545a.get(entry.getKey());
        Object value = entry.getValue();
        if (obj2 != value) {
            return obj2 != null && obj2.equals(value);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nb5 nb5Var = this.f52545a;
        nb5Var.m53375d();
        return new lb5(nb5Var, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f52545a.size();
    }
}
