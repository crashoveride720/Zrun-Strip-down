package p594r3;

import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p472m3.C15876i0;
import p472m3.C15899v;
import p472m3.C15900w;
import p472m3.C15901x;
import p472m3.C15902y;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: r3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C17993d implements InterfaceC15889p {

    /* JADX INFO: renamed from: o */
    public static final InterfaceC15898u f92343o = new InterfaceC15898u() { // from class: r3.c
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C17993d.m87726b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final byte[] f92344a;

    /* JADX INFO: renamed from: b */
    public final C18615i0 f92345b;

    /* JADX INFO: renamed from: c */
    public final boolean f92346c;

    /* JADX INFO: renamed from: d */
    public final C15899v.a f92347d;

    /* JADX INFO: renamed from: e */
    public InterfaceC15893r f92348e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15888o0 f92349f;

    /* JADX INFO: renamed from: g */
    public int f92350g;

    /* JADX INFO: renamed from: h */
    public C17593z f92351h;

    /* JADX INFO: renamed from: i */
    public C15902y f92352i;

    /* JADX INFO: renamed from: j */
    public int f92353j;

    /* JADX INFO: renamed from: k */
    public int f92354k;

    /* JADX INFO: renamed from: l */
    public C17991b f92355l;

    /* JADX INFO: renamed from: m */
    public int f92356m;

    /* JADX INFO: renamed from: n */
    public long f92357n;

    public C17993d(int i10) {
        this.f92344a = new byte[42];
        this.f92345b = new C18615i0(new byte[32768], 0);
        this.f92346c = (i10 & 1) != 0;
        this.f92347d = new C15899v.a();
        this.f92350g = 0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m87726b() {
        return new InterfaceC15889p[]{new C17993d()};
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        if (j10 == 0) {
            this.f92350g = 0;
        } else {
            C17991b c17991b = this.f92355l;
            if (c17991b != null) {
                c17991b.m81145h(j11);
            }
        }
        this.f92357n = j11 != 0 ? -1L : 0L;
        this.f92356m = 0;
        this.f92345b.m90107W(0);
    }

    /* JADX INFO: renamed from: c */
    public final long m87727c(C18615i0 c18615i0, boolean z10) {
        boolean zM81305d;
        C18598a.m90016e(this.f92352i);
        int iM90120g = c18615i0.m90120g();
        while (iM90120g <= c18615i0.m90121j() - 16) {
            c18615i0.m90112a0(iM90120g);
            if (C15899v.m81305d(c18615i0, this.f92352i, this.f92354k, this.f92347d)) {
                c18615i0.m90112a0(iM90120g);
                return this.f92347d.f84352a;
            }
            iM90120g++;
        }
        if (!z10) {
            c18615i0.m90112a0(iM90120g);
            return -1L;
        }
        while (iM90120g <= c18615i0.m90121j() - this.f92353j) {
            c18615i0.m90112a0(iM90120g);
            try {
                zM81305d = C15899v.m81305d(c18615i0, this.f92352i, this.f92354k, this.f92347d);
            } catch (IndexOutOfBoundsException unused) {
                zM81305d = false;
            }
            if (c18615i0.m90120g() <= c18615i0.m90121j() ? zM81305d : false) {
                c18615i0.m90112a0(iM90120g);
                return this.f92347d.f84352a;
            }
            iM90120g++;
        }
        c18615i0.m90112a0(c18615i0.m90121j());
        return -1L;
    }

    /* JADX INFO: renamed from: d */
    public final void m87728d(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f92354k = C15900w.m81313b(interfaceC15891q);
        ((InterfaceC15893r) C18643w0.m90423h(this.f92348e)).mo72505u(m87729e(interfaceC15891q.getPosition(), interfaceC15891q.getLength()));
        this.f92350g = 5;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC15878j0 m87729e(long j10, long j11) {
        C18598a.m90016e(this.f92352i);
        C15902y c15902y = this.f92352i;
        C15902y.a aVar = c15902y.f84366k;
        if (aVar != null && aVar.f84368a.length > 0) {
            return new C15901x(c15902y, j10);
        }
        if (j11 == -1 || c15902y.f84365j <= 0) {
            return new InterfaceC15878j0.b(c15902y.m81329f());
        }
        C17991b c17991b = new C17991b(c15902y, this.f92354k, j10, j11);
        this.f92355l = c17991b;
        return c17991b.m81139b();
    }

    /* JADX INFO: renamed from: f */
    public final void m87730f(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArr = this.f92344a;
        interfaceC15891q.mo81226k(bArr, 0, bArr.length);
        interfaceC15891q.mo81219d();
        this.f92350g = 2;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f92348e = interfaceC15893r;
        this.f92349f = interfaceC15893r.mo72503l(0, 1);
        interfaceC15893r.mo72500j();
    }

    /* JADX INFO: renamed from: h */
    public final void m87731h() {
        ((InterfaceC15888o0) C18643w0.m90423h(this.f92349f)).mo72593b((this.f92357n * 1000000) / ((long) ((C15902y) C18643w0.m90423h(this.f92352i)).f84360e), 1, this.f92356m, 0, null);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws Throwable {
        C15900w.m81314c(interfaceC15891q, false);
        return C15900w.m81312a(interfaceC15891q);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int i10 = this.f92350g;
        if (i10 == 0) {
            m87733n(interfaceC15891q);
            return 0;
        }
        if (i10 == 1) {
            m87730f(interfaceC15891q);
            return 0;
        }
        if (i10 == 2) {
            m87735p(interfaceC15891q);
            return 0;
        }
        if (i10 == 3) {
            m87734o(interfaceC15891q);
            return 0;
        }
        if (i10 == 4) {
            m87728d(interfaceC15891q);
            return 0;
        }
        if (i10 == 5) {
            return m87732m(interfaceC15891q, c15876i0);
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public final int m87732m(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        boolean z10;
        C18598a.m90016e(this.f92349f);
        C18598a.m90016e(this.f92352i);
        C17991b c17991b = this.f92355l;
        if (c17991b != null && c17991b.m81141d()) {
            return this.f92355l.m81140c(interfaceC15891q, c15876i0);
        }
        if (this.f92357n == -1) {
            this.f92357n = C15899v.m81310i(interfaceC15891q, this.f92352i);
            return 0;
        }
        int iM90121j = this.f92345b.m90121j();
        if (iM90121j < 32768) {
            int i10 = interfaceC15891q.read(this.f92345b.m90119f(), iM90121j, 32768 - iM90121j);
            z10 = i10 == -1;
            C18615i0 c18615i0 = this.f92345b;
            if (!z10) {
                c18615i0.m90110Z(iM90121j + i10);
            } else if (c18615i0.m90111a() == 0) {
                m87731h();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iM90120g = this.f92345b.m90120g();
        int i11 = this.f92356m;
        int i12 = this.f92353j;
        if (i11 < i12) {
            C18615i0 c18615i1 = this.f92345b;
            c18615i1.m90114b0(Math.min(i12 - i11, c18615i1.m90111a()));
        }
        long jM87727c = m87727c(this.f92345b, z10);
        int iM90120g2 = this.f92345b.m90120g() - iM90120g;
        this.f92345b.m90112a0(iM90120g);
        this.f92349f.m81268f(this.f92345b, iM90120g2);
        this.f92356m += iM90120g2;
        if (jM87727c != -1) {
            m87731h();
            this.f92356m = 0;
            this.f92357n = jM87727c;
        }
        int length = this.f92345b.m90119f().length - this.f92345b.m90121j();
        if (this.f92345b.m90111a() < 16 && length < 16) {
            int iM90111a = this.f92345b.m90111a();
            System.arraycopy(this.f92345b.m90119f(), this.f92345b.m90120g(), this.f92345b.m90119f(), 0, iM90111a);
            this.f92345b.m90112a0(0);
            this.f92345b.m90110Z(iM90111a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m87733n(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f92351h = C15900w.m81315d(interfaceC15891q, !this.f92346c);
        this.f92350g = 1;
    }

    /* JADX INFO: renamed from: o */
    public final void m87734o(InterfaceC15891q interfaceC15891q) throws IOException {
        C15900w.a aVar = new C15900w.a(this.f92352i);
        boolean zM81316e = false;
        while (!zM81316e) {
            zM81316e = C15900w.m81316e(interfaceC15891q, aVar);
            this.f92352i = (C15902y) C18643w0.m90423h(aVar.f84353a);
        }
        C18598a.m90016e(this.f92352i);
        this.f92353j = Math.max(this.f92352i.f84358c, 6);
        ((InterfaceC15888o0) C18643w0.m90423h(this.f92349f)).mo72592a(this.f92352i.m81330g(this.f92344a, this.f92351h).m5405b().m5461W("audio/flac").m5454P());
        ((InterfaceC15888o0) C18643w0.m90423h(this.f92349f)).m81266d(this.f92352i.m81329f());
        this.f92350g = 4;
    }

    /* JADX INFO: renamed from: p */
    public final void m87735p(InterfaceC15891q interfaceC15891q) throws IOException {
        C15900w.m81320i(interfaceC15891q);
        this.f92350g = 3;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    public C17993d() {
        this(0);
    }
}
