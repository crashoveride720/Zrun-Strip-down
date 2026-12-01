package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sa */
/* JADX INFO: loaded from: classes4.dex */
public final class C9445sa {

    /* JADX INFO: renamed from: a */
    public final rq2 f56318a = new rq2(8);

    /* JADX INFO: renamed from: b */
    public int f56319b;

    /* JADX INFO: renamed from: a */
    public final boolean m55601a(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        long jMo47645P0 = interfaceC8845c6.mo47645P0();
        long j10 = 1024;
        if (jMo47645P0 != -1 && jMo47645P0 <= 1024) {
            j10 = jMo47645P0;
        }
        rq2 rq2Var = this.f56318a;
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        this.f56319b = 4;
        for (long jM55256Y = rq2Var.m55256Y(); jM55256Y != 440786851; jM55256Y = ((jM55256Y << 8) & (-256)) | ((long) (rq2Var.m55239H()[0] & 255))) {
            int i10 = (int) j10;
            int i11 = this.f56319b + 1;
            this.f56319b = i11;
            if (i11 == i10) {
                return false;
            }
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 1);
        }
        long jM55602b = m55602b(interfaceC8845c6);
        long j11 = this.f56319b;
        if (jM55602b != Long.MIN_VALUE) {
            long j12 = j11 + jM55602b;
            if (jMo47645P0 == -1 || j12 < jMo47645P0) {
                while (true) {
                    long j13 = this.f56319b;
                    if (j13 < j12) {
                        if (m55602b(interfaceC8845c6) == Long.MIN_VALUE) {
                            return false;
                        }
                        long jM55602b2 = m55602b(interfaceC8845c6);
                        if (jM55602b2 < 0) {
                            return false;
                        }
                        if (jM55602b2 != 0) {
                            int i12 = (int) jM55602b2;
                            interfaceC8845c6.mo47646S0(i12);
                            this.f56319b += i12;
                        }
                    } else if (j13 == j12) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final long m55602b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int i10;
        rq2 rq2Var = this.f56318a;
        int i11 = 0;
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 1);
        int i12 = rq2Var.m55239H()[0] & 255;
        if (i12 == 0) {
            return Long.MIN_VALUE;
        }
        int i13 = 128;
        int i14 = 0;
        while (true) {
            i10 = i14 + 1;
            if ((i12 & i13) != 0) {
                break;
            }
            i13 >>= 1;
            i14 = i10;
        }
        int i15 = i12 & (~i13);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 1, i14);
        while (i11 < i14) {
            i11++;
            i15 = (rq2Var.m55239H()[i11] & 255) + (i15 << 8);
        }
        this.f56319b += i10;
        return i15;
    }
}
