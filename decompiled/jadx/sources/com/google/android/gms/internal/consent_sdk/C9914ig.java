package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ig */
/* JADX INFO: loaded from: classes4.dex */
public final class C9914ig implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f61851a;

    public C9914ig(Iterator it) {
        this.f61851a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f61851a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f61851a.next();
        return entry.getValue() instanceof C9954kg ? new C9895hg(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f61851a.remove();
    }
}
