package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class p84 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ s84 f54283a;

    public /* synthetic */ p84(s84 s84Var, byte[] bArr) {
        Objects.requireNonNull(s84Var);
        this.f54283a = s84Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f54283a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f54283a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        s84 s84Var = this.f54283a;
        Map mapM55583f = s84Var.m55583f();
        return mapM55583f != null ? mapM55583f.keySet().iterator() : new k84(s84Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        s84 s84Var = this.f54283a;
        Map mapM55583f = s84Var.m55583f();
        if (mapM55583f != null) {
            return mapM55583f.keySet().remove(obj);
        }
        return s84Var.m55590p(obj) != s84.f56301g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f54283a.size();
    }
}
