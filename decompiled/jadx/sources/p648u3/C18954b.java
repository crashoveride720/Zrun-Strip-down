package p648u3;

import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p026b4.C1514a;
import p345g4.C13840n;
import p405j4.InterfaceC14753s;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: u3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18954b implements InterfaceC15889p {

    /* JADX INFO: renamed from: b */
    public InterfaceC15893r f96341b;

    /* JADX INFO: renamed from: c */
    public int f96342c;

    /* JADX INFO: renamed from: d */
    public int f96343d;

    /* JADX INFO: renamed from: e */
    public int f96344e;

    /* JADX INFO: renamed from: g */
    public C1514a f96346g;

    /* JADX INFO: renamed from: h */
    public InterfaceC15891q f96347h;

    /* JADX INFO: renamed from: i */
    public C18956d f96348i;

    /* JADX INFO: renamed from: j */
    public C13840n f96349j;

    /* JADX INFO: renamed from: a */
    public final C18615i0 f96340a = new C18615i0(2);

    /* JADX INFO: renamed from: f */
    public long f96345f = -1;

    /* JADX INFO: renamed from: d */
    public static C1514a m92127d(String str, long j10) throws IOException {
        C18955c c18955cM92139a;
        if (j10 == -1 || (c18955cM92139a = C18958f.m92139a(str)) == null) {
            return null;
        }
        return c18955cM92139a.m92137a(j10);
    }

    /* JADX INFO: renamed from: m */
    private void m92128m(InterfaceC15891q interfaceC15891q) throws IOException {
        String strM90090F;
        if (this.f96343d == 65505) {
            C18615i0 c18615i0 = new C18615i0(this.f96344e);
            interfaceC15891q.readFully(c18615i0.m90119f(), 0, this.f96344e);
            if (this.f96346g == null && "http://ns.adobe.com/xap/1.0/".equals(c18615i0.m90090F()) && (strM90090F = c18615i0.m90090F()) != null) {
                C1514a c1514aM92127d = m92127d(strM90090F, interfaceC15891q.getLength());
                this.f96346g = c1514aM92127d;
                if (c1514aM92127d != null) {
                    this.f96345f = c1514aM92127d.f6988d;
                }
            }
        } else {
            interfaceC15891q.mo81224i(this.f96344e);
        }
        this.f96342c = 0;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        if (j10 == 0) {
            this.f96342c = 0;
            this.f96349j = null;
        } else if (this.f96342c == 5) {
            ((C13840n) C18598a.m90016e(this.f96349j)).mo71439a(j10, j11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m92129b(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f96340a.m90107W(2);
        interfaceC15891q.mo81226k(this.f96340a.m90119f(), 0, 2);
        interfaceC15891q.mo81222g(this.f96340a.m90104T() - 2);
    }

    /* JADX INFO: renamed from: c */
    public final void m92130c() {
        ((InterfaceC15893r) C18598a.m90016e(this.f96341b)).mo72500j();
        this.f96341b.mo72505u(new InterfaceC15878j0.b(-9223372036854775807L));
        this.f96342c = 6;
    }

    /* JADX INFO: renamed from: e */
    public final void m92131e(C1514a c1514a) {
        ((InterfaceC15893r) C18598a.m90016e(this.f96341b)).mo72503l(1024, 4).mo72592a(new C1072a.b().m5461W("image/jpeg").m5482r0(new C17593z(c1514a)).m5454P());
    }

    /* JADX INFO: renamed from: f */
    public final int m92132f(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f96340a.m90107W(2);
        interfaceC15891q.mo81226k(this.f96340a.m90119f(), 0, 2);
        return this.f96340a.m90104T();
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f96341b = interfaceC15893r;
    }

    /* JADX INFO: renamed from: h */
    public final void m92133h(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f96340a.m90107W(2);
        interfaceC15891q.readFully(this.f96340a.m90119f(), 0, 2);
        int iM90104T = this.f96340a.m90104T();
        this.f96343d = iM90104T;
        if (iM90104T == 65498) {
            if (this.f96345f != -1) {
                this.f96342c = 4;
                return;
            } else {
                m92130c();
                return;
            }
        }
        if ((iM90104T < 65488 || iM90104T > 65497) && iM90104T != 65281) {
            this.f96342c = 1;
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        if (m92132f(interfaceC15891q) != 65496) {
            return false;
        }
        int iM92132f = m92132f(interfaceC15891q);
        this.f96343d = iM92132f;
        if (iM92132f == 65504) {
            m92129b(interfaceC15891q);
            this.f96343d = m92132f(interfaceC15891q);
        }
        return this.f96343d == 65505;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int i10 = this.f96342c;
        if (i10 == 0) {
            m92133h(interfaceC15891q);
            return 0;
        }
        if (i10 == 1) {
            m92134n(interfaceC15891q);
            return 0;
        }
        if (i10 == 2) {
            m92128m(interfaceC15891q);
            return 0;
        }
        if (i10 == 4) {
            long position = interfaceC15891q.getPosition();
            long j10 = this.f96345f;
            if (position != j10) {
                c15876i0.f84255a = j10;
                return 1;
            }
            m92135o(interfaceC15891q);
            return 0;
        }
        if (i10 != 5) {
            if (i10 == 6) {
                return -1;
            }
            C11759a0.m64510a();
            return 0;
        }
        if (this.f96348i == null || interfaceC15891q != this.f96347h) {
            this.f96347h = interfaceC15891q;
            this.f96348i = new C18956d(interfaceC15891q, this.f96345f);
        }
        int iMo71444l = ((C13840n) C18598a.m90016e(this.f96349j)).mo71444l(this.f96348i, c15876i0);
        if (iMo71444l == 1) {
            c15876i0.f84255a += this.f96345f;
        }
        return iMo71444l;
    }

    /* JADX INFO: renamed from: n */
    public final void m92134n(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f96340a.m90107W(2);
        interfaceC15891q.readFully(this.f96340a.m90119f(), 0, 2);
        this.f96344e = this.f96340a.m90104T() - 2;
        this.f96342c = 2;
    }

    /* JADX INFO: renamed from: o */
    public final void m92135o(InterfaceC15891q interfaceC15891q) throws IOException {
        if (!interfaceC15891q.mo81218b(this.f96340a.m90119f(), 0, 1, true)) {
            m92130c();
            return;
        }
        interfaceC15891q.mo81219d();
        if (this.f96349j == null) {
            this.f96349j = new C13840n(InterfaceC14753s.a.f80380a, 8);
        }
        C18956d c18956d = new C18956d(interfaceC15891q, this.f96345f);
        this.f96348i = c18956d;
        if (!this.f96349j.mo71443i(c18956d)) {
            m92130c();
        } else {
            this.f96349j.mo71441g(new C18957e(this.f96345f, (InterfaceC15893r) C18598a.m90016e(this.f96341b)));
            m92136p();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m92136p() {
        m92131e((C1514a) C18598a.m90016e(this.f96346g));
        this.f96342c = 5;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
        C13840n c13840n = this.f96349j;
        if (c13840n != null) {
            c13840n.release();
        }
    }
}
