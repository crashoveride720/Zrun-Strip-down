package com.google.android.gms.internal.consent_sdk;

import retrofit2.C18109a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.w2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10180w2 extends AbstractC9757b3 {

    /* JADX INFO: renamed from: a */
    public final Object f62164a;

    /* JADX INFO: renamed from: b */
    public boolean f62165b;

    public C10180w2(Object obj) {
        this.f62164a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f62165b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f62165b) {
            C18109a0.m88300a();
            return null;
        }
        this.f62165b = true;
        return this.f62164a;
    }
}
