package p460lh;

import java.util.Formatter;

/* JADX INFO: renamed from: lh.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C15732f {

    /* JADX INFO: renamed from: a */
    public final C15727a f83963a;

    /* JADX INFO: renamed from: b */
    public final C15733g[] f83964b;

    /* JADX INFO: renamed from: c */
    public C15729c f83965c;

    /* JADX INFO: renamed from: d */
    public final int f83966d;

    public C15732f(C15727a c15727a, C15729c c15729c) {
        this.f83963a = c15727a;
        int iM80783a = c15727a.m80783a();
        this.f83966d = iM80783a;
        this.f83965c = c15729c;
        this.f83964b = new C15733g[iM80783a + 2];
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80817b(C15730d c15730d, C15730d c15730d2) {
        if (c15730d2 == null || !c15730d2.m80806g() || c15730d2.m80800a() != c15730d.m80800a()) {
            return false;
        }
        c15730d.m80808i(c15730d2.m80802c());
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static int m80818c(int i10, int i11, C15730d c15730d) {
        if (c15730d == null || c15730d.m80806g()) {
            return i11;
        }
        if (!c15730d.m80807h(i10)) {
            return i11 + 1;
        }
        c15730d.m80808i(i10);
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m80819a(C15733g c15733g) {
        if (c15733g != null) {
            ((C15734h) c15733g).m80840g(this.f83963a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m80820d() {
        int iM80822f = m80822f();
        if (iM80822f == 0) {
            return 0;
        }
        for (int i10 = 1; i10 < this.f83966d + 1; i10++) {
            C15730d[] c15730dArrM80837d = this.f83964b[i10].m80837d();
            for (int i11 = 0; i11 < c15730dArrM80837d.length; i11++) {
                C15730d c15730d = c15730dArrM80837d[i11];
                if (c15730d != null && !c15730d.m80806g()) {
                    m80821e(i10, i11, c15730dArrM80837d);
                }
            }
        }
        return iM80822f;
    }

    /* JADX INFO: renamed from: e */
    public final void m80821e(int i10, int i11, C15730d[] c15730dArr) {
        C15730d c15730d = c15730dArr[i11];
        C15730d[] c15730dArrM80837d = this.f83964b[i10 - 1].m80837d();
        C15733g c15733g = this.f83964b[i10 + 1];
        C15730d[] c15730dArrM80837d2 = c15733g != null ? c15733g.m80837d() : c15730dArrM80837d;
        C15730d[] c15730dArr2 = new C15730d[14];
        c15730dArr2[2] = c15730dArrM80837d[i11];
        c15730dArr2[3] = c15730dArrM80837d2[i11];
        if (i11 > 0) {
            int i12 = i11 - 1;
            c15730dArr2[0] = c15730dArr[i12];
            c15730dArr2[4] = c15730dArrM80837d[i12];
            c15730dArr2[5] = c15730dArrM80837d2[i12];
        }
        if (i11 > 1) {
            int i13 = i11 - 2;
            c15730dArr2[8] = c15730dArr[i13];
            c15730dArr2[10] = c15730dArrM80837d[i13];
            c15730dArr2[11] = c15730dArrM80837d2[i13];
        }
        if (i11 < c15730dArr.length - 1) {
            int i14 = i11 + 1;
            c15730dArr2[1] = c15730dArr[i14];
            c15730dArr2[6] = c15730dArrM80837d[i14];
            c15730dArr2[7] = c15730dArrM80837d2[i14];
        }
        if (i11 < c15730dArr.length - 2) {
            int i15 = i11 + 2;
            c15730dArr2[9] = c15730dArr[i15];
            c15730dArr2[12] = c15730dArrM80837d[i15];
            c15730dArr2[13] = c15730dArrM80837d2[i15];
        }
        for (int i16 = 0; i16 < 14 && !m80817b(c15730d, c15730dArr2[i16]); i16++) {
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m80822f() {
        m80823g();
        return m80824h() + m80825i();
    }

    /* JADX INFO: renamed from: g */
    public final void m80823g() {
        C15733g[] c15733gArr = this.f83964b;
        C15733g c15733g = c15733gArr[0];
        if (c15733g == null || c15733gArr[this.f83966d + 1] == null) {
            return;
        }
        C15730d[] c15730dArrM80837d = c15733g.m80837d();
        C15730d[] c15730dArrM80837d2 = this.f83964b[this.f83966d + 1].m80837d();
        for (int i10 = 0; i10 < c15730dArrM80837d.length; i10++) {
            C15730d c15730d = c15730dArrM80837d[i10];
            if (c15730d != null && c15730dArrM80837d2[i10] != null && c15730d.m80802c() == c15730dArrM80837d2[i10].m80802c()) {
                for (int i11 = 1; i11 <= this.f83966d; i11++) {
                    C15730d c15730d2 = this.f83964b[i11].m80837d()[i10];
                    if (c15730d2 != null) {
                        c15730d2.m80808i(c15730dArrM80837d[i10].m80802c());
                        if (!c15730d2.m80806g()) {
                            this.f83964b[i11].m80837d()[i10] = null;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m80824h() {
        C15733g c15733g = this.f83964b[0];
        if (c15733g == null) {
            return 0;
        }
        C15730d[] c15730dArrM80837d = c15733g.m80837d();
        int i10 = 0;
        for (int i11 = 0; i11 < c15730dArrM80837d.length; i11++) {
            C15730d c15730d = c15730dArrM80837d[i11];
            if (c15730d != null) {
                int iM80802c = c15730d.m80802c();
                int iM80818c = 0;
                for (int i12 = 1; i12 < this.f83966d + 1 && iM80818c < 2; i12++) {
                    C15730d c15730d2 = this.f83964b[i12].m80837d()[i11];
                    if (c15730d2 != null) {
                        iM80818c = m80818c(iM80802c, iM80818c, c15730d2);
                        if (!c15730d2.m80806g()) {
                            i10++;
                        }
                    }
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final int m80825i() {
        C15733g[] c15733gArr = this.f83964b;
        int i10 = this.f83966d;
        if (c15733gArr[i10 + 1] == null) {
            return 0;
        }
        C15730d[] c15730dArrM80837d = c15733gArr[i10 + 1].m80837d();
        int i11 = 0;
        for (int i12 = 0; i12 < c15730dArrM80837d.length; i12++) {
            C15730d c15730d = c15730dArrM80837d[i12];
            if (c15730d != null) {
                int iM80802c = c15730d.m80802c();
                int iM80818c = 0;
                for (int i13 = this.f83966d + 1; i13 > 0 && iM80818c < 2; i13--) {
                    C15730d c15730d2 = this.f83964b[i13].m80837d()[i12];
                    if (c15730d2 != null) {
                        iM80818c = m80818c(iM80802c, iM80818c, c15730d2);
                        if (!c15730d2.m80806g()) {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public int m80826j() {
        return this.f83966d;
    }

    /* JADX INFO: renamed from: k */
    public int m80827k() {
        return this.f83963a.m80784b();
    }

    /* JADX INFO: renamed from: l */
    public int m80828l() {
        return this.f83963a.m80785c();
    }

    /* JADX INFO: renamed from: m */
    public C15729c m80829m() {
        return this.f83965c;
    }

    /* JADX INFO: renamed from: n */
    public C15733g m80830n(int i10) {
        return this.f83964b[i10];
    }

    /* JADX INFO: renamed from: o */
    public C15733g[] m80831o() {
        m80819a(this.f83964b[0]);
        m80819a(this.f83964b[this.f83966d + 1]);
        int i10 = 928;
        while (true) {
            int iM80820d = m80820d();
            if (iM80820d <= 0 || iM80820d >= i10) {
                break;
            }
            i10 = iM80820d;
        }
        return this.f83964b;
    }

    /* JADX INFO: renamed from: p */
    public void m80832p(C15729c c15729c) {
        this.f83965c = c15729c;
    }

    /* JADX INFO: renamed from: q */
    public void m80833q(int i10, C15733g c15733g) {
        this.f83964b[i10] = c15733g;
    }

    public String toString() {
        C15733g[] c15733gArr = this.f83964b;
        C15733g c15733g = c15733gArr[0];
        if (c15733g == null) {
            c15733g = c15733gArr[this.f83966d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i10 = 0; i10 < c15733g.m80837d().length; i10++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i10));
                for (int i11 = 0; i11 < this.f83966d + 2; i11++) {
                    C15733g c15733g2 = this.f83964b[i11];
                    if (c15733g2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C15730d c15730d = c15733g2.m80837d()[i10];
                        if (c15730d == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c15730d.m80802c()), Integer.valueOf(c15730d.m80804e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        formatter.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
