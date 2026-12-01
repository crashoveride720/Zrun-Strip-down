package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jd */
/* JADX INFO: loaded from: classes4.dex */
public final class C9112jd {

    /* JADX INFO: renamed from: a */
    public int f50718a;

    /* JADX INFO: renamed from: b */
    public long f50719b;

    /* JADX INFO: renamed from: c */
    public int f50720c;

    /* JADX INFO: renamed from: d */
    public int f50721d;

    /* JADX INFO: renamed from: e */
    public int f50722e;

    /* JADX INFO: renamed from: f */
    public final int[] f50723f = new int[255];

    /* JADX INFO: renamed from: g */
    public final rq2 f50724g = new rq2(255);

    /* JADX INFO: renamed from: a */
    public final void m51260a() {
        this.f50718a = 0;
        this.f50719b = 0L;
        this.f50720c = 0;
        this.f50721d = 0;
        this.f50722e = 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m51261b(InterfaceC8845c6 interfaceC8845c6, long j10) throws IOException {
        g64.m49630a(interfaceC8845c6.mo47644O0() == interfaceC8845c6.mo47643M0());
        rq2 rq2Var = this.f50724g;
        rq2Var.m55279z(4);
        while (true) {
            if ((j10 != -1 && interfaceC8845c6.mo47644O0() + 4 >= j10) || !C8957f6.m49066e(interfaceC8845c6, rq2Var.m55239H(), 0, 4, true)) {
                break;
            }
            rq2Var.m55238G(0);
            if (rq2Var.m55256Y() == 1332176723) {
                interfaceC8845c6.mo47642K0();
                return true;
            }
            interfaceC8845c6.mo47654c(1);
        }
        do {
            if (j10 != -1 && interfaceC8845c6.mo47644O0() >= j10) {
                break;
            }
        } while (interfaceC8845c6.mo47647T0(1) != -1);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m51262c(InterfaceC8845c6 interfaceC8845c6, boolean z10) throws IOException {
        m51260a();
        rq2 rq2Var = this.f50724g;
        rq2Var.m55279z(27);
        if (C8957f6.m49066e(interfaceC8845c6, rq2Var.m55239H(), 0, 27, z10) && rq2Var.m55256Y() == 1332176723) {
            if (rq2Var.m55249R() != 0) {
                if (z10) {
                    return false;
                }
                throw C8896dj.m48238c("unsupported bit stream revision");
            }
            this.f50718a = rq2Var.m55249R();
            this.f50719b = rq2Var.m55261e();
            rq2Var.m55257a();
            rq2Var.m55257a();
            rq2Var.m55257a();
            int iM55249R = rq2Var.m55249R();
            this.f50720c = iM55249R;
            this.f50721d = iM55249R + 27;
            rq2Var.m55279z(iM55249R);
            if (C8957f6.m49066e(interfaceC8845c6, rq2Var.m55239H(), 0, this.f50720c, z10)) {
                for (int i10 = 0; i10 < this.f50720c; i10++) {
                    int[] iArr = this.f50723f;
                    int iM55249R2 = rq2Var.m55249R();
                    iArr[i10] = iM55249R2;
                    this.f50722e += iM55249R2;
                }
                return true;
            }
        }
        return false;
    }
}
