package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.t8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9481t8 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: b */
    public InterfaceC8919e6 f56880b;

    /* JADX INFO: renamed from: c */
    public C8922e9 f56881c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8845c6 f56882d;

    /* JADX INFO: renamed from: e */
    public C9106j7 f56883e;

    /* JADX INFO: renamed from: f */
    public C9335pc f56884f;

    /* JADX INFO: renamed from: h */
    public int f56886h;

    /* JADX INFO: renamed from: i */
    public long f56887i;

    /* JADX INFO: renamed from: j */
    public int f56888j;

    /* JADX INFO: renamed from: a */
    public final rq2 f56879a = new rq2(16);

    /* JADX INFO: renamed from: k */
    public long f56889k = -1;

    /* JADX INFO: renamed from: g */
    public int f56885g = 0;

    /* JADX INFO: renamed from: b */
    private final void m56030b() {
        InterfaceC8919e6 interfaceC8919e6 = this.f56880b;
        interfaceC8919e6.getClass();
        interfaceC8919e6.mo46051w();
        this.f56880b.mo46053z(new C8884d7(-9223372036854775807L, 0L));
        this.f56885g = 4;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
        if (this.f56884f != null) {
            this.f56884f = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        if (j10 != 0) {
            if (this.f56885g == 3) {
                C9335pc c9335pc = this.f56884f;
                c9335pc.getClass();
                c9335pc.mo46837a(j10, j11);
                return;
            }
            return;
        }
        this.f56885g = 0;
        this.f56888j = 0;
        this.f56889k = -1L;
        if (this.f56884f != null) {
            this.f56884f = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        return C9555v8.m56862a(interfaceC8845c6, true);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        while (true) {
            int i10 = this.f56885g;
            if (i10 == 0) {
                if (this.f56888j == 0) {
                    rq2 rq2Var = this.f56879a;
                    if (!interfaceC8845c6.mo47652Z0(rq2Var.m55239H(), 0, 8, true)) {
                        m56030b();
                        return -1;
                    }
                    this.f56888j = 8;
                    rq2Var.m55238G(0);
                    this.f56887i = rq2Var.m55256Y();
                    this.f56886h = rq2Var.m55258b();
                }
                long jM55266j = this.f56887i;
                if (jM55266j == 1) {
                    rq2 rq2Var2 = this.f56879a;
                    interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 8, 8);
                    this.f56888j += 8;
                    jM55266j = rq2Var2.m55266j();
                    this.f56887i = jM55266j;
                }
                if (this.f56886h == 1836086884) {
                    long jMo47644O0 = interfaceC8845c6.mo47644O0();
                    this.f56889k = jMo47644O0;
                    long j10 = this.f56888j;
                    C8922e9 c8922e9 = new C8922e9(0L, jMo47644O0 - j10, -9223372036854775807L, jMo47644O0, jM55266j - j10);
                    this.f56881c = c8922e9;
                    InterfaceC8919e6 interfaceC8919e6 = this.f56880b;
                    interfaceC8919e6.getClass();
                    InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(1024, 4);
                    gt5 gt5Var = new gt5();
                    gt5Var.m50020t0("image/heic");
                    gt5Var.m50016r0(new C9524ue(-9223372036854775807L, c8922e9));
                    interfaceC9293o7Mo46052y.mo47478b(gt5Var.m50013q());
                    this.f56885g = 2;
                } else {
                    this.f56885g = 1;
                }
            } else if (i10 == 1) {
                interfaceC8845c6.mo47654c((int) (this.f56887i - ((long) this.f56888j)));
                this.f56888j = 0;
                this.f56885g = 0;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return -1;
                    }
                    if (this.f56883e == null || interfaceC8845c6 != this.f56882d) {
                        this.f56882d = interfaceC8845c6;
                        this.f56883e = new C9106j7(interfaceC8845c6, this.f56889k);
                    }
                    C9335pc c9335pc = this.f56884f;
                    c9335pc.getClass();
                    int iMo46839d = c9335pc.mo46839d(this.f56883e, c8810b7);
                    if (iMo46839d == 1) {
                        c8810b7.f44327a += this.f56889k;
                    }
                    return iMo46839d;
                }
                if (this.f56884f == null) {
                    this.f56884f = new C9335pc(InterfaceC9709zd.f61001a, 8);
                }
                C9106j7 c9106j7 = new C9106j7(interfaceC8845c6, this.f56889k);
                this.f56883e = c9106j7;
                if (this.f56884f.mo46838c(c9106j7)) {
                    C9335pc c9335pc2 = this.f56884f;
                    long j11 = this.f56889k;
                    InterfaceC8919e6 interfaceC8919e7 = this.f56880b;
                    interfaceC8919e7.getClass();
                    c9335pc2.mo46841f(new C9181l7(j11, interfaceC8919e7));
                    this.f56885g = 3;
                } else {
                    m56030b();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f56880b = interfaceC8919e6;
    }
}
