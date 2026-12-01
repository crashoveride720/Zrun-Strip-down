package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.oh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9303oh implements InterfaceC8895di {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9266nh f53886a;

    /* JADX INFO: renamed from: b */
    public final rq2 f53887b = new rq2(32);

    /* JADX INFO: renamed from: c */
    public int f53888c;

    /* JADX INFO: renamed from: d */
    public int f53889d;

    /* JADX INFO: renamed from: e */
    public boolean f53890e;

    /* JADX INFO: renamed from: f */
    public boolean f53891f;

    public C9303oh(InterfaceC9266nh interfaceC9266nh) {
        this.f53886a = interfaceC9266nh;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8895di
    /* JADX INFO: renamed from: a */
    public final void mo48230a(rq2 rq2Var, int i10) {
        int iM55237F;
        int i11 = i10 & 1;
        if (i11 != 0) {
            iM55237F = rq2Var.m55237F() + rq2Var.m55249R();
        } else {
            iM55237F = -1;
        }
        if (this.f53891f) {
            if (i11 == 0) {
                return;
            }
            this.f53891f = false;
            rq2Var.m55238G(iM55237F);
            this.f53889d = 0;
        }
        while (rq2Var.m55234C() > 0) {
            int i12 = this.f53889d;
            if (i12 < 3) {
                if (i12 == 0) {
                    int iM55249R = rq2Var.m55249R();
                    rq2Var.m55238G(rq2Var.m55237F() - 1);
                    if (iM55249R == 255) {
                        this.f53891f = true;
                        return;
                    }
                }
                int iMin = Math.min(rq2Var.m55234C(), 3 - this.f53889d);
                rq2 rq2Var2 = this.f53887b;
                rq2Var.m55243L(rq2Var2.m55239H(), this.f53889d, iMin);
                int i13 = this.f53889d + iMin;
                this.f53889d = i13;
                if (i13 == 3) {
                    rq2Var2.m55238G(0);
                    rq2Var2.m55236E(3);
                    rq2Var2.m55241J(1);
                    int iM55249R2 = rq2Var2.m55249R();
                    boolean z10 = (iM55249R2 & 128) != 0;
                    int iM55249R3 = rq2Var2.m55249R();
                    this.f53890e = z10;
                    this.f53888c = (((iM55249R2 & 15) << 8) | iM55249R3) + 3;
                    int iM55240I = rq2Var2.m55240I();
                    int i14 = this.f53888c;
                    if (iM55240I < i14) {
                        int iM55240I2 = rq2Var2.m55240I();
                        rq2Var2.m55233B(Math.min(4098, Math.max(i14, iM55240I2 + iM55240I2)));
                    }
                }
            } else {
                int iMin2 = Math.min(rq2Var.m55234C(), this.f53888c - this.f53889d);
                rq2 rq2Var3 = this.f53887b;
                rq2Var.m55243L(rq2Var3.m55239H(), this.f53889d, iMin2);
                int i15 = this.f53889d + iMin2;
                this.f53889d = i15;
                int i16 = this.f53888c;
                if (i15 != i16) {
                    continue;
                } else {
                    if (!this.f53890e) {
                        rq2Var3.m55236E(i16);
                    } else {
                        if (m93.m52717l(rq2Var3.m55239H(), 0, i16, -1) != 0) {
                            this.f53891f = true;
                            return;
                        }
                        rq2Var3.m55236E(this.f53888c - 4);
                    }
                    rq2Var3.m55238G(0);
                    this.f53886a.mo49263c(rq2Var3);
                    this.f53889d = 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8895di
    /* JADX INFO: renamed from: b */
    public final void mo48231b(k63 k63Var, InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        this.f53886a.mo49262b(k63Var, interfaceC8919e6, c8857ci);
        this.f53891f = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8895di
    /* JADX INFO: renamed from: p */
    public final void mo48232p() {
        this.f53891f = true;
    }
}
