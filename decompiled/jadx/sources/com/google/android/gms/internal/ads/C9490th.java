package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.th */
/* JADX INFO: loaded from: classes4.dex */
public final class C9490th {

    /* JADX INFO: renamed from: c */
    public boolean f57013c;

    /* JADX INFO: renamed from: d */
    public boolean f57014d;

    /* JADX INFO: renamed from: e */
    public boolean f57015e;

    /* JADX INFO: renamed from: a */
    public final k63 f57011a = new k63(0);

    /* JADX INFO: renamed from: f */
    public long f57016f = -9223372036854775807L;

    /* JADX INFO: renamed from: g */
    public long f57017g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f57018h = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    public final rq2 f57012b = new rq2();

    public C9490th(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56135a() {
        return this.f57013c;
    }

    /* JADX INFO: renamed from: b */
    public final int m56136b(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7, int i10) throws IOException {
        if (i10 <= 0) {
            m56139e(interfaceC8845c6);
            return 0;
        }
        long j10 = -9223372036854775807L;
        if (this.f57015e) {
            if (this.f57017g == -9223372036854775807L) {
                m56139e(interfaceC8845c6);
                return 0;
            }
            if (this.f57014d) {
                long j11 = this.f57016f;
                if (j11 == -9223372036854775807L) {
                    m56139e(interfaceC8845c6);
                    return 0;
                }
                k63 k63Var = this.f57011a;
                this.f57018h = k63Var.m51674f(this.f57017g) - k63Var.m51673e(j11);
                m56139e(interfaceC8845c6);
                return 0;
            }
            int iMin = (int) Math.min(112800L, interfaceC8845c6.mo47645P0());
            if (interfaceC8845c6.mo47644O0() != 0) {
                c8810b7.f44327a = 0L;
                return 1;
            }
            rq2 rq2Var = this.f57012b;
            rq2Var.m55279z(iMin);
            interfaceC8845c6.mo47642K0();
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, iMin);
            int iM55235D = rq2Var.m55235D();
            for (int iM55237F = rq2Var.m55237F(); iM55237F < iM55235D; iM55237F++) {
                if (rq2Var.m55239H()[iM55237F] == 71) {
                    long jM48734b = C8931ei.m48734b(rq2Var, iM55237F, i10);
                    if (jM48734b != -9223372036854775807L) {
                        j10 = jM48734b;
                        break;
                    }
                }
            }
            this.f57016f = j10;
            this.f57014d = true;
            return 0;
        }
        long jMo47645P0 = interfaceC8845c6.mo47645P0();
        int iMin2 = (int) Math.min(112800L, jMo47645P0);
        long j12 = jMo47645P0 - ((long) iMin2);
        if (interfaceC8845c6.mo47644O0() != j12) {
            c8810b7.f44327a = j12;
            return 1;
        }
        rq2 rq2Var2 = this.f57012b;
        rq2Var2.m55279z(iMin2);
        interfaceC8845c6.mo47642K0();
        interfaceC8845c6.mo47651Y0(rq2Var2.m55239H(), 0, iMin2);
        int iM55237F2 = rq2Var2.m55237F();
        int iM55235D2 = rq2Var2.m55235D();
        for (int i11 = iM55235D2 - 188; i11 >= iM55237F2; i11--) {
            byte[] bArrM55239H = rq2Var2.m55239H();
            int i12 = 0;
            for (int i13 = -4; i13 <= 4; i13++) {
                int i14 = (i13 * 188) + i11;
                if (i14 >= iM55237F2 && i14 < iM55235D2 && bArrM55239H[i14] == 71) {
                    i12++;
                    if (i12 == 5) {
                        long jM48734b2 = C8931ei.m48734b(rq2Var2, i11, i10);
                        if (jM48734b2 == -9223372036854775807L) {
                            break;
                        }
                        j10 = jM48734b2;
                        break;
                    }
                } else {
                    i12 = 0;
                }
            }
        }
        this.f57017g = j10;
        this.f57015e = true;
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final long m56137c() {
        return this.f57018h;
    }

    /* JADX INFO: renamed from: d */
    public final k63 m56138d() {
        return this.f57011a;
    }

    /* JADX INFO: renamed from: e */
    public final int m56139e(InterfaceC8845c6 interfaceC8845c6) {
        byte[] bArr = m93.f52495b;
        int length = bArr.length;
        this.f57012b.m55232A(bArr, 0);
        this.f57013c = true;
        interfaceC8845c6.mo47642K0();
        return 0;
    }
}
