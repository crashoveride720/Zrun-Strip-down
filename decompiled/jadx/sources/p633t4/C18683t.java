package p633t4;

import androidx.media3.common.C1072a;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11759a0;
import p472m3.C15870f0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.t */
/* JADX INFO: loaded from: classes.dex */
public final class C18683t implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f94931a;

    /* JADX INFO: renamed from: b */
    public final C15870f0.a f94932b;

    /* JADX INFO: renamed from: c */
    public final String f94933c;

    /* JADX INFO: renamed from: d */
    public final int f94934d;

    /* JADX INFO: renamed from: e */
    public final String f94935e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15888o0 f94936f;

    /* JADX INFO: renamed from: g */
    public String f94937g;

    /* JADX INFO: renamed from: h */
    public int f94938h;

    /* JADX INFO: renamed from: i */
    public int f94939i;

    /* JADX INFO: renamed from: j */
    public boolean f94940j;

    /* JADX INFO: renamed from: k */
    public boolean f94941k;

    /* JADX INFO: renamed from: l */
    public long f94942l;

    /* JADX INFO: renamed from: m */
    public int f94943m;

    /* JADX INFO: renamed from: n */
    public long f94944n;

    public C18683t(String str, int i10, String str2) {
        this.f94938h = 0;
        C18615i0 c18615i0 = new C18615i0(4);
        this.f94931a = c18615i0;
        c18615i0.m90119f()[0] = -1;
        this.f94932b = new C15870f0.a();
        this.f94944n = -9223372036854775807L;
        this.f94933c = str;
        this.f94934d = i10;
        this.f94935e = str2;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94938h = 0;
        this.f94939i = 0;
        this.f94941k = false;
        this.f94944n = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public final void m90674b(C18615i0 c18615i0) {
        byte[] bArrM90119f = c18615i0.m90119f();
        int iM90121j = c18615i0.m90121j();
        for (int iM90120g = c18615i0.m90120g(); iM90120g < iM90121j; iM90120g++) {
            byte b10 = bArrM90119f[iM90120g];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f94941k && (b10 & CommandCode.COMMAND_RET_CHATAI) == 224;
            this.f94941k = z10;
            if (z11) {
                c18615i0.m90112a0(iM90120g + 1);
                this.f94941k = false;
                this.f94931a.m90119f()[1] = bArrM90119f[iM90120g];
                this.f94939i = 2;
                this.f94938h = 1;
                return;
            }
        }
        c18615i0.m90112a0(iM90121j);
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        C18598a.m90020i(this.f94936f);
        while (c18615i0.m90111a() > 0) {
            int i10 = this.f94938h;
            if (i10 == 0) {
                m90674b(c18615i0);
            } else if (i10 == 1) {
                m90676h(c18615i0);
            } else {
                if (i10 != 2) {
                    C11759a0.m64510a();
                    return;
                }
                m90675g(c18615i0);
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94944n = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94937g = dVar.m90613b();
        this.f94936f = interfaceC15893r.mo72503l(dVar.m90614c(), 1);
    }

    /* JADX INFO: renamed from: g */
    public final void m90675g(C18615i0 c18615i0) {
        int iMin = Math.min(c18615i0.m90111a(), this.f94943m - this.f94939i);
        this.f94936f.m81268f(c18615i0, iMin);
        int i10 = this.f94939i + iMin;
        this.f94939i = i10;
        if (i10 < this.f94943m) {
            return;
        }
        C18598a.m90018g(this.f94944n != -9223372036854775807L);
        this.f94936f.mo72593b(this.f94944n, 1, this.f94943m, 0, null);
        this.f94944n += this.f94942l;
        this.f94939i = 0;
        this.f94938h = 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m90676h(C18615i0 c18615i0) {
        int iMin = Math.min(c18615i0.m90111a(), 4 - this.f94939i);
        c18615i0.m90128q(this.f94931a.m90119f(), this.f94939i, iMin);
        int i10 = this.f94939i + iMin;
        this.f94939i = i10;
        if (i10 < 4) {
            return;
        }
        this.f94931a.m90112a0(0);
        if (!this.f94932b.m81198a(this.f94931a.m90132u())) {
            this.f94939i = 0;
            this.f94938h = 1;
            return;
        }
        C15870f0.a aVar = this.f94932b;
        this.f94943m = aVar.f84236c;
        if (!this.f94940j) {
            this.f94942l = (((long) aVar.f84240g) * 1000000) / ((long) aVar.f84237d);
            this.f94936f.mo72592a(new C1072a.b().m5474j0(this.f94937g).m5461W(this.f94935e).m5489y0(this.f94932b.f84235b).m5479o0(4096).m5458T(this.f94932b.f84238e).m5490z0(this.f94932b.f84237d).m5478n0(this.f94933c).m5487w0(this.f94934d).m5454P());
            this.f94940j = true;
        }
        this.f94931a.m90112a0(0);
        this.f94936f.m81268f(this.f94931a, 4);
        this.f94938h = 2;
    }

    public C18683t(String str) {
        this(null, 0, str);
    }
}
