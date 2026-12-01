package com.google.android.gms.internal.ads;

import java.io.IOException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o85 extends t75 {

    /* JADX INFO: renamed from: a */
    public Object f53732a;

    public /* synthetic */ o85(byte[] bArr) {
    }

    /* JADX INFO: renamed from: b */
    public static int m53759b(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m53760c(ra5 ra5Var) {
        int iMo52207g = ra5Var.mo52207g();
        return ((352 - (Integer.numberOfLeadingZeros(iMo52207g) * 9)) >>> 6) + iMo52207g;
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo51711A();

    /* JADX INFO: renamed from: d */
    public final void m53761d() {
        if (mo51711A() > 0) {
            C18248r0.m88772a("Did not write as much data as expected.");
        } else {
            if (mo51711A() >= 0) {
                return;
            }
            C18248r0.m88772a("Wrote more data than expected.");
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo51714e(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: f */
    public abstract void mo51715f(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: g */
    public abstract void mo51716g(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: h */
    public abstract void mo51717h(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: i */
    public abstract void mo51718i(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract void mo51719j(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: k */
    public abstract void mo51720k(int i10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract void mo51721l(int i10, String str) throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract void mo51722m(int i10, c85 c85Var) throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract void mo51723n(c85 c85Var) throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract void mo51724o(byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract void mo51725p(int i10, ra5 ra5Var) throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract void mo51726q(int i10, c85 c85Var) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo51727r(ra5 ra5Var) throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract void mo51728s(byte b10) throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract void mo51729t(int i10) throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract void mo51730u(int i10) throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract void mo51731v(int i10) throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract void mo51732w(long j10) throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract void mo51733x(long j10) throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract void mo51734y(String str) throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract void mo51735z() throws IOException;

    public o85() {
        throw null;
    }
}
