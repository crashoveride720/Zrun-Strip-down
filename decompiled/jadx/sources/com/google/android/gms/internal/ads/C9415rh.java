package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9415rh implements InterfaceC9179l5 {

    /* JADX INFO: renamed from: a */
    public final k63 f55619a;

    /* JADX INFO: renamed from: b */
    public final rq2 f55620b = new rq2();

    /* JADX INFO: renamed from: c */
    public final int f55621c;

    public C9415rh(int i10, k63 k63Var, int i11) {
        this.f55621c = i10;
        this.f55619a = k63Var;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9179l5
    /* JADX INFO: renamed from: a */
    public final C9141k5 mo50213a(InterfaceC8845c6 interfaceC8845c6, long j10) throws IOException {
        int iM48733a;
        int iM48733a2;
        long jMo47644O0 = interfaceC8845c6.mo47644O0();
        int iMin = (int) Math.min(112800L, interfaceC8845c6.mo47645P0() - jMo47644O0);
        rq2 rq2Var = this.f55620b;
        rq2Var.m55279z(iMin);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, iMin);
        int iM55235D = rq2Var.m55235D();
        long j11 = -1;
        long j12 = -9223372036854775807L;
        long j13 = -1;
        while (rq2Var.m55234C() >= 188 && (iM48733a2 = (iM48733a = C8931ei.m48733a(rq2Var.m55239H(), rq2Var.m55237F(), iM55235D)) + 188) <= iM55235D) {
            long jM48734b = C8931ei.m48734b(rq2Var, iM48733a, this.f55621c);
            if (jM48734b != -9223372036854775807L) {
                long jM51673e = this.f55619a.m51673e(jM48734b);
                if (jM51673e > j10) {
                    return j12 == -9223372036854775807L ? C9141k5.m51647a(jM51673e, jMo47644O0) : C9141k5.m51649c(jMo47644O0 + j13);
                }
                j13 = iM48733a;
                if (100000 + jM51673e > j10) {
                    return C9141k5.m51649c(jMo47644O0 + j13);
                }
                j12 = jM51673e;
            }
            rq2Var.m55238G(iM48733a2);
            j11 = iM48733a2;
        }
        return j12 != -9223372036854775807L ? C9141k5.m51648b(j12, jMo47644O0 + j11) : C9141k5.f51154d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9179l5
    /* JADX INFO: renamed from: p */
    public final void mo50332p() {
        byte[] bArr = m93.f52495b;
        int length = bArr.length;
        this.f55620b.m55232A(bArr, 0);
    }
}
