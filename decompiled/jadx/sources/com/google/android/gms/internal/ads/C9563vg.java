package com.google.android.gms.internal.ads;

import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9563vg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final C9378qh f58456a;

    /* JADX INFO: renamed from: b */
    public String f58457b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9293o7 f58458c;

    /* JADX INFO: renamed from: d */
    public C9526ug f58459d;

    /* JADX INFO: renamed from: e */
    public boolean f58460e;

    /* JADX INFO: renamed from: l */
    public long f58467l;

    /* JADX INFO: renamed from: f */
    public final boolean[] f58461f = new boolean[3];

    /* JADX INFO: renamed from: g */
    public final C8930eh f58462g = new C8930eh(32, 128);

    /* JADX INFO: renamed from: h */
    public final C8930eh f58463h = new C8930eh(33, 128);

    /* JADX INFO: renamed from: i */
    public final C8930eh f58464i = new C8930eh(34, 128);

    /* JADX INFO: renamed from: j */
    public final C8930eh f58465j = new C8930eh(39, 128);

    /* JADX INFO: renamed from: k */
    public final C8930eh f58466k = new C8930eh(40, 128);

    /* JADX INFO: renamed from: m */
    public long f58468m = -9223372036854775807L;

    /* JADX INFO: renamed from: n */
    public final rq2 f58469n = new rq2();

    public C9563vg(C9378qh c9378qh, String str) {
        this.f58456a = c9378qh;
    }

    /* JADX INFO: renamed from: e */
    private final void m56961e(byte[] bArr, int i10, int i11) {
        this.f58459d.m56587c(bArr, i10, i11);
        if (!this.f58460e) {
            this.f58462g.m48728d(bArr, i10, i11);
            this.f58463h.m48728d(bArr, i10, i11);
            this.f58464i.m48728d(bArr, i10, i11);
        }
        this.f58465j.m48728d(bArr, i10, i11);
        this.f58466k.m48728d(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    private final void m56962f(long j10, int i10, int i11, long j11) {
        this.f58459d.m56588d(j10, i10, this.f58460e);
        if (!this.f58460e) {
            C8930eh c8930eh = this.f58462g;
            c8930eh.m48729e(i11);
            C8930eh c8930eh2 = this.f58463h;
            c8930eh2.m48729e(i11);
            C8930eh c8930eh3 = this.f58464i;
            c8930eh3.m48729e(i11);
            if (c8930eh.m48726b() && c8930eh2.m48726b() && c8930eh3.m48726b()) {
                String str = this.f58457b;
                int i12 = c8930eh.f46949e;
                byte[] bArr = new byte[c8930eh2.f46949e + i12 + c8930eh3.f46949e];
                System.arraycopy(c8930eh.f46948d, 0, bArr, 0, i12);
                System.arraycopy(c8930eh2.f46948d, 0, bArr, c8930eh.f46949e, c8930eh2.f46949e);
                System.arraycopy(c8930eh3.f46948d, 0, bArr, c8930eh.f46949e + c8930eh2.f46949e, c8930eh3.f46949e);
                String strM47252c = null;
                zy3 zy3VarM49615g = g54.m49615g(c8930eh2.f46948d, 3, c8930eh2.f46949e, null);
                ut3 ut3Var = zy3VarM49615g.f61359b;
                if (ut3Var != null) {
                    int i13 = ut3Var.f58096f;
                    int[] iArr = ut3Var.f58095e;
                    int i14 = ut3Var.f58094d;
                    strM47252c = bs1.m47252c(ut3Var.f58091a, ut3Var.f58092b, ut3Var.f58093c, i14, iArr, i13);
                }
                gt5 gt5Var = new gt5();
                gt5Var.m49949A(str);
                gt5Var.m50020t0("video/mp2t");
                gt5Var.m50022u0("video/hevc");
                gt5Var.m50014q0(strM47252c);
                gt5Var.m49952B0(zy3VarM49615g.f61362e);
                gt5Var.m49954C0(zy3VarM49615g.f61363f);
                gt5Var.m49956D0(zy3VarM49615g.f61364g);
                gt5Var.m49958E0(zy3VarM49615g.f61365h);
                la4 la4Var = new la4();
                la4Var.m52217a(zy3VarM49615g.f61368k);
                la4Var.m52218b(zy3VarM49615g.f61369l);
                la4Var.m52219c(zy3VarM49615g.f61370m);
                la4Var.m52221e(zy3VarM49615g.f61360c + 8);
                la4Var.m52222f(zy3VarM49615g.f61361d + 8);
                gt5Var.m49991f(la4Var.m52223g());
                gt5Var.m49985c(zy3VarM49615g.f61366i);
                gt5Var.m50026w0(zy3VarM49615g.f61367j);
                gt5Var.m49993g(zy3VarM49615g.f61358a + 1);
                gt5Var.m50028x0(Collections.singletonList(bArr));
                lv5 lv5VarM50013q = gt5Var.m50013q();
                this.f58458c.mo47478b(lv5VarM50013q);
                int i15 = lv5VarM50013q.f52283r;
                g64.m49637h(i15 != -1);
                this.f58456a.m54696b(i15);
                this.f58460e = true;
            }
        }
        C8930eh c8930eh4 = this.f58465j;
        if (c8930eh4.m48729e(i11)) {
            int iM49609a = g54.m49609a(c8930eh4.f46948d, c8930eh4.f46949e);
            rq2 rq2Var = this.f58469n;
            rq2Var.m55232A(c8930eh4.f46948d, iM49609a);
            rq2Var.m55241J(5);
            this.f58456a.m54697c(j11, rq2Var);
        }
        C8930eh c8930eh5 = this.f58466k;
        if (c8930eh5.m48729e(i11)) {
            int iM49609a2 = g54.m49609a(c8930eh5.f46948d, c8930eh5.f46949e);
            rq2 rq2Var2 = this.f58469n;
            rq2Var2.m55232A(c8930eh5.f46948d, iM49609a2);
            rq2Var2.m55241J(5);
            this.f58456a.m54697c(j11, rq2Var2);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: M0 */
    public final void mo51791M0() {
        this.f58458c.getClass();
        String str = m93.f52494a;
        this.f58456a.m54698d();
        m56962f(this.f58467l, 0, 0, this.f58468m);
        m56963d(this.f58467l, 0, 48, this.f58468m);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        this.f58458c.getClass();
        String str = m93.f52494a;
        while (rq2Var.m55234C() > 0) {
            int iM55237F = rq2Var.m55237F();
            int iM55235D = rq2Var.m55235D();
            byte[] bArrM55239H = rq2Var.m55239H();
            this.f58467l += (long) rq2Var.m55234C();
            this.f58458c.mo49521a(rq2Var, rq2Var.m55234C());
            while (iM55237F < iM55235D) {
                int iM49617i = g54.m49617i(bArrM55239H, iM55237F, iM55235D, this.f58461f);
                if (iM49617i == iM55235D) {
                    m56961e(bArrM55239H, iM55237F, iM55235D);
                    return;
                }
                int i10 = bArrM55239H[iM49617i + 3] & 126;
                int i11 = 3;
                if (iM49617i > 0) {
                    int i12 = iM49617i - 1;
                    if (bArrM55239H[i12] == 0) {
                        i11 = 4;
                        iM49617i = i12;
                    }
                }
                int i13 = iM49617i - iM55237F;
                if (i13 > 0) {
                    m56961e(bArrM55239H, iM55237F, iM49617i);
                }
                int i14 = iM55235D - iM49617i;
                long j10 = this.f58467l - ((long) i14);
                m56962f(j10, i14, i13 < 0 ? -i13 : 0, this.f58468m);
                m56963d(j10, i14, i10 >> 1, this.f58468m);
                iM55237F = iM49617i + i11;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f58468m = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f58457b = c8857ci.m47789c();
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 2);
        this.f58458c = interfaceC9293o7Mo46052y;
        this.f58459d = new C9526ug(interfaceC9293o7Mo46052y);
        this.f58456a.m54695a(interfaceC8919e6, c8857ci);
    }

    /* JADX INFO: renamed from: d */
    public final void m56963d(long j10, int i10, int i11, long j11) {
        this.f58459d.m56586b(j10, i10, i11, j11, this.f58460e);
        if (!this.f58460e) {
            this.f58462g.m48727c(i11);
            this.f58463h.m48727c(i11);
            this.f58464i.m48727c(i11);
        }
        this.f58465j.m48727c(i11);
        this.f58466k.m48727c(i11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f58467l = 0L;
        this.f58468m = -9223372036854775807L;
        g54.m49618j(this.f58461f);
        this.f58462g.m48725a();
        this.f58463h.m48725a();
        this.f58464i.m48725a();
        this.f58465j.m48725a();
        this.f58466k.m48725a();
        this.f58456a.m54699e();
        C9526ug c9526ug = this.f58459d;
        if (c9526ug != null) {
            c9526ug.m56585a();
        }
    }
}
