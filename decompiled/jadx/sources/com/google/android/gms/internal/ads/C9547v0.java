package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.v0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9547v0 {

    /* JADX INFO: renamed from: a */
    public final int f58260a;

    /* JADX INFO: renamed from: b */
    public final ln5[] f58261b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9248n0[] f58262c;

    /* JADX INFO: renamed from: d */
    public final m70 f58263d;

    /* JADX INFO: renamed from: e */
    public final Object f58264e;

    public C9547v0(ln5[] ln5VarArr, InterfaceC9248n0[] interfaceC9248n0Arr, m70 m70Var, Object obj) {
        int length = ln5VarArr.length;
        g64.m49630a(length == interfaceC9248n0Arr.length);
        this.f58261b = ln5VarArr;
        this.f58262c = (InterfaceC9248n0[]) interfaceC9248n0Arr.clone();
        this.f58263d = m70Var;
        this.f58264e = obj;
        this.f58260a = length;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56813a(int i10) {
        return this.f58261b[i10] != null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m56814b(C9547v0 c9547v0, int i10) {
        return c9547v0 != null && Objects.equals(this.f58261b[i10], c9547v0.f58261b[i10]) && Objects.equals(this.f58262c[i10], c9547v0.f58262c[i10]);
    }
}
