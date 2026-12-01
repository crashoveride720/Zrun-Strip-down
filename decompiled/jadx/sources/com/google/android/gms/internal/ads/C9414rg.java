package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9414rg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: l */
    public static final float[] f55600l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final C9007gi f55601a;

    /* JADX INFO: renamed from: f */
    public C9377qg f55606f;

    /* JADX INFO: renamed from: g */
    public long f55607g;

    /* JADX INFO: renamed from: h */
    public String f55608h;

    /* JADX INFO: renamed from: i */
    public InterfaceC9293o7 f55609i;

    /* JADX INFO: renamed from: j */
    public boolean f55610j;

    /* JADX INFO: renamed from: c */
    public final boolean[] f55603c = new boolean[4];

    /* JADX INFO: renamed from: d */
    public final C9340pg f55604d = new C9340pg(128);

    /* JADX INFO: renamed from: k */
    public long f55611k = -9223372036854775807L;

    /* JADX INFO: renamed from: e */
    public final C8930eh f55605e = new C8930eh(178, 128);

    /* JADX INFO: renamed from: b */
    public final rq2 f55602b = new rq2();

    public C9414rg(C9007gi c9007gi, String str) {
        this.f55601a = c9007gi;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: M0 */
    public final void mo51791M0() {
        C9377qg c9377qg = this.f55606f;
        c9377qg.getClass();
        c9377qg.m54692d(this.f55607g, 0, this.f55610j);
        this.f55606f.m54689a();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0185  */
    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        int i10;
        int i11;
        this.f55606f.getClass();
        this.f55609i.getClass();
        int iM55237F = rq2Var.m55237F();
        int iM55235D = rq2Var.m55235D();
        byte[] bArrM55239H = rq2Var.m55239H();
        this.f55607g += (long) rq2Var.m55234C();
        this.f55609i.mo49521a(rq2Var, rq2Var.m55234C());
        while (true) {
            int iM49617i = g54.m49617i(bArrM55239H, iM55237F, iM55235D, this.f55603c);
            if (iM49617i == iM55235D) {
                break;
            }
            int i12 = iM49617i + 3;
            int i13 = rq2Var.m55239H()[i12] & 255;
            int i14 = iM49617i - iM55237F;
            if (!this.f55610j) {
                if (i14 > 0) {
                    this.f55604d.m54256c(bArrM55239H, iM55237F, iM49617i);
                }
                int i15 = i14 < 0 ? -i14 : 0;
                C9340pg c9340pg = this.f55604d;
                if (c9340pg.m54255b(i13, i15)) {
                    InterfaceC9293o7 interfaceC9293o7 = this.f55609i;
                    int i16 = c9340pg.f54474d;
                    String str = this.f55608h;
                    str.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(c9340pg.f54475e, c9340pg.f54473c);
                    gl2 gl2Var = new gl2(bArrCopyOf, bArrCopyOf.length);
                    gl2Var.m49771o(i16);
                    gl2Var.m49771o(4);
                    gl2Var.m49763g();
                    gl2Var.m49764h(8);
                    if (gl2Var.m49765i()) {
                        gl2Var.m49764h(4);
                        gl2Var.m49764h(3);
                    }
                    int iM49766j = gl2Var.m49766j(4);
                    float f10 = 1.0f;
                    if (iM49766j == 15) {
                        int iM49766j2 = gl2Var.m49766j(8);
                        int iM49766j3 = gl2Var.m49766j(8);
                        if (iM49766j3 == 0) {
                            t82.m56035c("H263Reader", "Invalid aspect ratio");
                        } else {
                            f10 = iM49766j2 / iM49766j3;
                        }
                    } else if (iM49766j < 7) {
                        f10 = f55600l[iM49766j];
                    } else {
                        t82.m56035c("H263Reader", "Invalid aspect ratio");
                    }
                    float f11 = f10;
                    if (gl2Var.m49765i()) {
                        gl2Var.m49764h(2);
                        gl2Var.m49764h(1);
                        if (gl2Var.m49765i()) {
                            gl2Var.m49764h(15);
                            gl2Var.m49763g();
                            gl2Var.m49764h(15);
                            gl2Var.m49763g();
                            gl2Var.m49764h(15);
                            gl2Var.m49763g();
                            gl2Var.m49764h(3);
                            gl2Var.m49764h(11);
                            gl2Var.m49763g();
                            gl2Var.m49764h(15);
                            gl2Var.m49763g();
                            i11 = 2;
                        } else {
                            i11 = 2;
                        }
                    } else {
                        i11 = 2;
                    }
                    if (gl2Var.m49766j(i11) != 0) {
                        t82.m56035c("H263Reader", "Unhandled video object layer shape");
                    }
                    gl2Var.m49763g();
                    int iM49766j4 = gl2Var.m49766j(16);
                    gl2Var.m49763g();
                    if (gl2Var.m49765i()) {
                        if (iM49766j4 == 0) {
                            t82.m56035c("H263Reader", "Invalid vop_increment_time_resolution");
                        } else {
                            int i17 = iM49766j4 - 1;
                            int i18 = 0;
                            while (i17 > 0) {
                                i17 >>= 1;
                                i18++;
                            }
                            gl2Var.m49764h(i18);
                        }
                    }
                    gl2Var.m49763g();
                    int iM49766j5 = gl2Var.m49766j(13);
                    gl2Var.m49763g();
                    int iM49766j6 = gl2Var.m49766j(13);
                    gl2Var.m49763g();
                    gl2Var.m49763g();
                    gt5 gt5Var = new gt5();
                    gt5Var.m49949A(str);
                    gt5Var.m50020t0("video/mp2t");
                    gt5Var.m50022u0("video/mp4v-es");
                    gt5Var.m49952B0(iM49766j5);
                    gt5Var.m49954C0(iM49766j6);
                    gt5Var.m49985c(f11);
                    gt5Var.m50028x0(Collections.singletonList(bArrCopyOf));
                    interfaceC9293o7.mo47478b(gt5Var.m50013q());
                    this.f55610j = true;
                }
            }
            this.f55606f.m54691c(bArrM55239H, iM55237F, iM49617i);
            C8930eh c8930eh = this.f55605e;
            if (i14 > 0) {
                c8930eh.m48728d(bArrM55239H, iM55237F, iM49617i);
                i10 = 0;
            } else {
                i10 = -i14;
            }
            if (c8930eh.m48729e(i10)) {
                int iM49609a = g54.m49609a(c8930eh.f46948d, c8930eh.f46949e);
                rq2 rq2Var2 = this.f55602b;
                String str2 = m93.f52494a;
                rq2Var2.m55232A(c8930eh.f46948d, iM49609a);
                this.f55601a.m49727b(this.f55611k, rq2Var2);
            }
            if (i13 == 178) {
                if (rq2Var.m55239H()[iM49617i + 2] == 1) {
                    c8930eh.m48727c(178);
                }
                i13 = 178;
            }
            int i19 = iM55235D - iM49617i;
            this.f55606f.m54692d(this.f55607g - ((long) i19), i19, this.f55610j);
            this.f55606f.m54690b(i13, this.f55611k);
            iM55237F = i12;
            iM55235D = iM55235D;
        }
        if (!this.f55610j) {
            this.f55604d.m54256c(bArrM55239H, iM55237F, iM55235D);
        }
        this.f55606f.m54691c(bArrM55239H, iM55237F, iM55235D);
        this.f55605e.m48728d(bArrM55239H, iM55237F, iM55235D);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f55611k = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f55608h = c8857ci.m47789c();
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 2);
        this.f55609i = interfaceC9293o7Mo46052y;
        this.f55606f = new C9377qg(interfaceC9293o7Mo46052y);
        this.f55601a.m49726a(interfaceC8919e6, c8857ci);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        g54.m49618j(this.f55603c);
        this.f55604d.m54254a();
        C9377qg c9377qg = this.f55606f;
        if (c9377qg != null) {
            c9377qg.m54689a();
        }
        this.f55605e.m48725a();
        this.f55607g = 0L;
        this.f55611k = -9223372036854775807L;
    }
}
