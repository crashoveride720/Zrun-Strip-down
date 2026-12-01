package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class y74 extends w74 implements ListIterator {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ z74 f60136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y74(z74 z74Var, int i10) {
        super(z74Var, ((List) z74Var.f59631b).listIterator(i10));
        Objects.requireNonNull(z74Var);
        this.f60136d = z74Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        z74 z74Var = this.f60136d;
        boolean zIsEmpty = z74Var.isEmpty();
        m57277a();
        ((ListIterator) this.f58956a).add(obj);
        a84 a84Var = z74Var.f60856f;
        a84Var.m46092s(a84Var.m46091r() + 1);
        if (zIsEmpty) {
            z74Var.m57751g();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        m57277a();
        return ((ListIterator) this.f58956a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        m57277a();
        return ((ListIterator) this.f58956a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m57277a();
        return ((ListIterator) this.f58956a).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        m57277a();
        return ((ListIterator) this.f58956a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m57277a();
        ((ListIterator) this.f58956a).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y74(z74 z74Var) {
        super(z74Var);
        Objects.requireNonNull(z74Var);
        this.f60136d = z74Var;
    }
}
