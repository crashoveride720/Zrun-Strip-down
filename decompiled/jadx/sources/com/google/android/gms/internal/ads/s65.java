package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class s65 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ x65 f56265a;

    public s65(x65 x65Var) {
        Objects.requireNonNull(x65Var);
        this.f56265a = x65Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f56265a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj instanceof Map.Entry) && this.f56265a.m57738c((Map.Entry) obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new r65(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        x65 x65Var;
        w65 w65VarM57738c;
        if (!(obj instanceof Map.Entry) || (w65VarM57738c = (x65Var = this.f56265a).m57738c((Map.Entry) obj)) == null) {
            return false;
        }
        x65Var.m57739d(w65VarM57738c, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f56265a.f59605c;
    }
}
