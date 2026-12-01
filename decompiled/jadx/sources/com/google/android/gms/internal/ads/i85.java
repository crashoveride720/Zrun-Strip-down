package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i85 {

    /* JADX INFO: renamed from: e */
    public static volatile int f49787e = 100;

    /* JADX INFO: renamed from: a */
    public int f49788a;

    /* JADX INFO: renamed from: b */
    public int f49789b;

    /* JADX INFO: renamed from: c */
    public final int f49790c = f49787e;

    /* JADX INFO: renamed from: d */
    public Object f49791d;

    public /* synthetic */ i85(byte[] bArr) {
    }

    /* JADX INFO: renamed from: f */
    public static i85 m50646f(InputStream inputStream, int i10) {
        return inputStream == null ? m50647g(x95.f59669a, 0, 0, false) : new h85(inputStream, 4096, null);
    }

    /* JADX INFO: renamed from: g */
    public static i85 m50647g(byte[] bArr, int i10, int i11, boolean z10) {
        f85 f85Var = new f85(bArr, i10, i11, z10, null);
        try {
            f85Var.mo48605a(i11);
            return f85Var;
        } catch (ca5 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo48591A() throws IOException;

    /* JADX INFO: renamed from: B */
    public abstract long mo48592B() throws IOException;

    /* JADX INFO: renamed from: C */
    public abstract int mo48593C() throws IOException;

    /* JADX INFO: renamed from: D */
    public abstract long mo48594D() throws IOException;

    /* JADX INFO: renamed from: E */
    public abstract int mo48595E() throws IOException;

    /* JADX INFO: renamed from: a */
    public abstract int mo48605a(int i10) throws ca5;

    /* JADX INFO: renamed from: b */
    public abstract void mo48606b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract int mo48607c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo48608d() throws IOException;

    /* JADX INFO: renamed from: e */
    public abstract int mo48609e();

    /* JADX INFO: renamed from: h */
    public final void m50648h() throws ca5 {
        if (this.f49788a + this.f49789b < this.f49790c) {
            return;
        }
        q75.m54621a("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    /* JADX INFO: renamed from: i */
    public final void m50649i() throws ca5 {
        if (this.f49789b == 0) {
            mo48611l(0);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m50650j() throws IOException {
        boolean zMo48612m;
        do {
            int iMo48610k = mo48610k();
            if (iMo48610k == 0) {
                return;
            }
            m50648h();
            this.f49789b++;
            zMo48612m = mo48612m(iMo48610k);
            this.f49789b--;
        } while (zMo48612m);
    }

    /* JADX INFO: renamed from: k */
    public abstract int mo48610k() throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract void mo48611l(int i10) throws ca5;

    /* JADX INFO: renamed from: m */
    public abstract boolean mo48612m(int i10) throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract double mo48613n() throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract float mo48614o() throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract long mo48615p() throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract long mo48616q() throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract int mo48617r() throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract long mo48618s() throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract int mo48619t() throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract boolean mo48620u() throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract String mo48621v() throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract String mo48622w() throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract c85 mo48623x() throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract int mo48624y() throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract int mo48625z() throws IOException;
}
