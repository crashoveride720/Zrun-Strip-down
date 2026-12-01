package p428k3;

import android.content.Context;
import android.view.Surface;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import p631t2.C18598a;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p745y2.C20471p0;

/* JADX INFO: renamed from: k3.w */
/* JADX INFO: loaded from: classes.dex */
public final class C15226w {

    /* JADX INFO: renamed from: a */
    public final b f82223a;

    /* JADX INFO: renamed from: b */
    public final C15229z f82224b;

    /* JADX INFO: renamed from: c */
    public final long f82225c;

    /* JADX INFO: renamed from: d */
    public boolean f82226d;

    /* JADX INFO: renamed from: g */
    public long f82229g;

    /* JADX INFO: renamed from: j */
    public boolean f82232j;

    /* JADX INFO: renamed from: m */
    public boolean f82235m;

    /* JADX INFO: renamed from: n */
    public boolean f82236n;

    /* JADX INFO: renamed from: o */
    public boolean f82237o;

    /* JADX INFO: renamed from: e */
    public int f82227e = 0;

    /* JADX INFO: renamed from: f */
    public long f82228f = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f82230h = -9223372036854775807L;

    /* JADX INFO: renamed from: i */
    public long f82231i = -9223372036854775807L;

    /* JADX INFO: renamed from: k */
    public float f82233k = 1.0f;

    /* JADX INFO: renamed from: l */
    public InterfaceC18614i f82234l = InterfaceC18614i.f94451a;

    /* JADX INFO: renamed from: k3.w$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f82238a = -9223372036854775807L;

        /* JADX INFO: renamed from: b */
        public long f82239b = -9223372036854775807L;

        /* JADX INFO: renamed from: f */
        public long m78736f() {
            return this.f82238a;
        }

        /* JADX INFO: renamed from: g */
        public long m78737g() {
            return this.f82239b;
        }

