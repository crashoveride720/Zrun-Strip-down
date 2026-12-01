package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.x6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9628x6 implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final v92 f59560a;

    /* JADX INFO: renamed from: b */
    public final v92 f59561b;

    /* JADX INFO: renamed from: c */
    public long f59562c;

    public C9628x6(long[] jArr, long[] jArr2, long j10) {
        int length = jArr.length;
        int length2 = jArr2.length;
        g64.m49630a(length == length2);
        if (length2 <= 0 || jArr2[0] <= 0) {
            this.f59560a = new v92(length2);
            this.f59561b = new v92(length2);
        } else {
            int i10 = length2 + 1;
            v92 v92Var = new v92(i10);
            this.f59560a = v92Var;
            v92 v92Var2 = new v92(i10);
            this.f59561b = v92Var2;
            v92Var.m56886a(0L);
            v92Var2.m56886a(0L);
        }
        this.f59560a.m56887b(jArr);
        this.f59561b.m56887b(jArr2);
        this.f59562c = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        v92 v92Var = this.f59561b;
        if (v92Var.m56889d() == 0) {
            C8958f7 c8958f7 = C8958f7.f47379c;
            return new C8846c7(c8958f7, c8958f7);
        }
        int iM52695P = m93.m52695P(v92Var, j10, true, true);
        long jM56888c = v92Var.m56888c(iM52695P);
        v92 v92Var2 = this.f59560a;
        C8958f7 c8958f8 = new C8958f7(jM56888c, v92Var2.m56888c(iM52695P));
        if (c8958f8.f47380a == j10 || iM52695P == v92Var.m56889d() - 1) {
            return new C8846c7(c8958f8, c8958f8);
        }
        int i10 = iM52695P + 1;
        return new C8846c7(c8958f8, new C8958f7(v92Var.m56888c(i10), v92Var2.m56888c(i10)));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f59562c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return this.f59561b.m56889d() > 0;
    }
}
