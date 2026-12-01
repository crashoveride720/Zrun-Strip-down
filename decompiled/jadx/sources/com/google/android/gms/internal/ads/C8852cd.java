package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cd */
/* JADX INFO: loaded from: classes4.dex */
public final class C8852cd implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8890dd f45253a;

    public /* synthetic */ C8852cd(C8890dd c8890dd, byte[] bArr) {
        Objects.requireNonNull(c8890dd);
        this.f45253a = c8890dd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        C8890dd c8890dd = this.f45253a;
        long jM48177a = c8890dd.m48177a() + BigInteger.valueOf(c8890dd.m48181e().m53805h(j10)).multiply(BigInteger.valueOf(c8890dd.m48180d() - c8890dd.m48177a())).divide(BigInteger.valueOf(c8890dd.m48182f())).longValue();
        String str = m93.f52494a;
        C8958f7 c8958f7 = new C8958f7(j10, Math.max(c8890dd.m48177a(), Math.min(jM48177a - 30000, c8890dd.m48180d() - 1)));
        return new C8846c7(c8958f7, c8958f7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        C8890dd c8890dd = this.f45253a;
        return c8890dd.m48181e().m53804g(c8890dd.m48182f());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
