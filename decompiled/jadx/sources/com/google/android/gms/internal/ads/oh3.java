package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class oh3 {

    /* JADX INFO: renamed from: a */
    public final kj3 f53896a;

    /* JADX INFO: renamed from: b */
    public final String f53897b;

    /* JADX INFO: renamed from: c */
    public final jg3 f53898c;

    /* JADX INFO: renamed from: d */
    public final String f53899d = "Ad overlay";

    public oh3(View view, jg3 jg3Var, String str) {
        this.f53896a = new kj3(view);
        this.f53897b = view.getClass().getCanonicalName();
        this.f53898c = jg3Var;
    }

    /* JADX INFO: renamed from: a */
    public final kj3 m53882a() {
        return this.f53896a;
    }

    /* JADX INFO: renamed from: b */
    public final String m53883b() {
        return this.f53897b;
    }

    /* JADX INFO: renamed from: c */
    public final jg3 m53884c() {
        return this.f53898c;
    }

    /* JADX INFO: renamed from: d */
    public final String m53885d() {
        return this.f53899d;
    }
}
