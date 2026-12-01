package p460lh;

import p580qg.C17685t;

/* JADX INFO: renamed from: lh.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C15734h extends C15733g {

    /* JADX INFO: renamed from: c */
    public final boolean f83969c;

    public C15734h(C15729c c15729c, boolean z10) {
        super(c15729c);
        this.f83969c = z10;
    }

    /* JADX INFO: renamed from: g */
    public void m80840g(C15727a c15727a) {
        C15730d[] c15730dArrM80837d = m80837d();
        m80846m();
        m80845l(c15730dArrM80837d, c15727a);
        C15729c c15729cM80834a = m80834a();
        C17685t c17685tM80798h = this.f83969c ? c15729cM80834a.m80798h() : c15729cM80834a.m80799i();
        C17685t c17685tM80792b = this.f83969c ? c15729cM80834a.m80792b() : c15729cM80834a.m80793c();
        int iM80838e = m80838e((int) c17685tM80798h.m86266d());
        int iM80838e2 = m80838e((int) c17685tM80792b.m86266d());
        int iM80802c = -1;
        int i10 = 0;
        int iMax = 1;
        while (iM80838e < iM80838e2) {
            C15730d c15730d = c15730dArrM80837d[iM80838e];
            if (c15730d != null) {
                int iM80802c2 = c15730d.m80802c() - iM80802c;
                if (iM80802c2 == 0) {
                    i10++;
                } else {
                    if (iM80802c2 == 1) {
                        iMax = Math.max(iMax, i10);
                        iM80802c = c15730d.m80802c();
                    } else if (iM80802c2 < 0 || c15730d.m80802c() >= c15727a.m80785c() || iM80802c2 > iM80838e) {
                        c15730dArrM80837d[iM80838e] = null;
                    } else {
                        if (iMax > 2) {
                            iM80802c2 *= iMax - 2;
                        }
                        boolean z10 = iM80802c2 >= iM80838e;
                        for (int i11 = 1; i11 <= iM80802c2 && !z10; i11++) {
                            z10 = c15730dArrM80837d[iM80838e - i11] != null;
                        }
                        if (z10) {
                            c15730dArrM80837d[iM80838e] = null;
                        } else {
                            iM80802c = c15730d.m80802c();
                        }
                    }
                    i10 = 1;
                }
            }
            iM80838e++;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m80841h(C15727a c15727a) {
        C15729c c15729cM80834a = m80834a();
        C17685t c17685tM80798h = this.f83969c ? c15729cM80834a.m80798h() : c15729cM80834a.m80799i();
        C17685t c17685tM80792b = this.f83969c ? c15729cM80834a.m80792b() : c15729cM80834a.m80793c();
        int iM80838e = m80838e((int) c17685tM80792b.m86266d());
        C15730d[] c15730dArrM80837d = m80837d();
        int iM80802c = -1;
        int i10 = 0;
        int iMax = 1;
        for (int iM80838e2 = m80838e((int) c17685tM80798h.m86266d()); iM80838e2 < iM80838e; iM80838e2++) {
            C15730d c15730d = c15730dArrM80837d[iM80838e2];
            if (c15730d != null) {
                c15730d.m80809j();
                int iM80802c2 = c15730d.m80802c() - iM80802c;
                if (iM80802c2 == 0) {
                    i10++;
                } else {
                    if (iM80802c2 == 1) {
                        iMax = Math.max(iMax, i10);
                        iM80802c = c15730d.m80802c();
                    } else if (c15730d.m80802c() >= c15727a.m80785c()) {
                        c15730dArrM80837d[iM80838e2] = null;
                    } else {
                        iM80802c = c15730d.m80802c();
                    }
                    i10 = 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public C15727a m80842i() {
        C15730d[] c15730dArrM80837d = m80837d();
        C15728b c15728b = new C15728b();
        C15728b c15728b2 = new C15728b();
        C15728b c15728b3 = new C15728b();
        C15728b c15728b4 = new C15728b();
        for (C15730d c15730d : c15730dArrM80837d) {
            if (c15730d != null) {
                c15730d.m80809j();
                int iM80804e = c15730d.m80804e() % 30;
                int iM80802c = c15730d.m80802c();
                if (!this.f83969c) {
                    iM80802c += 2;
                }
                int i10 = iM80802c % 3;
                if (i10 == 0) {
                    c15728b2.m80789b((iM80804e * 3) + 1);
                } else if (i10 == 1) {
                    c15728b4.m80789b(iM80804e / 3);
                    c15728b3.m80789b(iM80804e % 3);
                } else if (i10 == 2) {
                    c15728b.m80789b(iM80804e + 1);
                }
            }
        }
        if (c15728b.m80788a().length == 0 || c15728b2.m80788a().length == 0 || c15728b3.m80788a().length == 0 || c15728b4.m80788a().length == 0 || c15728b.m80788a()[0] <= 0 || c15728b2.m80788a()[0] + c15728b3.m80788a()[0] < 3 || c15728b2.m80788a()[0] + c15728b3.m80788a()[0] > 90) {
            return null;
        }
        C15727a c15727a = new C15727a(c15728b.m80788a()[0], c15728b2.m80788a()[0], c15728b3.m80788a()[0], c15728b4.m80788a()[0]);
        m80845l(c15730dArrM80837d, c15727a);
        return c15727a;
    }

    /* JADX INFO: renamed from: j */
    public int[] m80843j() {
        int iM80802c;
        C15727a c15727aM80842i = m80842i();
        if (c15727aM80842i == null) {
            return null;
        }
        m80841h(c15727aM80842i);
        int iM80785c = c15727aM80842i.m80785c();
        int[] iArr = new int[iM80785c];
        for (C15730d c15730d : m80837d()) {
            if (c15730d != null && (iM80802c = c15730d.m80802c()) < iM80785c) {
                iArr[iM80802c] = iArr[iM80802c] + 1;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: k */
    public boolean m80844k() {
        return this.f83969c;
    }

    /* JADX INFO: renamed from: l */
    public final void m80845l(C15730d[] c15730dArr, C15727a c15727a) {
        for (int i10 = 0; i10 < c15730dArr.length; i10++) {
            C15730d c15730d = c15730dArr[i10];
            if (c15730d != null) {
                int iM80804e = c15730d.m80804e() % 30;
                int iM80802c = c15730d.m80802c();
                if (iM80802c > c15727a.m80785c()) {
                    c15730dArr[i10] = null;
                } else {
                    if (!this.f83969c) {
                        iM80802c += 2;
                    }
                    int i11 = iM80802c % 3;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 == 2 && iM80804e + 1 != c15727a.m80783a()) {
                                c15730dArr[i10] = null;
                            }
                        } else if (iM80804e / 3 != c15727a.m80784b() || iM80804e % 3 != c15727a.m80786d()) {
                            c15730dArr[i10] = null;
                        }
                    } else if ((iM80804e * 3) + 1 != c15727a.m80787e()) {
                        c15730dArr[i10] = null;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m80846m() {
        for (C15730d c15730d : m80837d()) {
            if (c15730d != null) {
                c15730d.m80809j();
            }
        }
    }

    @Override // p460lh.C15733g
    public String toString() {
        return "IsLeft: " + this.f83969c + '\n' + super.toString();
    }
}
