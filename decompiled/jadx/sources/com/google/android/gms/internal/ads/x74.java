package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import p743y0.C20364b;

/* JADX INFO: loaded from: classes4.dex */
public class x74 extends AbstractCollection {

    /* JADX INFO: renamed from: a */
    public final Object f59630a;

    /* JADX INFO: renamed from: b */
    public Collection f59631b;

    /* JADX INFO: renamed from: c */
    public final x74 f59632c;

    /* JADX INFO: renamed from: d */
    public final Collection f59633d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ a84 f59634e;

    public x74(a84 a84Var, Object obj, Collection collection, x74 x74Var) {
        Objects.requireNonNull(a84Var);
        this.f59634e = a84Var;
        this.f59630a = obj;
        this.f59631b = collection;
        this.f59632c = x74Var;
        this.f59633d = x74Var == null ? null : x74Var.f59631b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        m57750e();
        boolean zIsEmpty = this.f59631b.isEmpty();
        boolean zAdd = this.f59631b.add(obj);
        if (zAdd) {
            a84 a84Var = this.f59634e;
            a84Var.m46092s(a84Var.m46091r() + 1);
            if (zIsEmpty) {
                m57751g();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f59631b.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f59631b.size();
        a84 a84Var = this.f59634e;
        a84Var.m46092s(a84Var.m46091r() + (size2 - size));
        if (size != 0) {
            return zAddAll;
        }
        m57751g();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f59631b.clear();
        a84 a84Var = this.f59634e;
        a84Var.m46092s(a84Var.m46091r() - size);
        m57752p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        m57750e();
        return this.f59631b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        m57750e();
        return this.f59631b.containsAll(collection);
    }

    /* JADX INFO: renamed from: e */
    public final void m57750e() {
        x74 x74Var = this.f59632c;
        if (x74Var != null) {
            x74Var.m57750e();
            if (x74Var.f59631b == this.f59633d) {
                return;
            }
            C20364b.m96000a();
            return;
        }
        if (this.f59631b.isEmpty()) {
            a84 a84Var = this.f59634e;
            Collection collection = (Collection) a84Var.m46090q().get(this.f59630a);
            if (collection != null) {
                this.f59631b = collection;
            }
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        m57750e();
        return this.f59631b.equals(obj);
    }

    /* JADX INFO: renamed from: g */
    public final void m57751g() {
        x74 x74Var = this.f59632c;
        if (x74Var != null) {
            x74Var.m57751g();
            return;
        }
        a84 a84Var = this.f59634e;
        a84Var.m46090q().put(this.f59630a, this.f59631b);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        m57750e();
        return this.f59631b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        m57750e();
        return new w74(this);
    }

    /* JADX INFO: renamed from: p */
    public final void m57752p() {
        x74 x74Var = this.f59632c;
        if (x74Var != null) {
            x74Var.m57752p();
        } else if (this.f59631b.isEmpty()) {
            a84 a84Var = this.f59634e;
            a84Var.m46090q().remove(this.f59630a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        m57750e();
        boolean zRemove = this.f59631b.remove(obj);
        if (zRemove) {
            a84 a84Var = this.f59634e;
            a84Var.m46092s(a84Var.m46091r() - 1);
            m57752p();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f59631b.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.f59631b.size();
            a84 a84Var = this.f59634e;
            a84Var.m46092s(a84Var.m46091r() + (size2 - size));
            m57752p();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f59631b.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.f59631b.size();
            a84 a84Var = this.f59634e;
            a84Var.m46092s(a84Var.m46091r() + (size2 - size));
            m57752p();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        m57750e();
        return this.f59631b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m57750e();
        return this.f59631b.toString();
    }
}
