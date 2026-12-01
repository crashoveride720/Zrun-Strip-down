package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.l6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9180l6 implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final C9292o6 f51867a;

    /* JADX INFO: renamed from: b */
    public final long f51868b;

    public C9180l6(C9292o6 c9292o6, long j10) {
        this.f51867a = c9292o6;
        this.f51868b = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        C9292o6 c9292o6 = this.f51867a;
        C9255n6 c9255n6 = c9292o6.f53688k;
        c9255n6.getClass();
        long jM53744b = c9292o6.m53744b(j10);
        long[] jArr = c9255n6.f53139a;
        int iM52694O = m93.m52694O(jArr, jM53744b, true, false);
        long j11 = iM52694O == -1 ? 0L : jArr[iM52694O];
        long[] jArr2 = c9255n6.f53140b;
        C8958f7 c8958f7M52150c = m52150c(j11, iM52694O != -1 ? jArr2[iM52694O] : 0L);
        if (c8958f7M52150c.f47380a == j10 || iM52694O == jArr.length - 1) {
            return new C8846c7(c8958f7M52150c, c8958f7M52150c);
        }
        int i10 = iM52694O + 1;
        return new C8846c7(c8958f7M52150c, m52150c(jArr[i10], jArr2[i10]));
    }

    /* JADX INFO: renamed from: c */
    public final C8958f7 m52150c(long j10, long j11) {
        return new C8958f7((j10 * 1000000) / ((long) this.f51867a.f53682e), this.f51868b + j11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f51867a.m53743a();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
