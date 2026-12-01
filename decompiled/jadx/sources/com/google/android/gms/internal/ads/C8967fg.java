package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fg */
/* JADX INFO: loaded from: classes4.dex */
public final class C8967fg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final gl2 f47540a;

    /* JADX INFO: renamed from: b */
    public final rq2 f47541b;

    /* JADX INFO: renamed from: c */
    public final String f47542c;

    /* JADX INFO: renamed from: d */
    public final int f47543d;

    /* JADX INFO: renamed from: e */
    public final String f47544e;

    /* JADX INFO: renamed from: f */
    public String f47545f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9293o7 f47546g;

    /* JADX INFO: renamed from: h */
    public int f47547h;

    /* JADX INFO: renamed from: i */
    public int f47548i;

    /* JADX INFO: renamed from: j */
    public boolean f47549j;

    /* JADX INFO: renamed from: k */
    public boolean f47550k;

    /* JADX INFO: renamed from: l */
    public long f47551l;

    /* JADX INFO: renamed from: m */
    public lv5 f47552m;

    /* JADX INFO: renamed from: n */
    public int f47553n;

    /* JADX INFO: renamed from: o */
    public long f47554o;

    public C8967fg(String str, int i10, String str2) {
        gl2 gl2Var = new gl2(new byte[16], 16);
        this.f47540a = gl2Var;
        this.f47541b = new rq2(gl2Var.f48403a);
        this.f47547h = 0;
        this.f47548i = 0;
        this.f47549j = false;
        this.f47550k = false;
        this.f47554o = -9223372036854775807L;
        this.f47542c = str;
        this.f47543d = i10;
        this.f47544e = str2;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        boolean z10;
        this.f47546g.getClass();
        while (rq2Var.m55234C() > 0) {
            int i10 = this.f47547h;
            if (i10 == 0) {
                while (true) {
                    if (rq2Var.m55234C() > 0) {
                        if (this.f47549j) {
                            int iM55249R = rq2Var.m55249R();
                            this.f47549j = iM55249R == 172;
                            byte b10 = CommandCode.COMMAND_SET_NOTIFY;
                            if (iM55249R == 64) {
                                if (iM55249R != 65) {
                                    z10 = false;
                                }
                                this.f47550k = z10;
                                this.f47547h = 1;
                                rq2 rq2Var2 = this.f47541b;
                                rq2Var2.m55239H()[0] = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
                                byte[] bArrM55239H = rq2Var2.m55239H();
                                if (true == this.f47550k) {
                                    b10 = 65;
                                }
                                bArrM55239H[1] = b10;
                                this.f47548i = 2;
                            } else if (iM55249R == 65) {
                            }
                            z10 = true;
                            this.f47550k = z10;
                            this.f47547h = 1;
                            rq2 rq2Var3 = this.f47541b;
                            rq2Var3.m55239H()[0] = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
                            byte[] bArrM55239H2 = rq2Var3.m55239H();
                            if (true == this.f47550k) {
                                b10 = 65;
                            }
                            bArrM55239H2[1] = b10;
                            this.f47548i = 2;
                        } else {
                            this.f47549j = rq2Var.m55249R() == 172;
                        }
                    }
                }
            } else if (i10 != 1) {
                int iMin = Math.min(rq2Var.m55234C(), this.f47553n - this.f47548i);
                this.f47546g.mo49521a(rq2Var, iMin);
                int i11 = this.f47548i + iMin;
                this.f47548i = i11;
                if (i11 == this.f47553n) {
                    g64.m49637h(this.f47554o != -9223372036854775807L);
                    this.f47546g.mo47479e(this.f47554o, 1, this.f47553n, 0, null);
                    this.f47554o += this.f47551l;
                    this.f47547h = 0;
                }
            } else {
                rq2 rq2Var4 = this.f47541b;
                byte[] bArrM55239H3 = rq2Var4.m55239H();
                int iMin2 = Math.min(rq2Var.m55234C(), 16 - this.f47548i);
                rq2Var.m55243L(bArrM55239H3, this.f47548i, iMin2);
                int i12 = this.f47548i + iMin2;
                this.f47548i = i12;
                if (i12 == 16) {
                    gl2 gl2Var = this.f47540a;
                    gl2Var.m49762f(0);
                    C8844c5 c8844c5M48056b = C8882d5.m48056b(gl2Var);
                    lv5 lv5Var = this.f47552m;
                    if (lv5Var == null || lv5Var.f52256I != 2 || c8844c5M48056b.f45107a != lv5Var.f52258K || !"audio/ac4".equals(lv5Var.f52281p)) {
                        gt5 gt5Var = new gt5();
                        gt5Var.m49949A(this.f47545f);
                        gt5Var.m50020t0(this.f47544e);
                        gt5Var.m50022u0("audio/ac4");
                        gt5Var.m49995h(2);
                        gt5Var.m49999j(c8844c5M48056b.f45107a);
                        gt5Var.m50002k0(this.f47542c);
                        gt5Var.m50006m0(this.f47543d);
                        lv5 lv5VarM50013q = gt5Var.m50013q();
                        this.f47552m = lv5VarM50013q;
                        this.f47546g.mo47478b(lv5VarM50013q);
                    }
                    this.f47553n = c8844c5M48056b.f45108b;
                    this.f47551l = (((long) c8844c5M48056b.f45109c) * 1000000) / ((long) this.f47552m.f52258K);
                    rq2Var4.m55238G(0);
                    this.f47546g.mo49521a(rq2Var4, 16);
                    this.f47547h = 2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f47554o = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f47545f = c8857ci.m47789c();
        this.f47546g = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f47547h = 0;
        this.f47548i = 0;
        this.f47549j = false;
        this.f47550k = false;
        this.f47554o = -9223372036854775807L;
    }
}
