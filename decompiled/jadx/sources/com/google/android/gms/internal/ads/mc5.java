package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p527oo.InterfaceC16999a;

/* JADX INFO: loaded from: classes4.dex */
public final class mc5 extends jc5 implements Set, InterfaceC16999a {

    /* JADX INFO: renamed from: b */
    public final Set f52559b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc5(Set set) {
        super(set);
        set.getClass();
        this.f52559b = set;
    }

    @Override // com.google.android.gms.internal.ads.jc5, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return super.contains((Map.Entry) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.jc5, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new lc5(this.f52559b.iterator());
    }
}
