package p633t4;

import java.io.IOException;
import p472m3.C15876i0;
import p472m3.InterfaceC15891q;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18666i0 {

    /* JADX INFO: renamed from: a */
    public final int f94690a;

    /* JADX INFO: renamed from: d */
    public boolean f94693d;

    /* JADX INFO: renamed from: e */
    public boolean f94694e;

    /* JADX INFO: renamed from: f */
    public boolean f94695f;

    /* JADX INFO: renamed from: b */
    public final C18627o0 f94691b = new C18627o0(0);

    /* JADX INFO: renamed from: g */
    public long f94696g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f94697h = -9223372036854775807L;

    /* JADX INFO: renamed from: i */
    public long f94698i = -9223372036854775807L;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f94692c = new C18615i0();

    public C18666i0(int i10) {
        this.f94690a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m90567a(InterfaceC15891q interfaceC15891q) {
        this.f94692c.m90108X(C18643w0.f94552f);
        this.f94693d = true;
        interfaceC15891q.mo81219d();
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public long m90568b() {
        return this.f94698i;
    }

    /* JADX INFO: renamed from: c */
    public C18627o0 m90569c() {
        return this.f94691b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m90570d() {
        return this.f94693d;
    }

    /* JADX INFO: renamed from: e */
    public int m90571e(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0, int i10) throws IOException {
        if (i10 <= 0) {
            return m90567a(interfaceC15891q);
        }
        if (!this.f94695f) {
            return m90574h(interfaceC15891q, c15876i0, i10);
        }
        if (this.f94697h == -9223372036854775807L) {
            return m90567a(interfaceC15891q);
        }
        if (!this.f94694e) {
            return m90572f(interfaceC15891q, c15876i0, i10);
        }
        long j10 = this.f94696g;
        if (j10 == -9223372036854775807L) {
            return m90567a(interfaceC15891q);
        }
        this.f94698i = this.f94691b.m90227c(this.f94697h) - this.f94691b.m90226b(j10);
        return m90567a(interfaceC15891q);
    }

    /* JADX INFO: renamed from: f */
    public final int m90572f(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0, int i10) throws IOException {
        int iMin = (int) Math.min(this.f94690a, interfaceC15891q.getLength());
        long j10 = 0;
        if (interfaceC15891q.getPosition() != j10) {
            c15876i0.f84255a = j10;
            return 1;
        }
        this.f94692c.m90107W(iMin);
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81226k(this.f94692c.m90119f(), 0, iMin);
        this.f94696g = m90573g(this.f94692c, i10);
        this.f94694e = true;
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final long m90573g(C18615i0 c18615i0, int i10) {
        int iM90121j = c18615i0.m90121j();
        for (int iM90120g = c18615i0.m90120g(); iM90120g < iM90121j; iM90120g++) {
            if (c18615i0.m90119f()[iM90120g] == 71) {
                long jM90618c = C18674m0.m90618c(c18615i0, iM90120g, i10);
                if (jM90618c != -9223372036854775807L) {
                    return jM90618c;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public final int m90574h(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0, int i10) throws IOException {
        long length = interfaceC15891q.getLength();
        int iMin = (int) Math.min(this.f94690a, length);
        long j10 = length - ((long) iMin);
        if (interfaceC15891q.getPosition() != j10) {
            c15876i0.f84255a = j10;
            return 1;
        }
        this.f94692c.m90107W(iMin);
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81226k(this.f94692c.m90119f(), 0, iMin);
        this.f94697h = m90575i(this.f94692c, i10);
        this.f94695f = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final long m90575i(C18615i0 c18615i0, int i10) {
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        for (int i11 = iM90121j - 188; i11 >= iM90120g; i11--) {
            if (C18674m0.m90617b(c18615i0.m90119f(), iM90120g, iM90121j, i11)) {
                long jM90618c = C18674m0.m90618c(c18615i0, i11, i10);
                if (jM90618c != -9223372036854775807L) {
                    return jM90618c;
                }
            }
        }
        return -9223372036854775807L;
    }
}
