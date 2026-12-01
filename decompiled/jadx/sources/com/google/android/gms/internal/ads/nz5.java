package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class nz5 implements d06 {

    /* JADX INFO: renamed from: a */
    public final int f53591a;

    /* JADX INFO: renamed from: b */
    public final boolean f53592b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ rz5 f53593c;

    public /* synthetic */ nz5(rz5 rz5Var, int i10, boolean z10, byte[] bArr) {
        Objects.requireNonNull(rz5Var);
        this.f53593c = rz5Var;
        this.f53591a = i10;
        this.f53592b = z10;
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: a */
    public final int mo47418a(long j10) {
        return this.f53593c.m55378W(this.f53591a, j10);
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: b */
    public final int mo47419b(dm5 dm5Var, wi5 wi5Var, int i10) {
        return this.f53593c.m55377V(this.f53591a, dm5Var, wi5Var, i10);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int m53691c() {
        return this.f53591a;
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: e */
    public final int mo47422e() {
        return this.f53592b ? 4 : 0;
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: j */
    public final void mo47424j() throws IOException {
        this.f53593c.m55375T(this.f53591a);
    }

    @Override // com.google.android.gms.internal.ads.d06
    public final boolean zzc() {
        return this.f53593c.m55374S(this.f53591a);
    }
}
