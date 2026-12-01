package com.google.android.gms.internal.ads;

import java.util.Map;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class y95 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Map.Entry f60165a;

    /* JADX INFO: renamed from: a */
    public final aa5 m58176a() {
        return (aa5) this.f60165a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f60165a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        aa5 aa5Var = (aa5) this.f60165a.getValue();
        if (aa5Var == null) {
            return null;
        }
        return aa5Var.m46138a();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof ra5)) {
            C16412h0.m82600a("Lazy field only supports MessageLite values.");
            return null;
        }
        Map.Entry entry = this.f60165a;
        ra5 ra5Var = ((aa5) entry.getValue()).f42655d;
        entry.setValue(new aa5((ra5) obj));
        return ra5Var;
    }
}
