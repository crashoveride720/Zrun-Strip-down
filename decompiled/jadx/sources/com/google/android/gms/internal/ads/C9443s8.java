package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.s8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9443s8 extends AbstractC9406r8 {

    /* JADX INFO: renamed from: b */
    public final rq2 f56286b;

    /* JADX INFO: renamed from: c */
    public final rq2 f56287c;

    /* JADX INFO: renamed from: d */
    public int f56288d;

    /* JADX INFO: renamed from: e */
    public boolean f56289e;

    /* JADX INFO: renamed from: f */
    public boolean f56290f;

    /* JADX INFO: renamed from: g */
    public int f56291g;

    public C9443s8(InterfaceC9293o7 interfaceC9293o7) {
        super(interfaceC9293o7);
        this.f56286b = new rq2(g54.f48158a);
        this.f56287c = new rq2(4);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9406r8
    /* JADX INFO: renamed from: a */
    public final boolean mo52159a(rq2 rq2Var) throws C9369q8 {
        int iM55249R = rq2Var.m55249R();
        int i10 = iM55249R >> 4;
        int i11 = iM55249R & 15;
        if (i11 == 7) {
            this.f56291g = i10;
            return i10 != 5;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 28);
        sb2.append("Video format not supported: ");
        sb2.append(i11);
        throw new C9369q8(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9406r8
    /* JADX INFO: renamed from: b */
    public final boolean mo52160b(rq2 rq2Var, long j10) throws C8896dj {
        int i10;
        int iM55249R = rq2Var.m55249R();
        long jM55255X = rq2Var.m55255X();
        if (iM55249R == 0) {
            if (!this.f56289e) {
                rq2 rq2Var2 = new rq2(new byte[rq2Var.m55234C()]);
                rq2Var.m55243L(rq2Var2.m55239H(), 0, rq2Var.m55234C());
                C8956f5 c8956f5M49054a = C8956f5.m49054a(rq2Var2);
                this.f56288d = c8956f5M49054a.f47338b;
                gt5 gt5Var = new gt5();
                gt5Var.m50020t0("video/x-flv");
                gt5Var.m50022u0("video/avc");
                gt5Var.m50014q0(c8956f5M49054a.f47348l);
                gt5Var.m49952B0(c8956f5M49054a.f47339c);
                gt5Var.m49954C0(c8956f5M49054a.f47340d);
                gt5Var.m49985c(c8956f5M49054a.f47347k);
                gt5Var.m50028x0(c8956f5M49054a.f47337a);
                this.f55392a.mo47478b(gt5Var.m50013q());
                this.f56289e = true;
                return false;
            }
        } else if (iM55249R == 1 && this.f56289e) {
            int i11 = this.f56291g == 1 ? 1 : 0;
            if (this.f56290f) {
                i10 = i11;
            } else if (i11 != 0) {
                i10 = 1;
            }
            rq2 rq2Var3 = this.f56287c;
            byte[] bArrM55239H = rq2Var3.m55239H();
            bArrM55239H[0] = 0;
            bArrM55239H[1] = 0;
            bArrM55239H[2] = 0;
            int i12 = 4 - this.f56288d;
            int i13 = 0;
            while (rq2Var.m55234C() > 0) {
                rq2Var.m55243L(rq2Var3.m55239H(), i12, this.f56288d);
                rq2Var3.m55238G(0);
                rq2 rq2Var4 = this.f56286b;
                int iM55264h = rq2Var3.m55264h();
                rq2Var4.m55238G(0);
                InterfaceC9293o7 interfaceC9293o7 = this.f55392a;
                interfaceC9293o7.mo49521a(rq2Var4, 4);
                interfaceC9293o7.mo49521a(rq2Var, iM55264h);
                i13 = i13 + 4 + iM55264h;
            }
            this.f55392a.mo47479e(j10 + (jM55255X * 1000), i10, i13, 0, null);
            this.f56290f = true;
            return true;
        }
        return false;
    }
}
