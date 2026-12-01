package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class di5 {

    /* JADX INFO: renamed from: a */
    public final List f45971a;

    /* JADX INFO: renamed from: b */
    public final List f45972b;

    public /* synthetic */ di5(int i10, int i11, ci5 ci5Var) {
        this.f45971a = ph5.m54280a(i10);
        this.f45972b = ph5.m54280a(i11);
    }

    /* JADX INFO: renamed from: a */
    public final di5 m48233a(bi5 bi5Var) {
        this.f45971a.add(bi5Var);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final di5 m48234b(bi5 bi5Var) {
        this.f45972b.add(bi5Var);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final ei5 m48235c() {
        return new ei5(this.f45971a, this.f45972b, null);
    }
}
