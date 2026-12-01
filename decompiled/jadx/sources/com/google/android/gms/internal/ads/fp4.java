package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class fp4 {

    /* JADX INFO: renamed from: a */
    public final long[] f47679a;

    /* JADX INFO: renamed from: b */
    public final long[] f47680b;

    /* JADX INFO: renamed from: c */
    public final long[] f47681c;

    public fp4(fp4 fp4Var) {
        this.f47679a = Arrays.copyOf(fp4Var.f47679a, 10);
        this.f47680b = Arrays.copyOf(fp4Var.f47680b, 10);
        this.f47681c = Arrays.copyOf(fp4Var.f47681c, 10);
    }

    /* JADX INFO: renamed from: a */
    public void mo49412a(long[] jArr, long[] jArr2) {
        System.arraycopy(jArr2, 0, jArr, 0, 10);
    }

    /* JADX INFO: renamed from: b */
    public final void m49413b(fp4 fp4Var, int i10) {
        ep4.m48810a(this.f47679a, fp4Var.f47679a, i10);
        ep4.m48810a(this.f47680b, fp4Var.f47680b, i10);
        ep4.m48810a(this.f47681c, fp4Var.f47681c, i10);
    }

    public fp4() {
        this(new long[10], new long[10], new long[10]);
    }

    public fp4(long[] jArr, long[] jArr2, long[] jArr3) {
        this.f47679a = jArr;
        this.f47680b = jArr2;
        this.f47681c = jArr3;
    }
}
