package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9712zg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final rq2 f61054a;

    /* JADX INFO: renamed from: b */
    public final C9665y6 f61055b;

    /* JADX INFO: renamed from: c */
    public final String f61056c;

    /* JADX INFO: renamed from: d */
    public final int f61057d;

    /* JADX INFO: renamed from: e */
    public final String f61058e;

    /* JADX INFO: renamed from: f */
    public InterfaceC9293o7 f61059f;

    /* JADX INFO: renamed from: g */
    public String f61060g;

    /* JADX INFO: renamed from: h */
    public int f61061h = 0;

    /* JADX INFO: renamed from: i */
    public int f61062i;

    /* JADX INFO: renamed from: j */
    public boolean f61063j;

    /* JADX INFO: renamed from: k */
    public boolean f61064k;

    /* JADX INFO: renamed from: l */
    public long f61065l;

    /* JADX INFO: renamed from: m */
    public int f61066m;

    /* JADX INFO: renamed from: n */
    public long f61067n;

    public C9712zg(String str, int i10, String str2) {
        rq2 rq2Var = new rq2(4);
        this.f61054a = rq2Var;
        rq2Var.m55239H()[0] = -1;
        this.f61055b = new C9665y6();
        this.f61067n = -9223372036854775807L;
        this.f61056c = str;
        this.f61057d = i10;
        this.f61058e = str2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        this.f61059f.getClass();
        while (rq2Var.m55234C() > 0) {
            int i10 = this.f61061h;
            if (i10 == 0) {
                byte[] bArrM55239H = rq2Var.m55239H();
                int iM55237F = rq2Var.m55237F();
                int iM55235D = rq2Var.m55235D();
                while (true) {
                    if (iM55237F >= iM55235D) {
                        rq2Var.m55238G(iM55235D);
                        break;
                    }
                    int i11 = iM55237F + 1;
                    byte b10 = bArrM55239H[iM55237F];
                    boolean z10 = (b10 & 255) == 255;
                    boolean z11 = this.f61064k && (b10 & CommandCode.COMMAND_RET_CHATAI) == 224;
                    this.f61064k = z10;
                    if (z11) {
                        rq2Var.m55238G(i11);
                        this.f61064k = false;
                        this.f61054a.m55239H()[1] = bArrM55239H[iM55237F];
                        this.f61062i = 2;
                        this.f61061h = 1;
                        break;
                    }
                    iM55237F = i11;
                }
            } else if (i10 != 1) {
                int iMin = Math.min(rq2Var.m55234C(), this.f61066m - this.f61062i);
                this.f61059f.mo49521a(rq2Var, iMin);
                int i12 = this.f61062i + iMin;
                this.f61062i = i12;
                if (i12 >= this.f61066m) {
                    g64.m49637h(this.f61067n != -9223372036854775807L);
                    this.f61059f.mo47479e(this.f61067n, 1, this.f61066m, 0, null);
                    this.f61067n += this.f61065l;
                    this.f61062i = 0;
                    this.f61061h = 0;
                }
            } else {
                int iMin2 = Math.min(rq2Var.m55234C(), 4 - this.f61062i);
                rq2 rq2Var2 = this.f61054a;
                rq2Var.m55243L(rq2Var2.m55239H(), this.f61062i, iMin2);
                int i13 = this.f61062i + iMin2;
                this.f61062i = i13;
                if (i13 >= 4) {
                    rq2Var2.m55238G(0);
                    C9665y6 c9665y6 = this.f61055b;
                    if (c9665y6.m58138a(rq2Var2.m55258b())) {
                        this.f61066m = c9665y6.f60107c;
                        if (!this.f61063j) {
                            this.f61065l = (((long) c9665y6.f60111g) * 1000000) / ((long) c9665y6.f60108d);
                            gt5 gt5Var = new gt5();
                            gt5Var.m49949A(this.f61060g);
                            gt5Var.m50020t0(this.f61058e);
                            gt5Var.m50022u0(c9665y6.f60106b);
                            gt5Var.m50024v0(4096);
                            gt5Var.m49995h(c9665y6.f60109e);
                            gt5Var.m49999j(c9665y6.f60108d);
                            gt5Var.m50002k0(this.f61056c);
                            gt5Var.m50006m0(this.f61057d);
                            this.f61059f.mo47478b(gt5Var.m50013q());
                            this.f61063j = true;
                        }
                        rq2Var2.m55238G(0);
                        this.f61059f.mo49521a(rq2Var2, 4);
                        this.f61061h = 2;
                    } else {
                        this.f61062i = 0;
                        this.f61061h = 1;
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f61067n = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f61060g = c8857ci.m47789c();
        this.f61059f = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f61061h = 0;
        this.f61062i = 0;
        this.f61064k = false;
        this.f61067n = -9223372036854775807L;
    }
}
