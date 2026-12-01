package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9151kf implements InterfaceC8817be {

    /* JADX INFO: renamed from: e */
    public static final C9448sd f51357e = new C9448sd(m94.m52735r(), -9223372036854775807L, -9223372036854775807L);

    /* JADX INFO: renamed from: a */
    public final rq2 f51358a = new rq2();

    /* JADX INFO: renamed from: b */
    public final rq2 f51359b = new rq2();

    /* JADX INFO: renamed from: c */
    public final C9114jf f51360c;

    /* JADX INFO: renamed from: d */
    public Inflater f51361d;

    public C9151kf(List list) {
        C9114jf c9114jf = new C9114jf();
        this.f51360c = c9114jf;
        c9114jf.m51297a(new String((byte[]) list.get(0), StandardCharsets.UTF_8));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        C9448sd c9448sd;
        rq2 rq2Var = this.f51358a;
        rq2Var.m55232A(bArr, i11 + i10);
        rq2Var.m55238G(i10);
        if (this.f51361d == null) {
            this.f51361d = new Inflater();
        }
        rq2 rq2Var2 = this.f51359b;
        if (m93.m52722q(rq2Var, rq2Var2, this.f51361d)) {
            rq2Var.m55232A(rq2Var2.m55239H(), rq2Var2.m55235D());
        }
        C9114jf c9114jf = this.f51360c;
        c9114jf.m51299c();
        int iM55234C = rq2Var.m55234C();
        if (iM55234C < 2 || rq2Var.m55250S() != iM55234C) {
            c9448sd = f51357e;
        } else {
            c9114jf.m51300d(rq2Var);
            long jM51302f = c9114jf.m51302f();
            g81 g81VarM51298b = c9114jf.m51298b(rq2Var);
            long jM51302f2 = -9223372036854775807L;
            if (jM51302f != -9223372036854775807L) {
                if (c9114jf.m51301e() != -9223372036854775807L) {
                    if (c9114jf.m51302f() > c9114jf.m51301e()) {
                        jM51302f2 = c9114jf.m51302f() - c9114jf.m51301e();
                    } else {
                        jM51302f2 = c9114jf.m51302f();
                    }
                } else {
                    jM51302f2 = c9114jf.m51302f();
                }
            }
            c9448sd = new C9448sd(g81VarM51298b != null ? m94.m52736s(g81VarM51298b) : m94.m52735r(), c9114jf.m51301e(), jM51302f2);
        }
        ev1Var.mo48188a(c9448sd);
    }
}
