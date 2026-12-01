package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class jr4 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f50950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f50951b;

    public jr4(mr4 mr4Var, List list, List list2) {
        this.f50950a = list;
        this.f50951b = list2;
        Objects.requireNonNull(mr4Var);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new lr4(this.f50950a.iterator(), this.f50951b.iterator(), null);
    }
}
