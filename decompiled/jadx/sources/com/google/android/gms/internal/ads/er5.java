package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes4.dex */
public final class er5 {

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f47095a = new SparseBooleanArray();

    /* JADX INFO: renamed from: b */
    public boolean f47096b;

    /* JADX INFO: renamed from: a */
    public final er5 m48822a(int i10) {
        g64.m49637h(!this.f47096b);
        this.f47095a.append(i10, true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final er5 m48823b(int... iArr) {
        for (int i10 : iArr) {
            m48822a(i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final fs5 m48824c() {
        g64.m49637h(!this.f47096b);
        this.f47096b = true;
        return new fs5(this.f47095a, null);
    }
}
