package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class pn5 {

    /* JADX INFO: renamed from: i */
    public static final pn5 f54564i = new pn5(new on5());

    /* JADX INFO: renamed from: a */
    public final w94 f54565a;

    /* JADX INFO: renamed from: b */
    public final Double f54566b = null;

    /* JADX INFO: renamed from: c */
    public final Double f54567c = null;

    /* JADX INFO: renamed from: d */
    public final boolean f54568d = true;

    /* JADX INFO: renamed from: e */
    public final boolean f54569e = true;

    /* JADX INFO: renamed from: h */
    public final boolean f54572h = true;

    /* JADX INFO: renamed from: f */
    public final boolean f54570f = true;

    /* JADX INFO: renamed from: g */
    public final boolean f54571g = true;

    public pn5(on5 on5Var) {
        this.f54565a = on5Var.m53950a();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pn5) && this.f54565a.equals(((pn5) obj).f54565a);
    }

    public final int hashCode() {
        w94 w94Var = this.f54565a;
        Boolean bool = Boolean.TRUE;
        return Objects.hash(w94Var, null, null, bool, bool, bool, bool, bool);
    }
}
