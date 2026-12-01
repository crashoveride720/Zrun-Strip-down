package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class vm5 implements nm5 {

    /* JADX INFO: renamed from: a */
    public final dy5 f58648a;

    /* JADX INFO: renamed from: d */
    public int f58651d;

    /* JADX INFO: renamed from: e */
    public boolean f58652e;

    /* JADX INFO: renamed from: c */
    public final List f58650c = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final Object f58649b = new Object();

    public vm5(ky5 ky5Var, boolean z10) {
        this.f58648a = new dy5(ky5Var, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m57024a(int i10) {
        this.f58651d = i10;
        this.f58652e = false;
        this.f58650c.clear();
    }

    @Override // com.google.android.gms.internal.ads.nm5
    /* JADX INFO: renamed from: k */
    public final Object mo49777k() {
        return this.f58649b;
    }

    @Override // com.google.android.gms.internal.ads.nm5
    /* JADX INFO: renamed from: p */
    public final AbstractC9653xv mo49778p() {
        return this.f58648a.m48441K();
    }
}
