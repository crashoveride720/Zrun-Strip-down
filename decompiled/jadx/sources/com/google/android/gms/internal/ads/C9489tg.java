package com.google.android.gms.internal.ads;

import com.qix.library.sdk.BTConstants;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9489tg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final C9378qh f56991a;

    /* JADX INFO: renamed from: f */
    public long f56996f;

    /* JADX INFO: renamed from: h */
    public String f56998h;

    /* JADX INFO: renamed from: i */
    public InterfaceC9293o7 f56999i;

    /* JADX INFO: renamed from: j */
    public C9451sg f57000j;

    /* JADX INFO: renamed from: k */
    public boolean f57001k;

    /* JADX INFO: renamed from: m */
    public boolean f57003m;

    /* JADX INFO: renamed from: b */
    public final String f56992b = "video/mp2t";

    /* JADX INFO: renamed from: g */
    public final boolean[] f56997g = new boolean[3];

    /* JADX INFO: renamed from: c */
    public final C8930eh f56993c = new C8930eh(7, 128);

    /* JADX INFO: renamed from: d */
    public final C8930eh f56994d = new C8930eh(8, 128);

    /* JADX INFO: renamed from: e */
    public final C8930eh f56995e = new C8930eh(6, 128);

    /* JADX INFO: renamed from: l */
    public long f57002l = -9223372036854775807L;

    /* JADX INFO: renamed from: n */
    public final rq2 f57004n = new rq2();

    public C9489tg(C9378qh c9378qh, boolean z10, boolean z11, String str) {
        this.f56991a = c9378qh;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: M0 */
    public final void mo51791M0() {
        this.f56999i.getClass();
        String str = m93.f52494a;
        this.f56991a.m54698d();
        m56127f(this.f56996f, 0, 0, this.f57002l);
        m56125d(this.f56996f, 9, this.f57002l);
        m56127f(this.f56996f, 0, 0, this.f57002l);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041  */
    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        int i10;
        int i11;
        this.f56999i.getClass();
        String str = m93.f52494a;
        int iM55237F = rq2Var.m55237F();
        int iM55235D = rq2Var.m55235D();
        byte[] bArrM55239H = rq2Var.m55239H();
        this.f56996f += (long) rq2Var.m55234C();
        this.f56999i.mo49521a(rq2Var, rq2Var.m55234C());
        while (true) {
            int iM49617i = g54.m49617i(bArrM55239H, iM55237F, iM55235D, this.f56997g);
            if (iM49617i == iM55235D) {
                m56126e(bArrM55239H, iM55237F, iM55235D);
                return;
            }
            int i12 = bArrM55239H[iM49617i + 3] & BTConstants.NOTIFY_TYPE_OTHER;
            if (iM49617i > 0) {
                int i13 = iM49617i - 1;
                if (bArrM55239H[i13] == 0) {
                    i11 = 4;
                    i10 = i13;
                } else {
                    i10 = iM49617i;
                    i11 = 3;
                }
            } else {
                i10 = iM49617i;
                i11 = 3;
            }
            int i14 = i10 - iM55237F;
            if (i14 > 0) {
                m56126e(bArrM55239H, iM55237F, i10);
            }
            int i15 = iM55235D - i10;
            long j10 = this.f56996f - ((long) i15);
            m56127f(j10, i15, i14 < 0 ? -i14 : 0, this.f57002l);
            m56125d(j10, i12, this.f57002l);
            iM55237F = i10 + i11;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f57002l = j10;
        int i11 = i10 & 2;
        this.f57003m = (i11 != 0) | this.f57003m;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f56998h = c8857ci.m47789c();
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 2);
        this.f56999i = interfaceC9293o7Mo46052y;
        this.f57000j = new C9451sg(interfaceC9293o7Mo46052y, false, false);
        this.f56991a.m54695a(interfaceC8919e6, c8857ci);
    }

    /* JADX INFO: renamed from: d */
    public final void m56125d(long j10, int i10, long j11) {
        if (!this.f57001k) {
            this.f56993c.m48727c(i10);
            this.f56994d.m48727c(i10);
        }
        this.f56995e.m48727c(i10);
        this.f57000j.m55657d(j10, i10, j11, this.f57003m);
    }

    /* JADX INFO: renamed from: e */
    public final void m56126e(byte[] bArr, int i10, int i11) {
        if (!this.f57001k) {
            this.f56993c.m48728d(bArr, i10, i11);
            this.f56994d.m48728d(bArr, i10, i11);
        }
        this.f56995e.m48728d(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public final void m56127f(long j10, int i10, int i11, long j11) {
        if (!this.f57001k) {
            C8930eh c8930eh = this.f56993c;
            c8930eh.m48729e(i11);
            C8930eh c8930eh2 = this.f56994d;
            c8930eh2.m48729e(i11);
            if (this.f57001k) {
                if (c8930eh.m48726b()) {
                    f44 f44VarM49613e = g54.m49613e(c8930eh.f46948d, 4, c8930eh.f46949e);
                    this.f56991a.m54696b(f44VarM49613e.f47336m);
                    this.f57000j.m55654a(f44VarM49613e);
                    c8930eh.m48725a();
                } else if (c8930eh2.m48726b()) {
                    this.f57000j.m55655b(g54.m49616h(c8930eh2.f46948d, 4, c8930eh2.f46949e));
                    c8930eh2.m48725a();
                }
            } else if (c8930eh.m48726b() && c8930eh2.m48726b()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(c8930eh.f46948d, c8930eh.f46949e));
                arrayList.add(Arrays.copyOf(c8930eh2.f46948d, c8930eh2.f46949e));
                f44 f44VarM49613e2 = g54.m49613e(c8930eh.f46948d, 4, c8930eh.f46949e);
                e34 e34VarM49616h = g54.m49616h(c8930eh2.f46948d, 4, c8930eh2.f46949e);
                String strM47251b = bs1.m47251b(f44VarM49613e2.f47324a, f44VarM49613e2.f47325b, f44VarM49613e2.f47326c);
                InterfaceC9293o7 interfaceC9293o7 = this.f56999i;
                gt5 gt5Var = new gt5();
                gt5Var.m49949A(this.f56998h);
                gt5Var.m50020t0(this.f56992b);
                gt5Var.m50022u0("video/avc");
                gt5Var.m50014q0(strM47251b);
                gt5Var.m49952B0(f44VarM49613e2.f47328e);
                gt5Var.m49954C0(f44VarM49613e2.f47329f);
                la4 la4Var = new la4();
                la4Var.m52217a(f44VarM49613e2.f47333j);
                la4Var.m52218b(f44VarM49613e2.f47334k);
                la4Var.m52219c(f44VarM49613e2.f47335l);
                la4Var.m52221e(f44VarM49613e2.f47331h + 8);
                la4Var.m52222f(f44VarM49613e2.f47332i + 8);
                gt5Var.m49991f(la4Var.m52223g());
                gt5Var.m49985c(f44VarM49613e2.f47330g);
                gt5Var.m50028x0(arrayList);
                int i12 = f44VarM49613e2.f47336m;
                gt5Var.m50026w0(i12);
                interfaceC9293o7.mo47478b(gt5Var.m50013q());
                this.f57001k = true;
                this.f56991a.m54696b(i12);
                this.f57000j.m55654a(f44VarM49613e2);
                this.f57000j.m55655b(e34VarM49616h);
                c8930eh.m48725a();
                c8930eh2.m48725a();
            }
        }
        C8930eh c8930eh3 = this.f56995e;
        if (c8930eh3.m48729e(i11)) {
            int iM49609a = g54.m49609a(c8930eh3.f46948d, c8930eh3.f46949e);
            rq2 rq2Var = this.f57004n;
            rq2Var.m55232A(c8930eh3.f46948d, iM49609a);
            rq2Var.m55238G(4);
            this.f56991a.m54697c(j11, rq2Var);
        }
        if (this.f57000j.m55658e(j10, i10, this.f57001k)) {
            this.f57003m = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f56996f = 0L;
        this.f57003m = false;
        this.f57002l = -9223372036854775807L;
        g54.m49618j(this.f56997g);
        this.f56993c.m48725a();
        this.f56994d.m48725a();
        this.f56995e.m48725a();
        this.f56991a.m54699e();
        C9451sg c9451sg = this.f57000j;
        if (c9451sg != null) {
            c9451sg.m55656c();
        }
    }
}
