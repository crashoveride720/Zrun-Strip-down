package com.google.android.gms.internal.ads;

import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h74 extends cc4 {

    /* JADX INFO: renamed from: a */
    public Object f49127a;

    /* JADX INFO: renamed from: b */
    public int f49128b = 2;

    /* JADX INFO: renamed from: a */
    public abstract Object mo46898a();

    /* JADX INFO: renamed from: b */
    public final Object m50193b() {
        this.f49128b = 3;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        g64.m49637h(this.f49128b != 4);
        int i10 = this.f49128b;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        if (i11 == 0) {
            return true;
        }
        if (i11 != 2) {
            this.f49128b = 4;
            this.f49127a = mo46898a();
            if (this.f49128b != 3) {
                this.f49128b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        this.f49128b = 2;
        Object obj = this.f49127a;
        this.f49127a = null;
        return obj;
    }
}
