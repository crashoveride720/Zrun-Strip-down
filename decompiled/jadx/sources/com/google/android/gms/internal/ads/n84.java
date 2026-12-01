package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class n84 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ s84 f53188a;

    public /* synthetic */ n84(s84 s84Var, byte[] bArr) {
        Objects.requireNonNull(s84Var);
        this.f53188a = s84Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f53188a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        s84 s84Var = this.f53188a;
        Map mapM55583f = s84Var.m55583f();
        if (mapM55583f != null) {
            return mapM55583f.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iM55589o = s84Var.m55589o(entry.getKey());
            if (iM55589o != -1 && Objects.equals(s84Var.m55596v(iM55589o), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        s84 s84Var = this.f53188a;
        Map mapM55583f = s84Var.m55583f();
        return mapM55583f != null ? mapM55583f.entrySet().iterator() : new l84(s84Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM55588n;
        int iM56045d;
        s84 s84Var = this.f53188a;
        Map mapM55583f = s84Var.m55583f();
        if (mapM55583f != null) {
            return mapM55583f.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (s84Var.m55582e() || (iM56045d = t84.m56045d(entry.getKey(), entry.getValue(), (iM55588n = s84Var.m55588n()), s84Var.m55591q(), s84Var.m55592r(), s84Var.m55593s(), s84Var.m55594t())) == -1) {
            return false;
        }
        s84Var.m55585j(iM56045d, iM55588n);
        s84Var.m55572A(s84Var.m55599z() - 1);
        s84Var.m55584i();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f53188a.size();
    }
}
