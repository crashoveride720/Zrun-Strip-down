package com.google.android.gms.internal.ads;

import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ea4 extends cc4 {

    /* JADX INFO: renamed from: a */
    public final Object f46847a;

    /* JADX INFO: renamed from: b */
    public boolean f46848b;

    public ea4(Object obj) {
        this.f46847a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f46848b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f46848b) {
            C18109a0.m88300a();
            return null;
        }
        this.f46848b = true;
        return this.f46847a;
    }
}
