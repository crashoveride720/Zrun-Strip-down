package p460lh;

import java.util.Formatter;

/* JADX INFO: renamed from: lh.g */
/* JADX INFO: loaded from: classes4.dex */
public class C15733g {

    /* JADX INFO: renamed from: a */
    public final C15729c f83967a;

    /* JADX INFO: renamed from: b */
    public final C15730d[] f83968b;

    public C15733g(C15729c c15729c) {
        this.f83967a = new C15729c(c15729c);
        this.f83968b = new C15730d[(c15729c.m80795e() - c15729c.m80797g()) + 1];
    }

    /* JADX INFO: renamed from: a */
    public final C15729c m80834a() {
        return this.f83967a;
    }

    /* JADX INFO: renamed from: b */
    public final C15730d m80835b(int i10) {
        return this.f83968b[m80838e(i10)];
    }

    /* JADX INFO: renamed from: c */
    public final C15730d m80836c(int i10) {
        C15730d c15730d;
        C15730d c15730d2;
        C15730d c15730dM80835b = m80835b(i10);
        if (c15730dM80835b != null) {
            return c15730dM80835b;
        }
        for (int i11 = 1; i11 < 5; i11++) {
            int iM80838e = m80838e(i10) - i11;
            if (iM80838e >= 0 && (c15730d2 = this.f83968b[iM80838e]) != null) {
                return c15730d2;
            }
            int iM80838e2 = m80838e(i10) + i11;
            C15730d[] c15730dArr = this.f83968b;
            if (iM80838e2 < c15730dArr.length && (c15730d = c15730dArr[iM80838e2]) != null) {
                return c15730d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final C15730d[] m80837d() {
        return this.f83968b;
    }

    /* JADX INFO: renamed from: e */
    public final int m80838e(int i10) {
        return i10 - this.f83967a.m80797g();
    }

    /* JADX INFO: renamed from: f */
    public final void m80839f(int i10, C15730d c15730d) {
        this.f83968b[m80838e(i10)] = c15730d;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i10 = 0;
            for (C15730d c15730d : this.f83968b) {
                if (c15730d == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i10));
                    i10++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i10), Integer.valueOf(c15730d.m80802c()), Integer.valueOf(c15730d.m80804e()));
                    i10++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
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
}
