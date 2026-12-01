package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class gb5 extends c85 {

    /* JADX INFO: renamed from: h */
    public static final int[] f48256h = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: c */
    public final int f48257c;

    /* JADX INFO: renamed from: d */
    public final c85 f48258d;

    /* JADX INFO: renamed from: e */
    public final c85 f48259e;

    /* JADX INFO: renamed from: f */
    public final int f48260f;

    /* JADX INFO: renamed from: g */
    public final int f48261g;

    public gb5(c85 c85Var, c85 c85Var2) {
        this.f48258d = c85Var;
        this.f48259e = c85Var2;
        int iMo46096o = c85Var.mo46096o();
        this.f48260f = iMo46096o;
        this.f48257c = iMo46096o + c85Var2.mo46096o();
        this.f48261g = Math.max(c85Var.mo47690A(), c85Var2.mo47690A()) + 1;
    }

    /* JADX INFO: renamed from: N */
    public static c85 m49682N(c85 c85Var, c85 c85Var2) {
        int iMo46096o = c85Var.mo46096o();
        int iMo46096o2 = c85Var2.mo46096o();
        byte[] bArr = new byte[iMo46096o + iMo46096o2];
        c85Var.m47694L(bArr, 0, 0, iMo46096o);
        c85Var2.m47694L(bArr, 0, iMo46096o, iMo46096o2);
        return c85.m47682H(bArr);
    }

    /* JADX INFO: renamed from: O */
    public static c85 m49683O(c85 c85Var, c85 c85Var2) {
        if (c85Var2.mo46096o() == 0) {
            return c85Var;
        }
        if (c85Var.mo46096o() == 0) {
            return c85Var2;
        }
        int iMo46096o = c85Var.mo46096o() + c85Var2.mo46096o();
        if (iMo46096o < 128) {
            return m49682N(c85Var, c85Var2);
        }
        if (c85Var instanceof gb5) {
            gb5 gb5Var = (gb5) c85Var;
            c85 c85Var3 = gb5Var.f48259e;
            if (c85Var3.mo46096o() + c85Var2.mo46096o() < 128) {
                return new gb5(gb5Var.f48258d, m49682N(c85Var3, c85Var2));
            }
            c85 c85Var4 = gb5Var.f48258d;
            if (c85Var4.mo47690A() > c85Var3.mo47690A() && gb5Var.f48261g > c85Var2.mo47690A()) {
                return new gb5(c85Var4, new gb5(c85Var3, c85Var2));
            }
        }
        return iMo46096o >= m49684P(Math.max(c85Var.mo47690A(), c85Var2.mo47690A()) + 1) ? new gb5(c85Var, c85Var2) : eb5.m48646a(c85Var, c85Var2, new ArrayDeque());
    }

    /* JADX INFO: renamed from: P */
    public static int m49684P(int i10) {
        int[] iArr = f48256h;
        int length = iArr.length;
        if (i10 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: A */
    public final int mo47690A() {
        return this.f48261g;
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: C */
    public final boolean mo47691C() {
        return this.f48257c >= m49684P(this.f48261g);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: D */
    public final x75 iterator() {
        return new db5(this);
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ c85 m49685M() {
        return this.f48259e;
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ c85 m49686Q() {
        return this.f48258d;
    }

    @Override // com.google.android.gms.internal.ads.c85, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new db5(this);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: m */
    public final byte mo46095m(int i10) {
        int i11 = this.f48260f;
        return i10 < i11 ? this.f48258d.mo46095m(i10) : this.f48259e.mo46095m(i10 - i11);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: o */
    public final int mo46096o() {
        return this.f48257c;
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: q */
    public final c85 mo46097q(int i10, int i11) {
        return mo46098r(i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: r */
    public final c85 mo46098r(int i10, int i11) {
        int i12 = this.f48257c;
        int iM47687i = c85.m47687i(i10, i11, i12);
        if (iM47687i == 0) {
            return c85.f45180b;
        }
        if (iM47687i == i12) {
            return this;
        }
        int i13 = this.f48260f;
        if (i11 <= i13) {
            return this.f48258d.mo46097q(i10, i11);
        }
        int i14 = i11 - i13;
        if (i10 >= i13) {
            return this.f48259e.mo46097q(i10 - i13, i14);
        }
        c85 c85Var = this.f48258d;
        return new gb5(c85Var.mo46097q(i10, c85Var.mo46096o()), this.f48259e.mo46097q(0, i14));
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: s */
    public final void mo46099s(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f48260f;
        if (i13 <= i14) {
            this.f48258d.mo46099s(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f48259e.mo46099s(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f48258d.mo46099s(bArr, i10, i11, i15);
            this.f48259e.mo46099s(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: u */
    public final void mo46101u(t75 t75Var) throws IOException {
        this.f48258d.mo46101u(t75Var);
        this.f48259e.mo46101u(t75Var);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: v */
    public final String mo46102v(Charset charset) {
        return new String(m47695e(), charset);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: w */
    public final boolean mo46103w(c85 c85Var) {
        byte[] bArr = null;
        fb5 fb5Var = new fb5(this, bArr);
        z75 z75VarM49167a = fb5Var.next();
        fb5 fb5Var2 = new fb5(c85Var, bArr);
        z75 z75VarM49167a2 = fb5Var2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iMo46096o = z75VarM49167a.mo46096o() - i10;
            int iMo46096o2 = z75VarM49167a2.mo46096o() - i11;
            int iMin = Math.min(iMo46096o, iMo46096o2);
            if (!(i10 == 0 ? z75VarM49167a.mo46093M(z75VarM49167a2, i11, iMin) : z75VarM49167a2.mo46093M(z75VarM49167a, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f48257c;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                C11759a0.m64510a();
                return false;
            }
            if (iMin == iMo46096o) {
                i10 = 0;
                z75VarM49167a = fb5Var.next();
            } else {
                i10 += iMin;
                z75VarM49167a = z75VarM49167a;
            }
            if (iMin == iMo46096o2) {
                z75VarM49167a2 = fb5Var2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: y */
    public final int mo46104y(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f48260f;
        if (i13 <= i14) {
            return this.f48258d.mo46104y(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f48259e.mo46104y(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f48259e.mo46104y(this.f48258d.mo46104y(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: z */
    public final i85 mo46105z() {
        ArrayList arrayList = new ArrayList();
        fb5 fb5Var = new fb5(this, null);
        while (fb5Var.hasNext()) {
            arrayList.add(fb5Var.next().mo46100t());
        }
        int i10 = i85.f49787e;
        return i85.m50646f(new da5(arrayList), 4096);
    }

    public /* synthetic */ gb5(c85 c85Var, c85 c85Var2, byte[] bArr) {
        this(c85Var, c85Var2);
    }
}
