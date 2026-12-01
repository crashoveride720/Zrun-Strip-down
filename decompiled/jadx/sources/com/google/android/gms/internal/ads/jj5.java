package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class jj5 implements im5 {

    /* JADX INFO: renamed from: a */
    public final tn5 f50853a;

    /* JADX INFO: renamed from: b */
    public final ij5 f50854b;

    /* JADX INFO: renamed from: c */
    public in5 f50855c;

    /* JADX INFO: renamed from: d */
    public im5 f50856d;

    /* JADX INFO: renamed from: e */
    public boolean f50857e = true;

    /* JADX INFO: renamed from: f */
    public boolean f50858f;

    public jj5(ij5 ij5Var, zp1 zp1Var) {
        this.f50854b = ij5Var;
        this.f50853a = new tn5(zp1Var);
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: H0 */
    public final boolean mo50762H0() {
        if (this.f50857e) {
            return false;
        }
        im5 im5Var = this.f50856d;
        im5Var.getClass();
        return im5Var.mo50762H0();
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: I0 */
    public final C8972fl mo50763I0() {
        im5 im5Var = this.f50856d;
        return im5Var != null ? im5Var.mo50763I0() : this.f50853a.mo50763I0();
    }

    /* JADX INFO: renamed from: a */
    public final void m51379a() {
        this.f50858f = true;
        this.f50853a.m56213a();
    }

    /* JADX INFO: renamed from: b */
    public final void m51380b() {
        this.f50858f = false;
        this.f50853a.m56214b();
    }

    /* JADX INFO: renamed from: c */
    public final void m51381c(long j10) {
        this.f50853a.m56215c(j10);
    }

    /* JADX INFO: renamed from: d */
    public final void m51382d(in5 in5Var) throws lj5 {
        im5 im5Var;
        im5 im5VarMo50787j = in5Var.mo50787j();
        if (im5VarMo50787j == null || im5VarMo50787j == (im5Var = this.f50856d)) {
            return;
        }
        if (im5Var != null) {
            throw lj5.m52323c(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f50856d = im5VarMo50787j;
        this.f50855c = in5Var;
        im5VarMo50787j.mo50765u(this.f50853a.mo50763I0());
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: e */
    public final long mo50764e() {
        if (this.f50857e) {
            return this.f50853a.mo50764e();
        }
        im5 im5Var = this.f50856d;
        im5Var.getClass();
        return im5Var.mo50764e();
    }

    /* JADX INFO: renamed from: f */
    public final void m51383f(in5 in5Var) {
        if (in5Var == this.f50855c) {
            this.f50856d = null;
            this.f50855c = null;
            this.f50857e = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX INFO: renamed from: g */
    public final long m51384g(boolean z10) {
        tn5 tn5Var;
        C8972fl c8972flMo50763I0;
        in5 in5Var = this.f50855c;
        if (in5Var == null || in5Var.mo45992z() || ((z10 && this.f50855c.mo50786i() != 2) || (!this.f50855c.mo45936C() && (z10 || this.f50855c.mo50774A())))) {
            this.f50857e = true;
            if (this.f50858f) {
                this.f50853a.m56213a();
            }
        } else {
            im5 im5Var = this.f50856d;
            im5Var.getClass();
            long jMo50764e = im5Var.mo50764e();
            if (this.f50857e) {
                tn5 tn5Var2 = this.f50853a;
                if (jMo50764e < tn5Var2.mo50764e()) {
                    tn5Var2.m56214b();
                } else {
                    this.f50857e = false;
                    if (this.f50858f) {
                        tn5Var2.m56213a();
                    }
                    tn5Var = this.f50853a;
                    tn5Var.m56215c(jMo50764e);
                    c8972flMo50763I0 = im5Var.mo50763I0();
                    if (!c8972flMo50763I0.equals(tn5Var.mo50763I0())) {
                        tn5Var.mo50765u(c8972flMo50763I0);
                        this.f50854b.mo47115c(c8972flMo50763I0);
                    }
                }
            } else {
                tn5Var = this.f50853a;
                tn5Var.m56215c(jMo50764e);
                c8972flMo50763I0 = im5Var.mo50763I0();
                if (!c8972flMo50763I0.equals(tn5Var.mo50763I0())) {
                    tn5Var.mo50765u(c8972flMo50763I0);
                    this.f50854b.mo47115c(c8972flMo50763I0);
                }
            }
        }
        return mo50764e();
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: u */
    public final void mo50765u(C8972fl c8972fl) {
        im5 im5Var = this.f50856d;
        if (im5Var != null) {
            im5Var.mo50765u(c8972fl);
            c8972fl = this.f50856d.mo50763I0();
        }
        this.f50853a.mo50765u(c8972fl);
    }
}
