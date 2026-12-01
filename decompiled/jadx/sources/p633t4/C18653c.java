package p633t4;

import androidx.media3.common.C1072a;
import java.util.Objects;
import p472m3.C15861b;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18653c implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final C18613h0 f94585a;

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94586b;

    /* JADX INFO: renamed from: c */
    public final String f94587c;

    /* JADX INFO: renamed from: d */
    public final int f94588d;

    /* JADX INFO: renamed from: e */
    public final String f94589e;

    /* JADX INFO: renamed from: f */
    public String f94590f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15888o0 f94591g;

    /* JADX INFO: renamed from: h */
    public int f94592h;

    /* JADX INFO: renamed from: i */
    public int f94593i;

    /* JADX INFO: renamed from: j */
    public boolean f94594j;

    /* JADX INFO: renamed from: k */
    public long f94595k;

    /* JADX INFO: renamed from: l */
    public C1072a f94596l;

    /* JADX INFO: renamed from: m */
    public int f94597m;

    /* JADX INFO: renamed from: n */
    public long f94598n;

    public C18653c(String str, int i10, String str2) {
        C18613h0 c18613h0 = new C18613h0(new byte[128]);
        this.f94585a = c18613h0;
        this.f94586b = new C18615i0(c18613h0.f94447a);
        this.f94592h = 0;
        this.f94598n = -9223372036854775807L;
        this.f94587c = str;
        this.f94588d = i10;
        this.f94589e = str2;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94592h = 0;
        this.f94593i = 0;
        this.f94594j = false;
        this.f94598n = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m90514b(C18615i0 c18615i0, byte[] bArr, int i10) {
        int iMin = Math.min(c18615i0.m90111a(), i10 - this.f94593i);
        c18615i0.m90128q(bArr, this.f94593i, iMin);
        int i11 = this.f94593i + iMin;
        this.f94593i = i11;
        return i11 == i10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        C18598a.m90020i(this.f94591g);
        while (c18615i0.m90111a() > 0) {
            int i10 = this.f94592h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(c18615i0.m90111a(), this.f94597m - this.f94593i);
                        this.f94591g.m81268f(c18615i0, iMin);
                        int i11 = this.f94593i + iMin;
                        this.f94593i = i11;
                        if (i11 == this.f94597m) {
                            C18598a.m90018g(this.f94598n != -9223372036854775807L);
                            this.f94591g.mo72593b(this.f94598n, 1, this.f94597m, 0, null);
                            this.f94598n += this.f94595k;
                            this.f94592h = 0;
                        }
                    }
                } else if (m90514b(c18615i0, this.f94586b.m90119f(), 128)) {
                    m90519g();
                    this.f94586b.m90112a0(0);
                    this.f94591g.m81268f(this.f94586b, 128);
                    this.f94592h = 2;
                }
            } else if (m90520h(c18615i0)) {
                this.f94592h = 1;
                this.f94586b.m90119f()[0] = 11;
                this.f94586b.m90119f()[1] = 119;
                this.f94593i = 2;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94598n = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94590f = dVar.m90613b();
        this.f94591g = interfaceC15893r.mo72503l(dVar.m90614c(), 1);
    }

    /* JADX INFO: renamed from: g */
    public final void m90519g() {
        this.f94585a.m90073p(0);
        C15861b.b bVarM81111f = C15861b.m81111f(this.f94585a);
        C1072a c1072a = this.f94596l;
        if (c1072a == null || bVarM81111f.f84151d != c1072a.f4679G || bVarM81111f.f84150c != c1072a.f4680H || !Objects.equals(bVarM81111f.f84148a, c1072a.f4704o)) {
            C1072a.b bVarM5484t0 = new C1072a.b().m5474j0(this.f94590f).m5461W(this.f94589e).m5489y0(bVarM81111f.f84148a).m5458T(bVarM81111f.f84151d).m5490z0(bVarM81111f.f84150c).m5478n0(this.f94587c).m5487w0(this.f94588d).m5484t0(bVarM81111f.f84154g);
            if ("audio/ac3".equals(bVarM81111f.f84148a)) {
                bVarM5484t0.m5457S(bVarM81111f.f84154g);
            }
            C1072a c1072aM5454P = bVarM5484t0.m5454P();
            this.f94596l = c1072aM5454P;
            this.f94591g.mo72592a(c1072aM5454P);
        }
        this.f94597m = bVarM81111f.f84152e;
        this.f94595k = (((long) bVarM81111f.f84153f) * 1000000) / ((long) this.f94596l.f4680H);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m90520h(C18615i0 c18615i0) {
        while (true) {
            if (c18615i0.m90111a() <= 0) {
                return false;
            }
            if (this.f94594j) {
                int iM90096L = c18615i0.m90096L();
                if (iM90096L == 119) {
                    this.f94594j = false;
                    return true;
                }
                this.f94594j = iM90096L == 11;
            } else {
                this.f94594j = c18615i0.m90096L() == 11;
            }
        }
    }

    public C18653c(String str) {
        this(null, 0, str);
    }
}
