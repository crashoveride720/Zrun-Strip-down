package p633t4;

import androidx.media3.common.C1072a;
import com.qix.library.command.CommandCode;
import p472m3.C15863c;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C18659f implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final C18613h0 f94629a;

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94630b;

    /* JADX INFO: renamed from: c */
    public final String f94631c;

    /* JADX INFO: renamed from: d */
    public final int f94632d;

    /* JADX INFO: renamed from: e */
    public final String f94633e;

    /* JADX INFO: renamed from: f */
    public String f94634f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15888o0 f94635g;

    /* JADX INFO: renamed from: h */
    public int f94636h;

    /* JADX INFO: renamed from: i */
    public int f94637i;

    /* JADX INFO: renamed from: j */
    public boolean f94638j;

    /* JADX INFO: renamed from: k */
    public boolean f94639k;

    /* JADX INFO: renamed from: l */
    public long f94640l;

    /* JADX INFO: renamed from: m */
    public C1072a f94641m;

    /* JADX INFO: renamed from: n */
    public int f94642n;

    /* JADX INFO: renamed from: o */
    public long f94643o;

    public C18659f(String str, int i10, String str2) {
        C18613h0 c18613h0 = new C18613h0(new byte[16]);
        this.f94629a = c18613h0;
        this.f94630b = new C18615i0(c18613h0.f94447a);
        this.f94636h = 0;
        this.f94637i = 0;
        this.f94638j = false;
        this.f94639k = false;
        this.f94643o = -9223372036854775807L;
        this.f94631c = str;
        this.f94632d = i10;
        this.f94633e = str2;
    }

    /* JADX INFO: renamed from: b */
    private boolean m90533b(C18615i0 c18615i0, byte[] bArr, int i10) {
        int iMin = Math.min(c18615i0.m90111a(), i10 - this.f94637i);
        c18615i0.m90128q(bArr, this.f94637i, iMin);
        int i11 = this.f94637i + iMin;
        this.f94637i = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: g */
    private void m90534g() {
        this.f94629a.m90073p(0);
        C15863c.c cVarM81125g = C15863c.m81125g(this.f94629a);
        C1072a c1072a = this.f94641m;
        if (c1072a == null || cVarM81125g.f84168c != c1072a.f4679G || cVarM81125g.f84167b != c1072a.f4680H || !"audio/ac4".equals(c1072a.f4704o)) {
            C1072a c1072aM5454P = new C1072a.b().m5474j0(this.f94634f).m5461W(this.f94633e).m5489y0("audio/ac4").m5458T(cVarM81125g.f84168c).m5490z0(cVarM81125g.f84167b).m5478n0(this.f94631c).m5487w0(this.f94632d).m5454P();
            this.f94641m = c1072aM5454P;
            this.f94635g.mo72592a(c1072aM5454P);
        }
        this.f94642n = cVarM81125g.f84169d;
        this.f94640l = (((long) cVarM81125g.f84170e) * 1000000) / ((long) this.f94641m.f4680H);
    }

    /* JADX INFO: renamed from: h */
    private boolean m90535h(C18615i0 c18615i0) {
        while (true) {
            if (c18615i0.m90111a() <= 0) {
                return false;
            }
            if (this.f94638j) {
                int iM90096L = c18615i0.m90096L();
                this.f94638j = iM90096L == 172;
                if (iM90096L == 64 || iM90096L == 65) {
                    this.f94639k = iM90096L == 65;
                    return true;
                }
            } else {
                this.f94638j = c18615i0.m90096L() == 172;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94636h = 0;
        this.f94637i = 0;
        this.f94638j = false;
        this.f94639k = false;
        this.f94643o = -9223372036854775807L;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        C18598a.m90020i(this.f94635g);
        while (c18615i0.m90111a() > 0) {
            int i10 = this.f94636h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(c18615i0.m90111a(), this.f94642n - this.f94637i);
                        this.f94635g.m81268f(c18615i0, iMin);
                        int i11 = this.f94637i + iMin;
                        this.f94637i = i11;
                        if (i11 == this.f94642n) {
                            C18598a.m90018g(this.f94643o != -9223372036854775807L);
                            this.f94635g.mo72593b(this.f94643o, 1, this.f94642n, 0, null);
                            this.f94643o += this.f94640l;
                            this.f94636h = 0;
                        }
                    }
                } else if (m90533b(c18615i0, this.f94630b.m90119f(), 16)) {
                    m90534g();
                    this.f94630b.m90112a0(0);
                    this.f94635g.m81268f(this.f94630b, 16);
                    this.f94636h = 2;
                }
            } else if (m90535h(c18615i0)) {
                this.f94636h = 1;
                this.f94630b.m90119f()[0] = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
                this.f94630b.m90119f()[1] = (byte) (this.f94639k ? 65 : 64);
                this.f94637i = 2;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94643o = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94634f = dVar.m90613b();
        this.f94635g = interfaceC15893r.mo72503l(dVar.m90614c(), 1);
    }

    public C18659f(String str) {
        this(null, 0, str);
    }
}
