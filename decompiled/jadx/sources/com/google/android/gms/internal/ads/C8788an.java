package com.google.android.gms.internal.ads;

import java.util.function.Supplier;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.an */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C8788an implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42863a;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C8788an f42862c = new C8788an(1);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C8788an f42861b = new C8788an(0);

    public /* synthetic */ C8788an(int i10) {
        this.f42863a = i10;
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return this.f42863a != 0 ? C9421rn.m55153a(null) : new C8900dn();
    }
}
