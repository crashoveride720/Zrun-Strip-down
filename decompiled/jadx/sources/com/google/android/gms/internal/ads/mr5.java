package com.google.android.gms.internal.ads;

import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class mr5 {

    /* JADX INFO: renamed from: a */
    public boolean f52808a;

    /* JADX INFO: renamed from: b */
    public boolean f52809b;

    /* JADX INFO: renamed from: c */
    public boolean f52810c;

    /* JADX INFO: renamed from: d */
    public int f52811d = 0;

    /* JADX INFO: renamed from: a */
    public final mr5 m53087a(boolean z10) {
        this.f52808a = z10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final mr5 m53088b(boolean z10) {
        this.f52809b = z10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final mr5 m53089c(boolean z10) {
        this.f52810c = z10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final mr5 m53090d(int i10) {
        this.f52811d = i10;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final nr5 m53091e() {
        if (this.f52808a || !(this.f52809b || this.f52810c)) {
            return new nr5(this, null);
        }
        C18248r0.m88772a("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean m53092f() {
        return this.f52808a;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean m53093g() {
        return this.f52809b;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean m53094h() {
        return this.f52810c;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int m53095i() {
        return this.f52811d;
    }
}
