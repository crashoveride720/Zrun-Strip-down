package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.z7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9703z7 implements InterfaceC9517u7 {

    /* JADX INFO: renamed from: a */
    public final int f60845a;

    /* JADX INFO: renamed from: b */
    public final int f60846b;

    /* JADX INFO: renamed from: c */
    public final int f60847c;

    /* JADX INFO: renamed from: d */
    public final int f60848d;

    /* JADX INFO: renamed from: e */
    public final int f60849e;

    /* JADX INFO: renamed from: f */
    public final int f60850f;

    public C9703z7(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f60845a = i10;
        this.f60846b = i12;
        this.f60847c = i13;
        this.f60848d = i14;
        this.f60849e = i15;
        this.f60850f = i16;
    }

    /* JADX INFO: renamed from: a */
    public static C9703z7 m58550a(rq2 rq2Var) {
        int iM55259c = rq2Var.m55259c();
        rq2Var.m55241J(12);
        int iM55259c2 = rq2Var.m55259c();
        int iM55259c3 = rq2Var.m55259c();
        int iM55259c4 = rq2Var.m55259c();
        rq2Var.m55241J(4);
        int iM55259c5 = rq2Var.m55259c();
        int iM55259c6 = rq2Var.m55259c();
        rq2Var.m55241J(4);
        return new C9703z7(iM55259c, iM55259c2, iM55259c3, iM55259c4, iM55259c5, iM55259c6, rq2Var.m55259c());
    }

    /* JADX INFO: renamed from: b */
    public final int m58551b() {
        int i10 = this.f60845a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        t82.m56035c("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i10))));
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final long m58552c() {
        return m93.m52702W(this.f60848d, ((long) this.f60846b) * 1000000, this.f60847c, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9517u7
    /* JADX INFO: renamed from: k */
    public final int mo46865k() {
        return 1752331379;
    }
}
