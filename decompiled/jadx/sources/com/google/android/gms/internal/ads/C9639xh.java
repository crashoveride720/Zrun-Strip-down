package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9639xh implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final int f59721a;

    /* JADX INFO: renamed from: b */
    public final List f59722b;

    /* JADX INFO: renamed from: c */
    public final rq2 f59723c = new rq2(new byte[9400], 0);

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f59724d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8821bi f59725e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9709zd f59726f;

    /* JADX INFO: renamed from: g */
    public final SparseArray f59727g;

    /* JADX INFO: renamed from: h */
    public final SparseBooleanArray f59728h;

    /* JADX INFO: renamed from: i */
    public final SparseBooleanArray f59729i;

    /* JADX INFO: renamed from: j */
    public final C9490th f59730j;

    /* JADX INFO: renamed from: k */
    public C9452sh f59731k;

    /* JADX INFO: renamed from: l */
    public InterfaceC8919e6 f59732l;

    /* JADX INFO: renamed from: m */
    public int f59733m;

    /* JADX INFO: renamed from: n */
    public boolean f59734n;

    /* JADX INFO: renamed from: o */
    public boolean f59735o;

    /* JADX INFO: renamed from: p */
    public boolean f59736p;

    /* JADX INFO: renamed from: q */
    public int f59737q;

    /* JADX INFO: renamed from: r */
    public int f59738r;

    static {
        int i10 = C9602wh.f59086a;
    }

    public C9639xh(int i10, int i11, InterfaceC9709zd interfaceC9709zd, k63 k63Var, InterfaceC8821bi interfaceC8821bi, int i12) {
        this.f59725e = interfaceC8821bi;
        this.f59721a = i11;
        this.f59726f = interfaceC9709zd;
        this.f59722b = Collections.singletonList(k63Var);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f59728h = sparseBooleanArray;
        this.f59729i = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f59727g = sparseArray;
        this.f59724d = new SparseIntArray();
        this.f59730j = new C9490th(112800);
        this.f59732l = InterfaceC8919e6.f46772l1;
        this.f59738r = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArrayMo46998k = interfaceC8821bi.mo46998k();
        int size = sparseArrayMo46998k.size();
        int i13 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f59727g;
            if (i13 >= size) {
                sparseArray2.put(0, new C9303oh(new C9527uh(this)));
                return;
            } else {
                sparseArray2.put(sparseArrayMo46998k.keyAt(i13), (InterfaceC8895di) sparseArrayMo46998k.valueAt(i13));
                i13++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        C9452sh c9452sh;
        List list = this.f59722b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            k63 k63Var = (k63) list.get(i10);
            if (k63Var.m51671c() != -9223372036854775807L) {
                long jM51669a = k63Var.m51669a();
                if (jM51669a != -9223372036854775807L && jM51669a != 0 && jM51669a != j11) {
                    k63Var.m51672d(j11);
                }
            } else {
                k63Var.m51672d(j11);
            }
        }
        if (j11 != 0 && (c9452sh = this.f59731k) != null) {
            c9452sh.m53272b(j11);
        }
        this.f59723c.m55279z(0);
        this.f59724d.clear();
        int i11 = 0;
        while (true) {
            SparseArray sparseArray = this.f59727g;
            if (i11 >= sparseArray.size()) {
                this.f59737q = 0;
                return;
            } else {
                ((InterfaceC8895di) sparseArray.valueAt(i11)).mo48232p();
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List m57850b() {
        return this.f59722b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        byte[] bArrM55239H = this.f59723c.m55239H();
        interfaceC8845c6.mo47651Y0(bArrM55239H, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    interfaceC8845c6.mo47654c(i10);
                    return true;
                }
                if (bArrM55239H[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        long j10;
        long jMo47645P0 = interfaceC8845c6.mo47645P0();
        long j11 = -1;
        if (this.f59734n) {
            if (jMo47645P0 != -1) {
                C9490th c9490th = this.f59730j;
                if (!c9490th.m56135a()) {
                    return c9490th.m56136b(interfaceC8845c6, c8810b7, this.f59738r);
                }
            }
            if (this.f59735o) {
                j10 = 0;
            } else {
                this.f59735o = true;
                C9490th c9490th2 = this.f59730j;
                if (c9490th2.m56137c() != -9223372036854775807L) {
                    j10 = 0;
                    C9452sh c9452sh = new C9452sh(c9490th2.m56138d(), c9490th2.m56137c(), jMo47645P0, this.f59738r, 112800);
                    this.f59731k = c9452sh;
                    this.f59732l.mo46053z(c9452sh.m53271a());
                } else {
                    j10 = 0;
                    this.f59732l.mo46053z(new C8884d7(c9490th2.m56137c(), 0L));
                }
            }
            if (this.f59736p) {
                this.f59736p = false;
                mo46837a(j10, j10);
                if (interfaceC8845c6.mo47644O0() != j10) {
                    c8810b7.f44327a = j10;
                    return 1;
                }
            }
            C9452sh c9452sh2 = this.f59731k;
            if (c9452sh2 != null && c9452sh2.m53273c()) {
                return c9452sh2.m53274d(interfaceC8845c6, c8810b7);
            }
        } else {
            j11 = -1;
        }
        rq2 rq2Var = this.f59723c;
        byte[] bArrM55239H = rq2Var.m55239H();
        if (9400 - rq2Var.m55237F() < 188) {
            int iM55234C = rq2Var.m55234C();
            if (iM55234C > 0) {
                System.arraycopy(bArrM55239H, rq2Var.m55237F(), bArrM55239H, 0, iM55234C);
            }
            rq2Var.m55232A(bArrM55239H, iM55234C);
        }
        while (rq2Var.m55234C() < 188) {
            int iM55235D = rq2Var.m55235D();
            int iMo46821U0 = interfaceC8845c6.mo46821U0(bArrM55239H, iM55235D, 9400 - iM55235D);
            if (iMo46821U0 == -1) {
                int i10 = 0;
                while (true) {
                    SparseArray sparseArray = this.f59727g;
                    if (i10 >= sparseArray.size()) {
                        return -1;
                    }
                    InterfaceC8895di interfaceC8895di = (InterfaceC8895di) sparseArray.valueAt(i10);
                    if (interfaceC8895di instanceof C9006gh) {
                        C9006gh c9006gh = (C9006gh) interfaceC8895di;
                        if (c9006gh.m49722c(false)) {
                            c9006gh.mo48230a(new rq2(), 1);
                        }
                    }
                    i10++;
                }
            } else {
                rq2Var.m55236E(iM55235D + iMo46821U0);
            }
        }
        int iM55237F = rq2Var.m55237F();
        int iM55235D2 = rq2Var.m55235D();
        int iM48733a = C8931ei.m48733a(rq2Var.m55239H(), iM55237F, iM55235D2);
        rq2Var.m55238G(iM48733a);
        int i11 = iM48733a + 188;
        if (i11 > iM55235D2) {
            this.f59737q += iM48733a - iM55237F;
        } else {
            this.f59737q = 0;
        }
        int iM55235D3 = rq2Var.m55235D();
        if (i11 > iM55235D3) {
            return 0;
        }
        int iM55258b = rq2Var.m55258b();
        if ((8388608 & iM55258b) != 0) {
            rq2Var.m55238G(i11);
            return 0;
        }
        int i12 = (4194304 & iM55258b) != 0 ? 1 : 0;
        int i13 = iM55258b & 32;
        int i14 = (iM55258b >> 8) & 8191;
        InterfaceC8895di interfaceC8895di2 = (iM55258b & 16) != 0 ? (InterfaceC8895di) this.f59727g.get(i14) : null;
        if (interfaceC8895di2 == null) {
            rq2Var.m55238G(i11);
            return 0;
        }
        int i15 = iM55258b & 15;
        SparseIntArray sparseIntArray = this.f59724d;
        int i16 = sparseIntArray.get(i14, i15 - 1);
        sparseIntArray.put(i14, i15);
        if (i16 == i15) {
            rq2Var.m55238G(i11);
            return 0;
        }
        if (i15 != ((i16 + 1) & 15)) {
            interfaceC8895di2.mo48232p();
        }
        if (i13 != 0) {
            int iM55249R = rq2Var.m55249R();
            i12 |= (rq2Var.m55249R() & 64) != 0 ? 2 : 0;
            rq2Var.m55241J(iM55249R - 1);
        }
        boolean z10 = this.f59734n;
        if (z10 || !this.f59729i.get(i14, false)) {
            rq2Var.m55236E(i11);
            interfaceC8895di2.mo48230a(rq2Var, i12);
            rq2Var.m55236E(iM55235D3);
        }
        if (!z10 && this.f59734n && jMo47645P0 != j11) {
            this.f59736p = true;
        }
        rq2Var.m55238G(i11);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        if (this.f59721a == 0) {
            interfaceC8919e6 = new C8853ce(interfaceC8919e6, this.f59726f);
        }
        this.f59732l = interfaceC8919e6;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC8821bi m57851g() {
        return this.f59725e;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ SparseArray m57852h() {
        return this.f59727g;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ SparseBooleanArray m57853i() {
        return this.f59728h;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ SparseBooleanArray m57854j() {
        return this.f59729i;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC8919e6 m57855k() {
        return this.f59732l;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int m57856l() {
        return this.f59733m;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m57857m(int i10) {
        this.f59733m = i10;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m57858n(boolean z10) {
        this.f59734n = true;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m57859o(int i10) {
        this.f59738r = i10;
    }
}
