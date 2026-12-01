package com.google.android.gms.internal.ads;

import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class dr5 {

    /* JADX INFO: renamed from: a */
    public boolean f46143a;

    /* JADX INFO: renamed from: b */
    public boolean f46144b;

    /* JADX INFO: renamed from: c */
    public boolean f46145c;

    /* JADX INFO: renamed from: a */
    public final dr5 m48336a(boolean z10) {
        this.f46143a = z10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final dr5 m48337b(boolean z10) {
        this.f46144b = z10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final dr5 m48338c(boolean z10) {
        this.f46145c = z10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final fr5 m48339d() {
        if (this.f46143a || !(this.f46144b || this.f46145c)) {
            return new fr5(this, null);
        }
        C18248r0.m88772a("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean m48340e() {
        return this.f46143a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean m48341f() {
        return this.f46144b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean m48342g() {
        return this.f46145c;
    }
}
