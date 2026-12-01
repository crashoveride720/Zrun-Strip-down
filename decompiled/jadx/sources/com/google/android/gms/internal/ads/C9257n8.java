package com.google.android.gms.internal.ads;

import androidx.recyclerview.widget.C1167l;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.n8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9257n8 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: f */
    public InterfaceC8919e6 f53174f;

    /* JADX INFO: renamed from: h */
    public boolean f53176h;

    /* JADX INFO: renamed from: i */
    public long f53177i;

    /* JADX INFO: renamed from: j */
    public int f53178j;

    /* JADX INFO: renamed from: k */
    public int f53179k;

    /* JADX INFO: renamed from: l */
    public int f53180l;

    /* JADX INFO: renamed from: m */
    public long f53181m;

    /* JADX INFO: renamed from: n */
    public boolean f53182n;

    /* JADX INFO: renamed from: o */
    public C9182l8 f53183o;

    /* JADX INFO: renamed from: p */
    public C9443s8 f53184p;

    /* JADX INFO: renamed from: a */
    public final rq2 f53169a = new rq2(4);

    /* JADX INFO: renamed from: b */
    public final rq2 f53170b = new rq2(9);

    /* JADX INFO: renamed from: c */
    public final rq2 f53171c = new rq2(11);

    /* JADX INFO: renamed from: d */
    public final rq2 f53172d = new rq2();

    /* JADX INFO: renamed from: e */
    public final C9331p8 f53173e = new C9331p8();

    /* JADX INFO: renamed from: g */
    public int f53175g = 1;

    static {
        int i10 = C9219m8.f52484a;
    }

    /* JADX INFO: renamed from: g */
    private final void m53308g() {
        if (this.f53182n) {
            return;
        }
        this.f53174f.mo46053z(new C8884d7(-9223372036854775807L, 0L));
        this.f53182n = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        if (j10 == 0) {
            this.f53175g = 1;
            this.f53176h = false;
        } else {
            this.f53175g = 3;
        }
        this.f53178j = 0;
    }

    /* JADX INFO: renamed from: b */
    public final rq2 m53309b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = this.f53172d;
        if (this.f53180l > rq2Var.m55240I()) {
            int iM55240I = rq2Var.m55240I();
            rq2Var.m55232A(new byte[Math.max(iM55240I + iM55240I, this.f53180l)], 0);
        } else {
            rq2Var.m55238G(0);
        }
        rq2Var.m55236E(this.f53180l);
        interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, this.f53180l);
        return rq2Var;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = this.f53169a;
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 3);
        rq2Var.m55238G(0);
        if (rq2Var.m55254W() != 4607062) {
            return false;
        }
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 2);
        rq2Var.m55238G(0);
        if ((rq2Var.m55250S() & C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        rq2Var.m55238G(0);
        int iM55258b = rq2Var.m55258b();
        interfaceC8845c6.mo47642K0();
        interfaceC8845c6.mo47646S0(iM55258b);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        rq2Var.m55238G(0);
        return rq2Var.m55258b() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0009 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        long j10;
        boolean zM55001c;
        boolean z10;
        long j11;
        this.f53174f.getClass();
        while (true) {
            int i10 = this.f53175g;
            int i11 = 8;
            if (i10 == 1) {
                rq2 rq2Var = this.f53170b;
                if (!interfaceC8845c6.mo47652Z0(rq2Var.m55239H(), 0, 9, true)) {
                    return -1;
                }
                rq2Var.m55238G(0);
                rq2Var.m55241J(4);
                int iM55249R = rq2Var.m55249R();
                int i12 = iM55249R & 4;
                int i13 = iM55249R & 1;
                if (i12 != 0 && this.f53183o == null) {
                    this.f53183o = new C9182l8(this.f53174f.mo46052y(8, 1));
                }
                if (i13 != 0 && this.f53184p == null) {
                    this.f53184p = new C9443s8(this.f53174f.mo46052y(9, 2));
                }
                this.f53174f.mo46051w();
                this.f53178j = rq2Var.m55258b() - 5;
                this.f53175g = 2;
            } else if (i10 == 2) {
                interfaceC8845c6.mo47654c(this.f53178j);
                this.f53178j = 0;
                this.f53175g = 3;
            } else if (i10 == 3) {
                rq2 rq2Var2 = this.f53171c;
                if (!interfaceC8845c6.mo47652Z0(rq2Var2.m55239H(), 0, 11, true)) {
                    return -1;
                }
                rq2Var2.m55238G(0);
                this.f53179k = rq2Var2.m55249R();
                this.f53180l = rq2Var2.m55254W();
                this.f53181m = rq2Var2.m55254W();
                this.f53181m = (((long) (rq2Var2.m55249R() << 24)) | this.f53181m) * 1000;
                rq2Var2.m55241J(3);
                this.f53175g = 4;
            } else {
                if (i10 != 4) {
                    C11759a0.m64510a();
                    return 0;
                }
                if (this.f53176h) {
                    j10 = this.f53177i + this.f53181m;
                } else {
                    j10 = this.f53173e.m54138d() == -9223372036854775807L ? 0L : this.f53181m;
                }
                int i14 = this.f53179k;
                if (i14 == 8) {
                    if (this.f53183o != null) {
                        m53308g();
                        zM55001c = this.f53183o.m55001c(m53309b(interfaceC8845c6), j10);
                    }
                    z10 = true;
                    if (!this.f53176h && zM55001c) {
                        this.f53176h = true;
                        if (this.f53173e.m54138d() == -9223372036854775807L) {
                            j11 = -this.f53181m;
                        } else {
                            j11 = 0;
                        }
                        this.f53177i = j11;
                    }
                    this.f53178j = 4;
                    this.f53175g = 2;
                    if (z10) {
                        return 0;
                    }
                } else {
                    i11 = i14;
                }
                if (i11 == 9) {
                    if (this.f53184p != null) {
                        m53308g();
                        zM55001c = this.f53184p.m55001c(m53309b(interfaceC8845c6), j10);
                        z10 = true;
                    } else {
                        interfaceC8845c6.mo47654c(this.f53180l);
                        zM55001c = false;
                        z10 = false;
                    }
                } else if (i11 != 18 || this.f53182n) {
                    interfaceC8845c6.mo47654c(this.f53180l);
                    zM55001c = false;
                    z10 = false;
                } else {
                    C9331p8 c9331p8 = this.f53173e;
                    zM55001c = c9331p8.m55001c(m53309b(interfaceC8845c6), j10);
                    long jM54138d = c9331p8.m54138d();
                    if (jM54138d != -9223372036854775807L) {
                        this.f53174f.mo46053z(new C9628x6(c9331p8.m54140f(), c9331p8.m54139e(), jM54138d));
                        this.f53182n = true;
                    }
                    z10 = true;
                }
                if (!this.f53176h) {
                    this.f53176h = true;
                    if (this.f53173e.m54138d() == -9223372036854775807L) {
                        j11 = -this.f53181m;
                    } else {
                        j11 = 0;
                    }
                    this.f53177i = j11;
                }
                this.f53178j = 4;
                this.f53175g = 2;
                if (z10) {
                    return 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f53174f = interfaceC8919e6;
    }
}
