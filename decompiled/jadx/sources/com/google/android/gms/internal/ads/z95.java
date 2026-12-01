package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class z95 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f60932a;

    public z95(Iterator it) {
        this.f60932a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f60932a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f60932a.next();
        return entry.getValue() instanceof aa5 ? new y95(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f60932a.remove();
    }
}
