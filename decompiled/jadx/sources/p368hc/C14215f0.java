package p368hc;

import java.io.IOException;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p754yb.C20603v;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: hc.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14215f0 {

    /* JADX INFO: renamed from: a */
    public final int f78407a;

    /* JADX INFO: renamed from: d */
    public boolean f78410d;

    /* JADX INFO: renamed from: e */
    public boolean f78411e;

    /* JADX INFO: renamed from: f */
    public boolean f78412f;

    /* JADX INFO: renamed from: b */
    public final C15697j0 f78408b = new C15697j0(0);

    /* JADX INFO: renamed from: g */
    public long f78413g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f78414h = -9223372036854775807L;

    /* JADX INFO: renamed from: i */
    public long f78415i = -9223372036854775807L;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f78409c = new C15681b0();

    public C14215f0(int i10) {
        this.f78407a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m74726a(InterfaceC20590i interfaceC20590i) {
        this.f78409c.m80431M(C15703m0.f83827f);
        this.f78410d = true;
        interfaceC20590i.mo97090d();
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public long m74727b() {
        return this.f78415i;
    }

    /* JADX INFO: renamed from: c */
    public C15697j0 m74728c() {
        return this.f78408b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m74729d() {
        return this.f78410d;
    }

    /* JADX INFO: renamed from: e */
    public int m74730e(InterfaceC20590i interfaceC20590i, C20603v c20603v, int i10) throws IOException {
        if (i10 <= 0) {
            return m74726a(interfaceC20590i);
        }
        if (!this.f78412f) {
            return m74733h(interfaceC20590i, c20603v, i10);
        }
        if (this.f78414h == -9223372036854775807L) {
            return m74726a(interfaceC20590i);
        }
        if (!this.f78411e) {
            return m74731f(interfaceC20590i, c20603v, i10);
        }
        long j10 = this.f78413g;
        if (j10 == -9223372036854775807L) {
            return m74726a(interfaceC20590i);
        }
        long jM80554b = this.f78408b.m80554b(this.f78414h) - this.f78408b.m80554b(j10);
        this.f78415i = jM80554b;
        if (jM80554b < 0) {
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Invalid duration: ");
            sb2.append(jM80554b);
            sb2.append(". Using TIME_UNSET instead.");
            C15710s.m80717i("TsDurationReader", sb2.toString());
            this.f78415i = -9223372036854775807L;
        }
        return m74726a(interfaceC20590i);
    }

    /* JADX INFO: renamed from: f */
    public final int m74731f(InterfaceC20590i interfaceC20590i, C20603v c20603v, int i10) throws IOException {
        int iMin = (int) Math.min(this.f78407a, interfaceC20590i.getLength());
        long j10 = 0;
        if (interfaceC20590i.getPosition() != j10) {
            c20603v.f101369a = j10;
            return 1;
        }
        this.f78409c.m80430L(iMin);
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97096k(this.f78409c.m80439d(), 0, iMin);
        this.f78413g = m74732g(this.f78409c, i10);
        this.f78411e = true;
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final long m74732g(C15681b0 c15681b0, int i10) {
        int iM80441f = c15681b0.m80441f();
        for (int iM80440e = c15681b0.m80440e(); iM80440e < iM80441f; iM80440e++) {
            if (c15681b0.m80439d()[iM80440e] == 71) {
                long jM74793c = C14223j0.m74793c(c15681b0, iM80440e, i10);
                if (jM74793c != -9223372036854775807L) {
                    return jM74793c;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public final int m74733h(InterfaceC20590i interfaceC20590i, C20603v c20603v, int i10) throws IOException {
        long length = interfaceC20590i.getLength();
        int iMin = (int) Math.min(this.f78407a, length);
        long j10 = length - ((long) iMin);
        if (interfaceC20590i.getPosition() != j10) {
            c20603v.f101369a = j10;
            return 1;
        }
        this.f78409c.m80430L(iMin);
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97096k(this.f78409c.m80439d(), 0, iMin);
        this.f78414h = m74734i(this.f78409c, i10);
        this.f78412f = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final long m74734i(C15681b0 c15681b0, int i10) {
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        for (int i11 = iM80441f - 188; i11 >= iM80440e; i11--) {
            if (C14223j0.m74792b(c15681b0.m80439d(), iM80440e, iM80441f, i11)) {
                long jM74793c = C14223j0.m74793c(c15681b0, i11, i10);
                if (jM74793c != -9223372036854775807L) {
                    return jM74793c;
                }
            }
        }
        return -9223372036854775807L;
    }
}
