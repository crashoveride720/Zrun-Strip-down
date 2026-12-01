package p633t4;

import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import ng.C16475f;
import p472m3.C15887o;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.k */
/* JADX INFO: loaded from: classes.dex */
public final class C18669k implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f94701a;

    /* JADX INFO: renamed from: c */
    public final String f94703c;

    /* JADX INFO: renamed from: d */
    public final int f94704d;

    /* JADX INFO: renamed from: e */
    public final String f94705e;

    /* JADX INFO: renamed from: f */
    public String f94706f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15888o0 f94707g;

    /* JADX INFO: renamed from: i */
    public int f94709i;

    /* JADX INFO: renamed from: j */
    public int f94710j;

    /* JADX INFO: renamed from: k */
    public long f94711k;

    /* JADX INFO: renamed from: l */
    public C1072a f94712l;

    /* JADX INFO: renamed from: m */
    public int f94713m;

    /* JADX INFO: renamed from: n */
    public int f94714n;

    /* JADX INFO: renamed from: h */
    public int f94708h = 0;

    /* JADX INFO: renamed from: q */
    public long f94717q = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f94702b = new AtomicInteger();

    /* JADX INFO: renamed from: o */
    public int f94715o = -1;

    /* JADX INFO: renamed from: p */
    public int f94716p = -1;

    public C18669k(String str, int i10, int i11, String str2) {
        this.f94701a = new C18615i0(new byte[i11]);
        this.f94703c = str;
        this.f94704d = i10;
        this.f94705e = str2;
    }

    /* JADX INFO: renamed from: b */
    private boolean m90582b(C18615i0 c18615i0, byte[] bArr, int i10) {
        int iMin = Math.min(c18615i0.m90111a(), i10 - this.f94709i);
        c18615i0.m90128q(bArr, this.f94709i, iMin);
        int i11 = this.f94709i + iMin;
        this.f94709i = i11;
        return i11 == i10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94708h = 0;
        this.f94709i = 0;
        this.f94710j = 0;
        this.f94717q = -9223372036854775807L;
        this.f94702b.set(0);
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) throws C17555d0 {
        C18598a.m90020i(this.f94707g);
        while (c18615i0.m90111a() > 0) {
            switch (this.f94708h) {
                case 0:
                    if (m90586j(c18615i0)) {
                        int i10 = this.f94714n;
                        if (i10 == 3 || i10 == 4) {
                            this.f94708h = 4;
                        } else if (i10 != 1) {
                            this.f94708h = 2;
                        } else {
                            this.f94708h = 1;
                        }
                    }
                    break;
                case 1:
                    if (m90582b(c18615i0, this.f94701a.m90119f(), 18)) {
                        m90583g();
                        this.f94701a.m90112a0(0);
                        this.f94707g.m81268f(this.f94701a, 18);
                        this.f94708h = 6;
                    }
                    break;
                case 2:
                    if (m90582b(c18615i0, this.f94701a.m90119f(), 7)) {
                        this.f94715o = C15887o.m81262j(this.f94701a.m90119f());
                        this.f94708h = 3;
                    }
                    break;
                case 3:
                    if (m90582b(c18615i0, this.f94701a.m90119f(), this.f94715o)) {
                        m90584h();
                        this.f94701a.m90112a0(0);
                        this.f94707g.m81268f(this.f94701a, this.f94715o);
                        this.f94708h = 6;
                    }
                    break;
                case 4:
                    if (m90582b(c18615i0, this.f94701a.m90119f(), 6)) {
                        int iM81264l = C15887o.m81264l(this.f94701a.m90119f());
                        this.f94716p = iM81264l;
                        int i11 = this.f94709i;
                        if (i11 > iM81264l) {
                            int i12 = i11 - iM81264l;
                            this.f94709i = i11 - i12;
                            c18615i0.m90112a0(c18615i0.m90120g() - i12);
                        }
                        this.f94708h = 5;
                    }
                    break;
                case 5:
                    if (m90582b(c18615i0, this.f94701a.m90119f(), this.f94716p)) {
                        m90585i();
                        this.f94701a.m90112a0(0);
                        this.f94707g.m81268f(this.f94701a, this.f94716p);
                        this.f94708h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(c18615i0.m90111a(), this.f94713m - this.f94709i);
                    this.f94707g.m81268f(c18615i0, iMin);
                    int i13 = this.f94709i + iMin;
                    this.f94709i = i13;
                    if (i13 == this.f94713m) {
                        C18598a.m90018g(this.f94717q != -9223372036854775807L);
                        this.f94707g.mo72593b(this.f94717q, this.f94714n == 4 ? 0 : 1, this.f94713m, 0, null);
                        this.f94717q += this.f94711k;
                        this.f94708h = 0;
                    }
                    break;
                default:
                    C11759a0.m64510a();
                    return;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94717q = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94706f = dVar.m90613b();
        this.f94707g = interfaceC15893r.mo72503l(dVar.m90614c(), 1);
    }

    /* JADX INFO: renamed from: g */
    public final void m90583g() {
        byte[] bArrM90119f = this.f94701a.m90119f();
        if (this.f94712l == null) {
            C1072a c1072aM81260h = C15887o.m81260h(bArrM90119f, this.f94706f, this.f94703c, this.f94704d, this.f94705e, null);
            this.f94712l = c1072aM81260h;
            this.f94707g.mo72592a(c1072aM81260h);
        }
        this.f94713m = C15887o.m81254b(bArrM90119f);
        this.f94711k = C16475f.m82782e(C18643w0.m90391U0(C15887o.m81259g(bArrM90119f), this.f94712l.f4680H));
    }

    /* JADX INFO: renamed from: h */
    public final void m90584h() throws C17555d0 {
        C15887o.b bVarM81261i = C15887o.m81261i(this.f94701a.m90119f());
        m90587k(bVarM81261i);
        this.f94713m = bVarM81261i.f84315d;
        long j10 = bVarM81261i.f84316e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f94711k = j10;
    }

    /* JADX INFO: renamed from: i */
    public final void m90585i() throws C17555d0 {
        C15887o.b bVarM81263k = C15887o.m81263k(this.f94701a.m90119f(), this.f94702b);
        if (this.f94714n == 3) {
            m90587k(bVarM81263k);
        }
        this.f94713m = bVarM81263k.f84315d;
        long j10 = bVarM81263k.f84316e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f94711k = j10;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m90586j(C18615i0 c18615i0) {
        while (c18615i0.m90111a() > 0) {
            int i10 = this.f94710j << 8;
            this.f94710j = i10;
            int iM90096L = i10 | c18615i0.m90096L();
            this.f94710j = iM90096L;
            int iM81255c = C15887o.m81255c(iM90096L);
            this.f94714n = iM81255c;
            if (iM81255c != 0) {
                byte[] bArrM90119f = this.f94701a.m90119f();
                int i11 = this.f94710j;
                bArrM90119f[0] = (byte) ((i11 >> 24) & 255);
                bArrM90119f[1] = (byte) ((i11 >> 16) & 255);
                bArrM90119f[2] = (byte) ((i11 >> 8) & 255);
                bArrM90119f[3] = (byte) (i11 & 255);
                this.f94709i = 4;
                this.f94710j = 0;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m90587k(C15887o.b bVar) {
        int i10;
        int i11 = bVar.f84313b;
        if (i11 == -2147483647 || (i10 = bVar.f84314c) == -1) {
            return;
        }
        C1072a c1072a = this.f94712l;
        if (c1072a != null && i10 == c1072a.f4679G && i11 == c1072a.f4680H && Objects.equals(bVar.f84312a, c1072a.f4704o)) {
            return;
        }
        C1072a c1072a2 = this.f94712l;
        C1072a c1072aM5454P = (c1072a2 == null ? new C1072a.b() : c1072a2.m5405b()).m5474j0(this.f94706f).m5461W(this.f94705e).m5489y0(bVar.f84312a).m5458T(bVar.f84314c).m5490z0(bVar.f84313b).m5478n0(this.f94703c).m5487w0(this.f94704d).m5454P();
        this.f94712l = c1072aM5454P;
        this.f94707g.mo72592a(c1072aM5454P);
    }
}
