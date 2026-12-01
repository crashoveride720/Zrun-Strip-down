package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class r84 extends AbstractCollection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ s84 f55397a;

    public /* synthetic */ r84(s84 s84Var, byte[] bArr) {
        Objects.requireNonNull(s84Var);
        this.f55397a = s84Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f55397a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        s84 s84Var = this.f55397a;
        Map mapM55583f = s84Var.m55583f();
        return mapM55583f != null ? mapM55583f.values().iterator() : new m84(s84Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f55397a.size();
    }
}
