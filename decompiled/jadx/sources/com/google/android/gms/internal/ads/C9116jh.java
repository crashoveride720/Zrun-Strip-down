package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9116jh {

    /* JADX INFO: renamed from: c */
    public boolean f50805c;

    /* JADX INFO: renamed from: d */
    public boolean f50806d;

    /* JADX INFO: renamed from: e */
    public boolean f50807e;

    /* JADX INFO: renamed from: a */
    public final k63 f50803a = new k63(0);

    /* JADX INFO: renamed from: f */
    public long f50808f = -9223372036854775807L;

    /* JADX INFO: renamed from: g */
    public long f50809g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f50810h = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    public final rq2 f50804b = new rq2();

    /* JADX INFO: renamed from: e */
    public static long m51351e(rq2 rq2Var) {
        int iM55237F = rq2Var.m55237F();
        if (rq2Var.m55234C() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        rq2Var.m55243L(bArr, 0, 9);
        rq2Var.m55238G(iM55237F);
        byte b10 = bArr[0];
        if ((b10 & CommandCode.COMMAND_REQ_UPDATE_CON) != 68) {
            return -9223372036854775807L;
        }
        byte b11 = bArr[2];
        if ((b11 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b12 = bArr[4];
        if ((b12 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j10 = b10;
        long j11 = b11;
        long j12 = (248 & j11) >> 3;
        long j13 = (j11 & 3) << 13;
        return j13 | ((bArr[1] & 255) << 20) | ((j10 & 3) << 28) | (((j10 & 56) >> 3) << 30) | (j12 << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b12) & 248) >> 3);
    }

    /* JADX INFO: renamed from: g */
    public static final int m51352g(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m51353a() {
        return this.f50805c;
    }

    /* JADX INFO: renamed from: b */
    public final k63 m51354b() {
        return this.f50803a;
    }

    /* JADX INFO: renamed from: c */
    public final int m51355c(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        long j10 = -9223372036854775807L;
        if (!this.f50807e) {
            long jMo47645P0 = interfaceC8845c6.mo47645P0();
            int iMin = (int) Math.min(20000L, jMo47645P0);
            long j11 = jMo47645P0 - ((long) iMin);
            if (interfaceC8845c6.mo47644O0() != j11) {
                c8810b7.f44327a = j11;
                return 1;
            }
            rq2 rq2Var = this.f50804b;
            rq2Var.m55279z(iMin);
            interfaceC8845c6.mo47642K0();
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, iMin);
            int iM55237F = rq2Var.m55237F();
            for (int iM55235D = rq2Var.m55235D() - 4; iM55235D >= iM55237F; iM55235D--) {
                if (m51352g(rq2Var.m55239H(), iM55235D) == 442) {
                    rq2Var.m55238G(iM55235D + 4);
                    long jM51351e = m51351e(rq2Var);
                    if (jM51351e != -9223372036854775807L) {
                        j10 = jM51351e;
                        break;
                    }
                }
            }
            this.f50809g = j10;
            this.f50807e = true;
            return 0;
        }
        if (this.f50809g == -9223372036854775807L) {
            m51357f(interfaceC8845c6);
            return 0;
        }
        if (this.f50806d) {
            long j12 = this.f50808f;
            if (j12 == -9223372036854775807L) {
                m51357f(interfaceC8845c6);
                return 0;
            }
            k63 k63Var = this.f50803a;
            this.f50810h = k63Var.m51674f(this.f50809g) - k63Var.m51673e(j12);
            m51357f(interfaceC8845c6);
            return 0;
        }
        int iMin2 = (int) Math.min(20000L, interfaceC8845c6.mo47645P0());
        if (interfaceC8845c6.mo47644O0() != 0) {
            c8810b7.f44327a = 0L;
            return 1;
        }
        rq2 rq2Var2 = this.f50804b;
        rq2Var2.m55279z(iMin2);
        interfaceC8845c6.mo47642K0();
        interfaceC8845c6.mo47651Y0(rq2Var2.m55239H(), 0, iMin2);
        int iM55235D2 = rq2Var2.m55235D();
        for (int iM55237F2 = rq2Var2.m55237F(); iM55237F2 < iM55235D2 - 3; iM55237F2++) {
            if (m51352g(rq2Var2.m55239H(), iM55237F2) == 442) {
                rq2Var2.m55238G(iM55237F2 + 4);
                long jM51351e2 = m51351e(rq2Var2);
                if (jM51351e2 != -9223372036854775807L) {
                    j10 = jM51351e2;
                    break;
                }
            }
        }
        this.f50808f = j10;
        this.f50806d = true;
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final long m51356d() {
        return this.f50810h;
    }

    /* JADX INFO: renamed from: f */
    public final int m51357f(InterfaceC8845c6 interfaceC8845c6) {
        byte[] bArr = m93.f52495b;
        int length = bArr.length;
        this.f50804b.m55232A(bArr, 0);
        this.f50805c = true;
        interfaceC8845c6.mo47642K0();
        return 0;
    }
}
