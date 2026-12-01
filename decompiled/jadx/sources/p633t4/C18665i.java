package p633t4;

import androidx.media3.common.C1072a;
import com.p259uc.crashsdk.export.LogType;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11759a0;
import java.util.Arrays;
import java.util.Collections;
import p472m3.C15859a;
import p472m3.C15885n;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C18665i implements InterfaceC18673m {

    /* JADX INFO: renamed from: x */
    public static final byte[] f94666x = {CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 68, CommandCode.COMMAND_REQ_TEMP_TEST};

    /* JADX INFO: renamed from: a */
    public final boolean f94667a;

    /* JADX INFO: renamed from: b */
    public final C18613h0 f94668b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f94669c;

    /* JADX INFO: renamed from: d */
    public final String f94670d;

    /* JADX INFO: renamed from: e */
    public final int f94671e;

    /* JADX INFO: renamed from: f */
    public final String f94672f;

    /* JADX INFO: renamed from: g */
    public String f94673g;

    /* JADX INFO: renamed from: h */
    public InterfaceC15888o0 f94674h;

    /* JADX INFO: renamed from: i */
    public InterfaceC15888o0 f94675i;

    /* JADX INFO: renamed from: j */
    public int f94676j;

    /* JADX INFO: renamed from: k */
    public int f94677k;

    /* JADX INFO: renamed from: l */
    public int f94678l;

    /* JADX INFO: renamed from: m */
    public boolean f94679m;

    /* JADX INFO: renamed from: n */
    public boolean f94680n;

    /* JADX INFO: renamed from: o */
    public int f94681o;

    /* JADX INFO: renamed from: p */
    public int f94682p;

    /* JADX INFO: renamed from: q */
    public int f94683q;

    /* JADX INFO: renamed from: r */
    public boolean f94684r;

    /* JADX INFO: renamed from: s */
    public long f94685s;

    /* JADX INFO: renamed from: t */
    public int f94686t;

    /* JADX INFO: renamed from: u */
    public long f94687u;

    /* JADX INFO: renamed from: v */
    public InterfaceC15888o0 f94688v;

    /* JADX INFO: renamed from: w */
    public long f94689w;

    public C18665i(boolean z10, String str, int i10, String str2) {
        this.f94668b = new C18613h0(new byte[7]);
        this.f94669c = new C18615i0(Arrays.copyOf(f94666x, 10));
        this.f94681o = -1;
        this.f94682p = -1;
        this.f94685s = -9223372036854775807L;
        this.f94687u = -9223372036854775807L;
        this.f94667a = z10;
        this.f94670d = str;
        this.f94671e = i10;
        this.f94672f = str2;
        m90562s();
    }

    /* JADX INFO: renamed from: i */
    private boolean m90549i(C18615i0 c18615i0, byte[] bArr, int i10) {
        int iMin = Math.min(c18615i0.m90111a(), i10 - this.f94677k);
        c18615i0.m90128q(bArr, this.f94677k, iMin);
        int i11 = this.f94677k + iMin;
        this.f94677k = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m90550m(int i10) {
        return (i10 & 65526) == 65520;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94687u = -9223372036854775807L;
        m90560q();
    }

    /* JADX INFO: renamed from: b */
    public final void m90551b() {
        C18598a.m90016e(this.f94674h);
        C18643w0.m90423h(this.f94688v);
        C18643w0.m90423h(this.f94675i);
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) throws C17555d0 {
        m90551b();
        while (c18615i0.m90111a() > 0) {
            int i10 = this.f94676j;
            if (i10 == 0) {
                m90554j(c18615i0);
            } else if (i10 == 1) {
                m90552g(c18615i0);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (m90549i(c18615i0, this.f94668b.f94447a, this.f94679m ? 7 : 5)) {
                        m90557n();
                    }
                } else {
                    if (i10 != 4) {
                        C11759a0.m64510a();
                        return;
                    }
                    m90559p(c18615i0);
                }
            } else if (m90549i(c18615i0, this.f94669c.m90119f(), 10)) {
                m90558o();
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94687u = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94673g = dVar.m90613b();
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 1);
        this.f94674h = interfaceC15888o0Mo72503l;
        this.f94688v = interfaceC15888o0Mo72503l;
        if (!this.f94667a) {
            this.f94675i = new C15885n();
            return;
        }
        dVar.m90612a();
        InterfaceC15888o0 interfaceC15888o0Mo72503l2 = interfaceC15893r.mo72503l(dVar.m90614c(), 5);
        this.f94675i = interfaceC15888o0Mo72503l2;
        interfaceC15888o0Mo72503l2.mo72592a(new C1072a.b().m5474j0(dVar.m90613b()).m5461W(this.f94672f).m5489y0("application/id3").m5454P());
    }

    /* JADX INFO: renamed from: g */
    public final void m90552g(C18615i0 c18615i0) {
        if (c18615i0.m90111a() == 0) {
            return;
        }
        this.f94668b.f94447a[0] = c18615i0.m90119f()[c18615i0.m90120g()];
        this.f94668b.m90073p(2);
        int iM90065h = this.f94668b.m90065h(4);
        int i10 = this.f94682p;
        if (i10 != -1 && iM90065h != i10) {
            m90560q();
            return;
        }
        if (!this.f94680n) {
            this.f94680n = true;
            this.f94681o = this.f94683q;
            this.f94682p = iM90065h;
        }
        m90563t();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m90553h(C18615i0 c18615i0, int i10) {
        c18615i0.m90112a0(i10 + 1);
        if (!m90566w(c18615i0, this.f94668b.f94447a, 1)) {
            return false;
        }
        this.f94668b.m90073p(4);
        int iM90065h = this.f94668b.m90065h(1);
        int i11 = this.f94681o;
        if (i11 != -1 && iM90065h != i11) {
            return false;
        }
        if (this.f94682p != -1) {
            if (!m90566w(c18615i0, this.f94668b.f94447a, 1)) {
                return true;
            }
            this.f94668b.m90073p(2);
            if (this.f94668b.m90065h(4) != this.f94682p) {
                return false;
            }
            c18615i0.m90112a0(i10 + 2);
        }
        if (!m90566w(c18615i0, this.f94668b.f94447a, 4)) {
            return true;
        }
        this.f94668b.m90073p(14);
        int iM90065h2 = this.f94668b.m90065h(13);
        if (iM90065h2 < 7) {
            return false;
        }
        byte[] bArrM90119f = c18615i0.m90119f();
        int iM90121j = c18615i0.m90121j();
        int i12 = i10 + iM90065h2;
        if (i12 >= iM90121j) {
            return true;
        }
        byte b10 = bArrM90119f[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iM90121j) {
                return true;
            }
            return m90556l((byte) -1, bArrM90119f[i13]) && ((bArrM90119f[i13] & 8) >> 3) == iM90065h;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iM90121j) {
            return true;
        }
        if (bArrM90119f[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iM90121j || bArrM90119f[i15] == 51;
    }

    /* JADX INFO: renamed from: j */
    public final void m90554j(C18615i0 c18615i0) {
        byte[] bArrM90119f = c18615i0.m90119f();
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        while (iM90120g < iM90121j) {
            int i10 = iM90120g + 1;
            byte b10 = bArrM90119f[iM90120g];
            int i11 = b10 & 255;
            if (this.f94678l == 512 && m90556l((byte) -1, (byte) i11) && (this.f94680n || m90553h(c18615i0, iM90120g - 1))) {
                this.f94683q = (b10 & 8) >> 3;
                this.f94679m = (b10 & 1) == 0;
                if (this.f94680n) {
                    m90563t();
                } else {
                    m90561r();
                }
                c18615i0.m90112a0(i10);
                return;
            }
            int i12 = this.f94678l;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f94678l = LogType.UNEXP_OTHER;
            } else if (i13 == 511) {
                this.f94678l = 512;
            } else if (i13 == 836) {
                this.f94678l = 1024;
            } else if (i13 == 1075) {
                m90564u();
                c18615i0.m90112a0(i10);
                return;
            } else if (i12 != 256) {
                this.f94678l = 256;
            }
            iM90120g = i10;
        }
        c18615i0.m90112a0(iM90120g);
    }

    /* JADX INFO: renamed from: k */
    public long m90555k() {
        return this.f94685s;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m90556l(byte b10, byte b11) {
        return m90550m(((b10 & 255) << 8) | (b11 & 255));
    }

    /* JADX INFO: renamed from: n */
    public final void m90557n() throws C17555d0 {
        this.f94668b.m90073p(0);
        boolean z10 = this.f94684r;
        C18613h0 c18613h0 = this.f94668b;
        if (z10) {
            c18613h0.m90075r(10);
        } else {
            int i10 = 2;
            int iM90065h = c18613h0.m90065h(2) + 1;
            if (iM90065h != 2) {
                C18642w.m90344i("AdtsReader", "Detected audio object type: " + iM90065h + ", but assuming AAC LC.");
            } else {
                i10 = iM90065h;
            }
            this.f94668b.m90075r(5);
            byte[] bArrM81100a = C15859a.m81100a(i10, this.f94682p, this.f94668b.m90065h(3));
            C15859a.b bVarM81104e = C15859a.m81104e(bArrM81100a);
            C1072a c1072aM5454P = new C1072a.b().m5474j0(this.f94673g).m5461W(this.f94672f).m5489y0("audio/mp4a-latm").m5459U(bVarM81104e.f84140c).m5458T(bVarM81104e.f84139b).m5490z0(bVarM81104e.f84138a).m5475k0(Collections.singletonList(bArrM81100a)).m5478n0(this.f94670d).m5487w0(this.f94671e).m5454P();
            this.f94685s = 1024000000 / ((long) c1072aM5454P.f4680H);
            this.f94674h.mo72592a(c1072aM5454P);
            this.f94684r = true;
        }
        this.f94668b.m90075r(4);
        int iM90065h2 = this.f94668b.m90065h(13);
        int i11 = iM90065h2 - 7;
        if (this.f94679m) {
            i11 = iM90065h2 - 9;
        }
        m90565v(this.f94674h, this.f94685s, 0, i11);
    }

    /* JADX INFO: renamed from: o */
    public final void m90558o() {
        this.f94675i.m81268f(this.f94669c, 10);
        this.f94669c.m90112a0(6);
        m90565v(this.f94675i, 0L, 10, this.f94669c.m90095K() + 10);
    }

    /* JADX INFO: renamed from: p */
    public final void m90559p(C18615i0 c18615i0) {
        int iMin = Math.min(c18615i0.m90111a(), this.f94686t - this.f94677k);
        this.f94688v.m81268f(c18615i0, iMin);
        int i10 = this.f94677k + iMin;
        this.f94677k = i10;
        if (i10 == this.f94686t) {
            C18598a.m90018g(this.f94687u != -9223372036854775807L);
            this.f94688v.mo72593b(this.f94687u, 1, this.f94686t, 0, null);
            this.f94687u += this.f94689w;
            m90562s();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m90560q() {
        this.f94680n = false;
        m90562s();
    }

    /* JADX INFO: renamed from: r */
    public final void m90561r() {
        this.f94676j = 1;
        this.f94677k = 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m90562s() {
        this.f94676j = 0;
        this.f94677k = 0;
        this.f94678l = 256;
    }

    /* JADX INFO: renamed from: t */
    public final void m90563t() {
        this.f94676j = 3;
        this.f94677k = 0;
    }

    /* JADX INFO: renamed from: u */
    public final void m90564u() {
        this.f94676j = 2;
        this.f94677k = f94666x.length;
        this.f94686t = 0;
        this.f94669c.m90112a0(0);
    }

    /* JADX INFO: renamed from: v */
    public final void m90565v(InterfaceC15888o0 interfaceC15888o0, long j10, int i10, int i11) {
        this.f94676j = 4;
        this.f94677k = i10;
        this.f94688v = interfaceC15888o0;
        this.f94689w = j10;
        this.f94686t = i11;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m90566w(C18615i0 c18615i0, byte[] bArr, int i10) {
        if (c18615i0.m90111a() < i10) {
            return false;
        }
        c18615i0.m90128q(bArr, 0, i10);
        return true;
    }

    public C18665i(boolean z10, String str) {
        this(z10, null, 0, str);
    }
}
