package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.q3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9364q3 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC9326p3 f54771b;

    /* JADX INFO: renamed from: c */
    public final C8843c4 f54772c;

    /* JADX INFO: renamed from: d */
    public boolean f54773d;

    /* JADX INFO: renamed from: g */
    public long f54776g;

    /* JADX INFO: renamed from: i */
    public boolean f54778i;

    /* JADX INFO: renamed from: l */
    public boolean f54781l;

    /* JADX INFO: renamed from: m */
    public boolean f54782m;

    /* JADX INFO: renamed from: n */
    public long f54783n;

    /* JADX INFO: renamed from: o */
    public long f54784o;

    /* JADX INFO: renamed from: p */
    public long f54785p;

    /* JADX INFO: renamed from: q */
    public long f54786q;

    /* JADX INFO: renamed from: e */
    public int f54774e = 0;

    /* JADX INFO: renamed from: f */
    public long f54775f = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f54777h = -9223372036854775807L;

    /* JADX INFO: renamed from: j */
    public float f54779j = 1.0f;

    /* JADX INFO: renamed from: k */
    public zp1 f54780k = zp1.f61197a;

    /* JADX INFO: renamed from: a */
    public long f54770a = 50000;

    public C9364q3(Context context, InterfaceC9326p3 interfaceC9326p3, long j10, boolean z10) {
        this.f54771b = interfaceC9326p3;
        this.f54772c = new C8843c4(context);
        m54555r();
    }

    /* JADX INFO: renamed from: a */
    public final void m54538a(long j10) {
        this.f54770a = 50000L;
    }

    /* JADX INFO: renamed from: b */
    public final void m54539b(int i10) {
        if (i10 == 0) {
            this.f54774e = 1;
        } else if (i10 != 1) {
            m54554q(2);
        } else {
            this.f54774e = 0;
        }
        this.f54772c.m47580d();
    }

    /* JADX INFO: renamed from: c */
    public final void m54540c() {
        this.f54773d = true;
        this.f54776g = m93.m52699T(this.f54780k.mo49557p());
        this.f54772c.m47578b();
    }

    /* JADX INFO: renamed from: d */
    public final void m54541d() {
        this.f54773d = false;
        this.f54777h = -9223372036854775807L;
        this.f54772c.m47583g();
        m54555r();
    }

    /* JADX INFO: renamed from: e */
    public final void m54542e(Surface surface) {
        this.f54781l = surface != null;
        this.f54782m = false;
        this.f54772c.m47579c(surface);
        m54554q(1);
    }

    /* JADX INFO: renamed from: f */
    public final void m54543f(float f10) {
        this.f54772c.m47582f(f10);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m54544g() {
        int i10 = this.f54774e;
        this.f54774e = 3;
        this.f54776g = m93.m52699T(this.f54780k.mo49557p());
        return i10 != 3;
    }

    /* JADX INFO: renamed from: h */
    public final void m54545h(zp1 zp1Var) {
        this.f54780k = zp1Var;
    }

    /* JADX INFO: renamed from: i */
    public final void m54546i() {
        if (this.f54774e == 0) {
            this.f54774e = 1;
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m54547j(boolean z10) {
        if (z10 && (this.f54774e == 3 || (this.f54782m && !this.f54781l))) {
            this.f54777h = -9223372036854775807L;
            return true;
        }
        if (this.f54777h == -9223372036854775807L) {
            return false;
        }
        if (this.f54780k.mo49557p() < this.f54777h) {
            return true;
        }
        this.f54777h = -9223372036854775807L;
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m54548k(boolean z10) {
        this.f54778i = z10;
        this.f54777h = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m54549l() {
        return this.f54777h != -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b0, code lost:
    
        if (r8 > 100000) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ba, code lost:
    
        if (r29 >= r33) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bf, code lost:
    
        if (r26.f54773d != false) goto L55;
     */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m54550m(long j10, long j11, long j12, long j13, boolean z10, boolean z11, long j14, long j15, C9289o3 c9289o3) throws lj5 {
        c9289o3.m53717c();
        boolean z12 = this.f54773d;
        if (z12 && this.f54775f == -9223372036854775807L) {
            this.f54775f = j11;
        }
        long jM52699T = (long) ((j10 - j11) / ((double) this.f54779j));
        if (z12) {
            jM52699T -= m93.m52699T(this.f54780k.mo49557p()) - j12;
        }
        c9289o3.m53719e(jM52699T);
        if (z10 && !z11) {
            return 3;
        }
        if (!this.f54781l) {
            if (this.f54771b.mo45970a(c9289o3.m53718d(), j11, j12, z11, true)) {
                return 4;
            }
            if (this.f54773d && c9289o3.m53718d() < 30000) {
                return 3;
            }
            this.f54782m = true;
            return 5;
        }
        long jM53718d = c9289o3.m53718d();
        if (this.f54777h == -9223372036854775807L || this.f54778i) {
            int i10 = this.f54774e;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            C11759a0.m64510a();
                            return 0;
                        }
                        long jM52699T2 = m93.m52699T(this.f54780k.mo49557p()) - this.f54776g;
                        if (this.f54773d) {
                            long j16 = this.f54775f;
                            if (j16 != -9223372036854775807L) {
                                if (j16 != j11) {
                                    if (jM53718d < -30000) {
                                    }
                                }
                            }
                        }
                    }
                }
                m54556s(this.f54780k.zzc(), j10);
                return 0;
            }
        }
        if (!this.f54773d || j11 == this.f54775f) {
            return 5;
        }
        long jZzc = this.f54780k.zzc();
        C8843c4 c8843c4 = this.f54772c;
        c9289o3.m53721g(c8843c4.m47584h(jZzc + (c9289o3.m53718d() * 1000), j10, j14, j15));
        c9289o3.m53719e((c9289o3.m53720f() - jZzc) / 1000);
        boolean z13 = (this.f54777h == -9223372036854775807L || this.f54778i) ? false : true;
        if (this.f54771b.mo45970a(c9289o3.m53718d(), j11, j12, z11, z13)) {
            return 4;
        }
        if (c9289o3.m53718d() < -30000 && !z11) {
            return z13 ? 3 : 2;
        }
        if (c9289o3.m53718d() > this.f54770a) {
            return 5;
        }
        if (c9289o3.m53720f() != this.f54783n) {
            m54556s(c9289o3.m53720f(), j10);
            return 1;
        }
        long jM47585i = c8843c4.m47585i();
        long j17 = this.f54783n;
        if (j17 != -9223372036854775807L) {
            long j18 = this.f54784o;
            if (j18 != -9223372036854775807L) {
                long j19 = this.f54785p;
                if (j19 != -9223372036854775807L) {
                    long j20 = this.f54786q;
                    if (j20 != -9223372036854775807L && jM47585i != -9223372036854775807L) {
                        if (j17 - j18 < ((long) (((j19 - j20) * 1000) / ((double) this.f54779j))) + ((long) (jM47585i * 0.85f))) {
                            return 3;
                        }
                    }
                }
            }
        }
        return 2;
    }

    /* JADX INFO: renamed from: n */
    public final void m54551n() {
        this.f54772c.m47580d();
        this.f54775f = -9223372036854775807L;
        m54554q(1);
        this.f54777h = -9223372036854775807L;
        this.f54782m = false;
        m54555r();
    }

    /* JADX INFO: renamed from: o */
    public final void m54552o(int i10) {
        this.f54772c.m47577a(i10);
    }

    /* JADX INFO: renamed from: p */
    public final void m54553p(float f10) {
        g64.m49630a(f10 > LlmConfig.TEMPERATURE_MIN);
        if (f10 == this.f54779j) {
            return;
        }
        this.f54779j = f10;
        this.f54772c.m47581e(f10);
    }

    /* JADX INFO: renamed from: q */
    public final void m54554q(int i10) {
        this.f54774e = Math.min(this.f54774e, i10);
    }

    /* JADX INFO: renamed from: r */
    public final void m54555r() {
        this.f54783n = -9223372036854775807L;
        this.f54784o = -9223372036854775807L;
        this.f54785p = -9223372036854775807L;
        this.f54786q = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: s */
    public final void m54556s(long j10, long j11) {
        this.f54784o = this.f54783n;
        this.f54783n = j10;
        this.f54786q = this.f54785p;
        this.f54785p = j11;
    }
}
