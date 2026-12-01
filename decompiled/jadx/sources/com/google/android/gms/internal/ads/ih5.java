package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ih5 extends AbstractList {

    /* JADX INFO: renamed from: c */
    public static final jh5 f49922c = jh5.m51366b(ih5.class);

    /* JADX INFO: renamed from: a */
    public final List f49923a;

    /* JADX INFO: renamed from: b */
    public final Iterator f49924b;

    public ih5(List list, Iterator it) {
        this.f49923a = list;
        this.f49924b = it;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        List list = this.f49923a;
        if (list.size() > i10) {
            return list.get(i10);
        }
        Iterator it = this.f49924b;
        if (it.hasNext()) {
            list.add(it.next());
            return get(i10);
        }
        C18109a0.m88300a();
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new hh5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        jh5 jh5Var = f49922c;
        jh5Var.mo48732a("potentially expensive size() call");
        jh5Var.mo48732a("blowup running");
        while (true) {
            Iterator it = this.f49924b;
            boolean zHasNext = it.hasNext();
            List list = this.f49923a;
            if (!zHasNext) {
                return list.size();
            }
            list.add(it.next());
        }
    }
}
