package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class z74 extends x74 implements List {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ a84 f60856f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z74(a84 a84Var, Object obj, List list, x74 x74Var) {
        super(a84Var, obj, list, x74Var);
        Objects.requireNonNull(a84Var);
        this.f60856f = a84Var;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        m57750e();
        boolean zIsEmpty = this.f59631b.isEmpty();
        ((List) this.f59631b).add(i10, obj);
        a84 a84Var = this.f60856f;
        a84Var.m46092s(a84Var.m46091r() + 1);
        if (zIsEmpty) {
            m57751g();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f59631b).addAll(i10, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f59631b.size();
        a84 a84Var = this.f60856f;
        a84Var.m46092s(a84Var.m46091r() + (size2 - size));
        if (size != 0) {
            return zAddAll;
        }
        m57751g();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        m57750e();
        return ((List) this.f59631b).get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m57750e();
        return ((List) this.f59631b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m57750e();
        return ((List) this.f59631b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        m57750e();
        return new y74(this);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        m57750e();
        Object objRemove = ((List) this.f59631b).remove(i10);
        a84 a84Var = this.f60856f;
        a84Var.m46092s(a84Var.m46091r() - 1);
        m57752p();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        m57750e();
        return ((List) this.f59631b).set(i10, obj);
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        m57750e();
        List listSubList = ((List) this.f59631b).subList(i10, i11);
        x74 x74Var = this.f59632c;
        if (x74Var == null) {
            x74Var = this;
        }
        return this.f60856f.m46086l(this.f59630a, listSubList, x74Var);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        m57750e();
        return new y74(this, i10);
    }
}
