package com.google.android.gms.internal.ads;

import java.util.Map;
import p527oo.InterfaceC16999a;

/* JADX INFO: loaded from: classes4.dex */
public final class nc5 implements Map.Entry, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map.Entry f53256a;

    public nc5(Map.Entry entry) {
        entry.getClass();
        this.f53256a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f53256a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f53256a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