        /* JADX INFO: renamed from: h */
        public final void m78738h() {
            this.f82238a = -9223372036854775807L;
            this.f82239b = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: k3.w$b */
    public interface b {
        /* JADX INFO: renamed from: J */
        boolean mo78537J(long j10, long j11);

        /* JADX INFO: renamed from: K */
        boolean mo78539K(long j10, long j11, long j12, boolean z10, boolean z11) throws C20471p0;

        /* JADX INFO: renamed from: Q */
        boolean mo78546Q(long j10, long j11, boolean z10);
    }

    public C15226w(Context context, b bVar, long j10) {
        this.f82223a = bVar;
        this.f82225c = j10;
        this.f82224b = new C15229z(context);
    }

    /* JADX INFO: renamed from: a */
    public void m78714a() {
        if (this.f82227e == 0) {
            this.f82227e = 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m78715b(long j10, long j11, long j12) {
        long j13 = (long) ((j12 - j10) / ((double) this.f82233k));
        return this.f82226d ? j13 - (C18643w0.m90371K0(this.f82234l.mo90077a()) - j11) : j13;
    }

    /* JADX INFO: renamed from: c */
    public int m78716c(long j10, long j11, long j12, long j13, boolean z10, boolean z11, a aVar) throws C20471p0 {
        aVar.m78738h();
        if (this.f82226d && this.f82228f == -9223372036854775807L) {
            this.f82228f = j11;
        }
        if (this.f82230h != j10) {
            this.f82224b.m78753h(j10);
            this.f82230h = j10;
        }
        aVar.f82238a = m78715b(j11, j12, j10);
        if (z10 && !z11) {
            return 3;
        }
        if (!this.f82235m) {
            this.f82236n = true;
            if (this.f82223a.mo78539K(aVar.f82238a, j11, j12, z11, true)) {
                return 4;
            }
            return (!this.f82226d || aVar.f82238a >= 30000) ? 5 : 3;
        }
        if (m78730q(j11, aVar.f82238a, j13)) {
            return 0;
        }
        if (!this.f82226d || j11 == this.f82228f) {
            return 5;
        }
        long jNanoTime = this.f82234l.nanoTime();
        aVar.f82239b = this.f82224b.m78749b((aVar.f82238a * 1000) + jNanoTime);
        aVar.f82238a = (aVar.f82239b - jNanoTime) / 1000;
        boolean z12 = (this.f82231i == -9223372036854775807L || this.f82232j) ? false : true;
        if (this.f82223a.mo78539K(aVar.f82238a, j11, j12, z11, z12)) {
            return 4;
        }
        if (this.f82223a.mo78546Q(aVar.f82238a, j12, z11)) {
            return z12 ? 3 : 2;
        }
        return aVar.f82238a > 50000 ? 5 : 1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m78717d(boolean z10) {
        if (z10 && (this.f82227e == 3 || (!this.f82235m && this.f82236n))) {
            this.f82231i = -9223372036854775807L;
            return true;
        }
        if (this.f82231i == -9223372036854775807L) {
            return false;
        }
        if (this.f82234l.mo90077a() < this.f82231i) {
            return true;
        }
        this.f82231i = -9223372036854775807L;
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m78718e(boolean z10) {
        this.f82232j = z10;
        this.f82231i = this.f82225c > 0 ? this.f82234l.mo90077a() + this.f82225c : -9223372036854775807L;
    }

    /* JADX INFO: renamed from: f */
    public final void m78719f(int i10) {
        this.f82227e = Math.min(this.f82227e, i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m78720g() {
        boolean z10 = this.f82227e != 3;
        this.f82227e = 3;
        this.f82229g = C18643w0.m90371K0(this.f82234l.mo90077a());
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public void m78721h() {
        this.f82226d = true;
        this.f82229g = C18643w0.m90371K0(this.f82234l.mo90077a());
        this.f82224b.m78756k();
    }

    /* JADX INFO: renamed from: i */
    public void m78722i() {
        this.f82226d = false;
        this.f82231i = -9223372036854775807L;
        this.f82224b.m78757l();
    }

    /* JADX INFO: renamed from: j */
    public void m78723j(int i10) {
        if (i10 == 0) {
            this.f82227e = 1;
            return;
        }
        if (i10 == 1) {
            this.f82227e = 0;
        } else if (i10 == 2) {
            m78719f(2);
        } else {
            C11759a0.m64510a();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m78724k() {
        this.f82224b.m78755j();
        this.f82230h = -9223372036854775807L;
        this.f82228f = -9223372036854775807L;
        m78719f(1);
        this.f82231i = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: l */
    public void m78725l(int i10) {
        this.f82224b.m78760o(i10);
    }

    /* JADX INFO: renamed from: m */
    public void m78726m(InterfaceC18614i interfaceC18614i) {
        this.f82234l = interfaceC18614i;
    }

    /* JADX INFO: renamed from: n */
    public void m78727n(float f10) {
        this.f82224b.m78752g(f10);
    }

    /* JADX INFO: renamed from: o */
    public void m78728o(Surface surface) {
        this.f82235m = surface != null;
        this.f82236n = false;
        this.f82224b.m78758m(surface);
        m78719f(1);
    }

    /* JADX INFO: renamed from: p */
    public void m78729p(float f10) {
        C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN);
        if (f10 == this.f82233k) {
            return;
        }
        this.f82233k = f10;
        this.f82224b.m78754i(f10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[RETURN] */
    /* JADX INFO: renamed from: q */
    public final boolean m78730q(long j10, long j11, long j12) {
        if (this.f82231i != -9223372036854775807L && !this.f82232j) {
            return false;
        }
        int i10 = this.f82227e;
        if (i10 == 0) {
            return this.f82226d;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return j10 >= j12;
        }
        if (i10 != 3) {
            C11759a0.m64510a();
            return false;
        }
        long jM90371K0 = C18643w0.m90371K0(this.f82234l.mo90077a()) - this.f82229g;
        if (this.f82226d) {
            if (!this.f82237o) {
                long j13 = this.f82228f;
                if (j13 != -9223372036854775807L && j13 != j10) {
                    if (this.f82223a.mo78537J(j11, jM90371K0)) {
                        return true;
                    }
                }
            } else if (this.f82223a.mo78537J(j11, jM90371K0)) {
                return true;
            }
        }
        return false;
    }
}
