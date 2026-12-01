package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.od */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9299od {

    /* JADX INFO: renamed from: b */
    public InterfaceC9293o7 f53790b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8919e6 f53791c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9149kd f53792d;

    /* JADX INFO: renamed from: e */
    public long f53793e;

    /* JADX INFO: renamed from: f */
    public long f53794f;

    /* JADX INFO: renamed from: g */
    public long f53795g;

    /* JADX INFO: renamed from: h */
    public int f53796h;

    /* JADX INFO: renamed from: i */
    public int f53797i;

    /* JADX INFO: renamed from: k */
    public long f53799k;

    /* JADX INFO: renamed from: l */
    public boolean f53800l;

    /* JADX INFO: renamed from: m */
    public boolean f53801m;

    /* JADX INFO: renamed from: a */
    public final C9077id f53789a = new C9077id();

    /* JADX INFO: renamed from: j */
    public C9224md f53798j = new C9224md();

    /* JADX INFO: renamed from: a */
    public void mo49187a(boolean z10) {
        int i10;
        if (z10) {
            this.f53798j = new C9224md();
            this.f53794f = 0L;
            i10 = 0;
        } else {
            i10 = 1;
        }
        this.f53796h = i10;
        this.f53793e = -1L;
        this.f53795g = 0L;
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo49188b(rq2 rq2Var);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo49189c(rq2 rq2Var, long j10, C9224md c9224md) throws IOException;

    /* JADX INFO: renamed from: d */
    public final void m53801d(InterfaceC8919e6 interfaceC8919e6, InterfaceC9293o7 interfaceC9293o7) {
        this.f53791c = interfaceC8919e6;
        this.f53790b = interfaceC9293o7;
        mo49187a(true);
    }

    /* JADX INFO: renamed from: e */
    public final void m53802e(long j10, long j11) {
        this.f53789a.m50675a();
        if (j10 == 0) {
            mo49187a(!this.f53800l);
            return;
        }
        if (this.f53796h != 0) {
            long jM53805h = m53805h(j11);
            this.f53793e = jM53805h;
            InterfaceC9149kd interfaceC9149kd = this.f53792d;
            String str = m93.f52494a;
            interfaceC9149kd.mo48178b(jM53805h);
            this.f53796h = 2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m53803f(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        this.f53790b.getClass();
        String str = m93.f52494a;
        int i10 = this.f53796h;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC8845c6.mo47654c((int) this.f53794f);
                this.f53796h = 2;
                return 0;
            }
            if (i10 != 2) {
                return -1;
            }
            long jMo48179c = this.f53792d.mo48179c(interfaceC8845c6);
            if (jMo48179c >= 0) {
                c8810b7.f44327a = jMo48179c;
                return 1;
            }
            if (jMo48179c < -1) {
                mo53806i(-(jMo48179c + 2));
            }
            if (!this.f53800l) {
                InterfaceC8920e7 interfaceC8920e7Zzc = this.f53792d.zzc();
                interfaceC8920e7Zzc.getClass();
                this.f53791c.mo46053z(interfaceC8920e7Zzc);
                this.f53790b.mo53749c(interfaceC8920e7Zzc.mo46909k());
                this.f53800l = true;
            }
            if (this.f53799k <= 0 && !this.f53789a.m50676b(interfaceC8845c6)) {
                this.f53796h = 3;
                return -1;
            }
            this.f53799k = 0L;
            rq2 rq2VarM50678d = this.f53789a.m50678d();
            long jMo49188b = mo49188b(rq2VarM50678d);
            if (jMo49188b >= 0) {
                long j10 = this.f53795g;
                if (j10 + jMo49188b >= this.f53793e) {
                    long jM53804g = m53804g(j10);
                    this.f53790b.mo49521a(rq2VarM50678d, rq2VarM50678d.m55235D());
                    this.f53790b.mo47479e(jM53804g, 1, rq2VarM50678d.m55235D(), 0, null);
                    this.f53793e = -1L;
                }
            }
            this.f53795g += jMo49188b;
            return 0;
        }
        while (true) {
            C9077id c9077id = this.f53789a;
            if (!c9077id.m50676b(interfaceC8845c6)) {
                this.f53796h = 3;
                return -1;
            }
            long jMo47644O0 = interfaceC8845c6.mo47644O0();
            long j11 = this.f53794f;
            this.f53799k = jMo47644O0 - j11;
            if (!mo49189c(c9077id.m50678d(), j11, this.f53798j)) {
                lv5 lv5Var = this.f53798j.f52560a;
                this.f53797i = lv5Var.f52258K;
                if (!this.f53801m) {
                    this.f53790b.mo47478b(lv5Var);
                    this.f53801m = true;
                }
                InterfaceC9149kd interfaceC9149kd = this.f53798j.f52561b;
                if (interfaceC9149kd != null) {
                    this.f53792d = interfaceC9149kd;
                } else if (interfaceC8845c6.mo47645P0() == -1) {
                    this.f53792d = new C9262nd(null);
                } else {
                    C9112jd c9112jdM50677c = c9077id.m50677c();
                    this.f53792d = new C8890dd(this, this.f53794f, interfaceC8845c6.mo47645P0(), c9112jdM50677c.f50721d + c9112jdM50677c.f50722e, c9112jdM50677c.f50719b, (c9112jdM50677c.f50718a & 4) != 0);
                }
                this.f53796h = 2;
                c9077id.m50679e();
                return 0;
            }
            this.f53794f = interfaceC8845c6.mo47644O0();
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m53804g(long j10) {
        return (j10 * 1000000) / ((long) this.f53797i);
    }

    /* JADX INFO: renamed from: h */
    public final long m53805h(long j10) {
        return (((long) this.f53797i) * j10) / 1000000;
    }

    /* JADX INFO: renamed from: i */
    public void mo53806i(long j10) {
        this.f53795g = j10;
    }
}
