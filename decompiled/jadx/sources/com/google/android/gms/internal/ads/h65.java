package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class h65 extends i65 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final ArrayList f49123a = new ArrayList();

    @Override // com.google.android.gms.internal.ads.i65
    /* JADX INFO: renamed from: e */
    public final String mo50185e() {
        ArrayList arrayList = this.f49123a;
        int size = arrayList.size();
        if (size == 1) {
            return ((i65) arrayList.get(0)).mo50185e();
        }
        qq2.m54794a(String.valueOf(size).length() + 37, "Array must have size 1, but has size ", size);
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof h65) && ((h65) obj).f49123a.equals(this.f49123a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f49123a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f49123a.iterator();
    }

    /* JADX INFO: renamed from: j */
    public final void m50186j(i65 i65Var) {
        this.f49123a.add(i65Var);
    }

    /* JADX INFO: renamed from: m */
    public final int m50187m() {
        return this.f49123a.size();
    }

    /* JADX INFO: renamed from: o */
    public final i65 m50188o(int i10) {
        return (i65) this.f49123a.get(i10);
    }
}
