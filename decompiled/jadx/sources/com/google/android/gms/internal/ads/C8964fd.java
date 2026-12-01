package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fd */
/* JADX INFO: loaded from: classes4.dex */
public final class C8964fd extends AbstractC9299od {

    /* JADX INFO: renamed from: n */
    public C9292o6 f47482n;

    /* JADX INFO: renamed from: o */
    public C8926ed f47483o;

    /* JADX INFO: renamed from: j */
    public static boolean m49186j(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: a */
    public final void mo49187a(boolean z10) {
        super.mo49187a(z10);
        if (z10) {
            this.f47482n = null;
            this.f47483o = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: b */
    public final long mo49188b(rq2 rq2Var) {
        if (!m49186j(rq2Var.m55239H())) {
            return -1L;
        }
        int i10 = (rq2Var.m55239H()[2] & 255) >> 4;
        if (i10 == 6) {
            rq2Var.m55241J(4);
            rq2Var.m55271o();
        } else if (i10 == 7) {
            i10 = 7;
            rq2Var.m55241J(4);
            rq2Var.m55271o();
        }
        int iM50613c = C9070i6.m50613c(rq2Var, i10);
        rq2Var.m55238G(0);
        return iM50613c;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: c */
    public final boolean mo49189c(rq2 rq2Var, long j10, C9224md c9224md) {
        byte[] bArrM55239H = rq2Var.m55239H();
        C9292o6 c9292o6 = this.f47482n;
        if (c9292o6 == null) {
            C9292o6 c9292o7 = new C9292o6(bArrM55239H, 17);
            this.f47482n = c9292o7;
            gt5 gt5VarM52485a = c9292o7.m53745c(Arrays.copyOfRange(bArrM55239H, 9, rq2Var.m55235D()), null).m52485a();
            gt5VarM52485a.m50020t0("audio/ogg");
            c9224md.f52560a = gt5VarM52485a.m50013q();
            return true;
        }
        if ((bArrM55239H[0] & 127) == 3) {
            C9255n6 c9255n6M51666c = C9142k6.m51666c(rq2Var);
            C9292o6 c9292o6M53747e = c9292o6.m53747e(c9255n6M51666c);
            this.f47482n = c9292o6M53747e;
            this.f47483o = new C8926ed(c9292o6M53747e, c9255n6M51666c);
            return true;
        }
        if (!m49186j(bArrM55239H)) {
            return true;
        }
        C8926ed c8926ed = this.f47483o;
        if (c8926ed != null) {
            c8926ed.m48662a(j10);
            c9224md.f52561b = this.f47483o;
        }
        c9224md.f52560a.getClass();
        return false;
    }
}
