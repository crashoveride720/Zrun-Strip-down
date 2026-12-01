package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.oz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9321oz {

    /* JADX INFO: renamed from: a */
    public final InputStream f54123a;

    /* JADX INFO: renamed from: b */
    public final boolean f54124b;

    /* JADX INFO: renamed from: c */
    public final boolean f54125c;

    /* JADX INFO: renamed from: d */
    public final long f54126d;

    /* JADX INFO: renamed from: e */
    public final boolean f54127e;

    public C9321oz(InputStream inputStream, boolean z10, boolean z11, long j10, boolean z12) {
        this.f54123a = inputStream;
        this.f54124b = z10;
        this.f54125c = z11;
        this.f54126d = j10;
        this.f54127e = z12;
    }

    /* JADX INFO: renamed from: a */
    public static C9321oz m54048a(InputStream inputStream, boolean z10, boolean z11, long j10, boolean z12) {
        return new C9321oz(inputStream, z10, z11, j10, z12);
    }

    /* JADX INFO: renamed from: b */
    public final InputStream m54049b() {
        return this.f54123a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m54050c() {
        return this.f54124b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m54051d() {
        return this.f54125c;
    }

    /* JADX INFO: renamed from: e */
    public final long m54052e() {
        return this.f54126d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m54053f() {
        return this.f54127e;
    }
}
