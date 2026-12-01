package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class vb4 extends ub4 implements SortedSet {
    public vb4(SortedSet sortedSet, i64 i64Var) {
        super(sortedSet, i64Var);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f49151a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f49151a.iterator();
        it.getClass();
        i64 i64Var = this.f49152b;
        i64Var.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (i64Var.mo48098a(next)) {
                return next;
            }
        }
        C18109a0.m88300a();
        return null;
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new vb4(((SortedSet) this.f49151a).headSet(obj), this.f49152b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f49151a;
        while (true) {
            i64 i64Var = this.f49152b;
            Object objLast = sortedSetHeadSet.last();
            if (i64Var.mo48098a(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new vb4(((SortedSet) this.f49151a).subSet(obj, obj2), this.f49152b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new vb4(((SortedSet) this.f49151a).tailSet(obj), this.f49152b);
    }
}
