package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9601wg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: c */
    public InterfaceC9293o7 f59079c;

    /* JADX INFO: renamed from: d */
    public boolean f59080d;

    /* JADX INFO: renamed from: f */
    public int f59082f;

    /* JADX INFO: renamed from: g */
    public int f59083g;

    /* JADX INFO: renamed from: a */
    public final String f59077a = "video/mp2t";

    /* JADX INFO: renamed from: b */
    public final rq2 f59078b = new rq2(10);

    /* JADX INFO: renamed from: e */
    public long f59081e = -9223372036854775807L;

    public C9601wg(String str) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: G0 */
    public final void mo52281G0() {
        int i10;
        this.f59079c.getClass();
        if (this.f59080d && (i10 = this.f59082f) != 0 && this.f59083g == i10) {
            g64.m49637h(this.f59081e != -9223372036854775807L);
            this.f59079c.mo47479e(this.f59081e, 1, this.f59082f, 0, null);
            this.f59080d = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        this.f59079c.getClass();
        if (this.f59080d) {
            int iM55234C = rq2Var.m55234C();
            int i10 = this.f59083g;
            if (i10 < 10) {
                int iMin = Math.min(iM55234C, 10 - i10);
                byte[] bArrM55239H = rq2Var.m55239H();
                int iM55237F = rq2Var.m55237F();
                rq2 rq2Var2 = this.f59078b;
                System.arraycopy(bArrM55239H, iM55237F, rq2Var2.m55239H(), this.f59083g, iMin);
                if (this.f59083g + iMin == 10) {
                    rq2Var2.m55238G(0);
                    if (rq2Var2.m55249R() != 73 || rq2Var2.m55249R() != 68 || rq2Var2.m55249R() != 51) {
                        t82.m56035c("Id3Reader", "Discarding invalid ID3 tag");
                        this.f59080d = false;
                        return;
                    } else {
                        rq2Var2.m55241J(3);
                        this.f59082f = rq2Var2.m55263g() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM55234C, this.f59082f - this.f59083g);
            this.f59079c.mo49521a(rq2Var, iMin2);
            this.f59083g += iMin2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f59080d = true;
        this.f59081e = j10;
        this.f59082f = 0;
        this.f59083g = 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 5);
        this.f59079c = interfaceC9293o7Mo46052y;
        gt5 gt5Var = new gt5();
        gt5Var.m49949A(c8857ci.m47789c());
        gt5Var.m50020t0(this.f59077a);
        gt5Var.m50022u0("application/id3");
        interfaceC9293o7Mo46052y.mo47478b(gt5Var.m50013q());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f59080d = false;
        this.f59081e = -9223372036854775807L;
    }
}
