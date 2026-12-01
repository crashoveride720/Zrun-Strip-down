package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class y94 extends w94 {

    /* JADX INFO: renamed from: c */
    public final transient z94 f60164c;

    public y94(z94 z94Var) {
        this.f60164c = z94Var;
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            z94 z94Var = this.f60164c;
            Object key = entry.getKey();
            Object value = entry.getValue();
            Collection collection = (Collection) z94Var.mo48116m().get(key);
            if (collection != null && collection.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.w94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public final cc4 iterator() {
        return new q94(this.f60164c);
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new q94(this.f60164c);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f60164c.f57839e;
    }
}
