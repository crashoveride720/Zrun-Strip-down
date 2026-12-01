package com.google.android.gms.internal.consent_sdk;

import java.util.Map;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.hg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9895hg implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Map.Entry f61830a;

    /* JADX INFO: renamed from: a */
    public final C9954kg m59114a() {
        return (C9954kg) this.f61830a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f61830a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((C9954kg) this.f61830a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof InterfaceC9792ch) {
            return ((C9954kg) this.f61830a.getValue()).m59201c((InterfaceC9792ch) obj);
        }
        C16412h0.m82600a("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        return null;
    }
}
