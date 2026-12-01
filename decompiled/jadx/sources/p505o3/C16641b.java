package p505o3;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.C1072a;
import com.baidu.p057b.p058a.C3531m;
import java.io.IOException;
import java.util.ArrayList;
import kg.AbstractC15379l1;
import p405j4.C14754t;
import p405j4.InterfaceC14753s;
import p472m3.C15872g0;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p567q2.C17549a0;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;

/* JADX INFO: renamed from: o3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C16641b implements InterfaceC15889p {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f86489a;

    /* JADX INFO: renamed from: b */
    public final c f86490b;

    /* JADX INFO: renamed from: c */
    public final boolean f86491c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC14753s.a f86492d;

    /* JADX INFO: renamed from: e */
    public int f86493e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15893r f86494f;

    /* JADX INFO: renamed from: g */
    public C16642c f86495g;

    /* JADX INFO: renamed from: h */
    public long f86496h;

    /* JADX INFO: renamed from: i */
    public C16644e[] f86497i;

    /* JADX INFO: renamed from: j */
    public long f86498j;

    /* JADX INFO: renamed from: k */
    public C16644e f86499k;

    /* JADX INFO: renamed from: l */
    public int f86500l;

    /* JADX INFO: renamed from: m */
    public long f86501m;

    /* JADX INFO: renamed from: n */
    public long f86502n;

    /* JADX INFO: renamed from: o */
    public int f86503o;

    /* JADX INFO: renamed from: p */
    public boolean f86504p;

    /* JADX INFO: renamed from: o3.b$b */
    public class b implements InterfaceC15878j0 {

        /* JADX INFO: renamed from: a */
        public final long f86505a;

        public b(long j10) {
            this.f86505a = j10;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: b */
        public InterfaceC15878j0.a mo72628b(long j10) {
            InterfaceC15878j0.a aVarM83439i = C16641b.this.f86497i[0].m83439i(j10);
            for (int i10 = 1; i10 < C16641b.this.f86497i.length; i10++) {
                InterfaceC15878j0.a aVarM83439i2 = C16641b.this.f86497i[i10].m83439i(j10);
                if (aVarM83439i2.f84263a.f84269b < aVarM83439i.f84263a.f84269b) {
                    aVarM83439i = aVarM83439i2;
                }
            }
            return aVarM83439i;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: d */
        public boolean mo72629d() {
            return true;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: f */
        public long mo72506f() {
            return this.f86505a;
        }
    }

    /* JADX INFO: renamed from: o3.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int f86507a;

        /* JADX INFO: renamed from: b */
        public int f86508b;

        /* JADX INFO: renamed from: c */
        public int f86509c;

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public void m83424a(C18615i0 c18615i0) {
            this.f86507a = c18615i0.m90136y();
            this.f86508b = c18615i0.m90136y();
            this.f86509c = 0;
        }

        /* JADX INFO: renamed from: b */
        public void m83425b(C18615i0 c18615i0) throws C17555d0 {
            m83424a(c18615i0);
            if (this.f86507a == 1414744396) {
                this.f86509c = c18615i0.m90136y();
            } else {
                throw C17555d0.m85644a("LIST expected, found: " + this.f86507a, null);
            }
        }
    }

    public C16641b(int i10, InterfaceC14753s.a aVar) {
        this.f86492d = aVar;
        this.f86491c = (i10 & 1) == 0;
        this.f86489a = new C18615i0(12);
        this.f86490b = new c();
        this.f86494f = new C15872g0();
        this.f86497i = new C16644e[0];
        this.f86501m = -1L;
        this.f86502n = -1L;
        this.f86500l = -1;
        this.f86496h = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: c */
    public static void m83416c(InterfaceC15891q interfaceC15891q) throws IOException {
        if ((interfaceC15891q.getPosition() & 1) == 1) {
            interfaceC15891q.mo81224i(1);
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f86498j = -1L;
        this.f86499k = null;
        for (C16644e c16644e : this.f86497i) {
            c16644e.m83445o(j10);
        }
        if (j10 != 0) {
            this.f86493e = 6;
        } else if (this.f86497i.length == 0) {
            this.f86493e = 0;
        } else {
            this.f86493e = 3;
        }
    }

    /* JADX INFO: renamed from: d */
    public final C16644e m83417d(int i10) {
        for (C16644e c16644e : this.f86497i) {
            if (c16644e.m83440j(i10)) {
                return c16644e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m83418e(C18615i0 c18615i0) throws IOException {
        C16645f c16645fM83447c = C16645f.m83447c(1819436136, c18615i0);
        if (c16645fM83447c.getType() != 1819436136) {
            throw C17555d0.m85644a("Unexpected header list type " + c16645fM83447c.getType(), null);
        }
        C16642c c16642c = (C16642c) c16645fM83447c.m83448b(C16642c.class);
        if (c16642c == null) {
            throw C17555d0.m85644a("AviHeader not found", null);
        }
        this.f86495g = c16642c;
        this.f86496h = ((long) c16642c.f86512c) * ((long) c16642c.f86510a);
        ArrayList arrayList = new ArrayList();
        AbstractC15379l1<InterfaceC16640a> it = c16645fM83447c.f86535a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            InterfaceC16640a next = it.next();
            if (next.getType() == 1819440243) {
                int i11 = i10 + 1;
                C16644e c16644eM83421m = m83421m((C16645f) next, i10);
                if (c16644eM83421m != null) {
                    arrayList.add(c16644eM83421m);
                }
                i10 = i11;
            }
        }
        this.f86497i = (C16644e[]) arrayList.toArray(new C16644e[0]);
        this.f86494f.mo72500j();
    }

    /* JADX INFO: renamed from: f */
    public final void m83419f(C18615i0 c18615i0) {
        int i10;
        long jM83420h = m83420h(c18615i0);
        while (true) {
            if (c18615i0.m90111a() < 16) {
                break;
            }
            int iM90136y = c18615i0.m90136y();
            int iM90136y2 = c18615i0.m90136y();
            long jM90136y = ((long) c18615i0.m90136y()) + jM83420h;
            c18615i0.m90114b0(4);
            C16644e c16644eM83417d = m83417d(iM90136y);
            if (c16644eM83417d != null) {
                c16644eM83417d.m83433b(jM90136y, (iM90136y2 & 16) == 16);
            }
        }
        for (C16644e c16644e : this.f86497i) {
            c16644e.m83434c();
        }
        this.f86504p = true;
        int length = this.f86497i.length;
        InterfaceC15893r interfaceC15893r = this.f86494f;
        if (length == 0) {
            interfaceC15893r.mo72505u(new InterfaceC15878j0.b(this.f86496h));
        } else {
            interfaceC15893r.mo72505u(new b(this.f86496h));
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f86493e = 0;
        if (this.f86491c) {
            interfaceC15893r = new C14754t(interfaceC15893r, this.f86492d);
        }
        this.f86494f = interfaceC15893r;
        this.f86498j = -1L;
    }

    /* JADX INFO: renamed from: h */
    public final long m83420h(C18615i0 c18615i0) {
        if (c18615i0.m90111a() < 16) {
            return 0L;
        }
        int iM90120g = c18615i0.m90120g();
        c18615i0.m90114b0(8);
        long jM90136y = c18615i0.m90136y();
        long j10 = this.f86501m;
        long j11 = jM90136y <= j10 ? j10 + 8 : 0L;
        c18615i0.m90112a0(iM90120g);
        return j11;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.mo81226k(this.f86489a.m90119f(), 0, 12);
        this.f86489a.m90112a0(0);
        if (this.f86489a.m90136y() != 1179011410) {
            return false;
        }
        this.f86489a.m90114b0(4);
        return this.f86489a.m90136y() == 541677121;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        if (m83423o(interfaceC15891q, c15876i0)) {
            return 1;
        }
        switch (this.f86493e) {
            case 0:
                if (!mo71443i(interfaceC15891q)) {
                    throw C17555d0.m85644a("AVI Header List not found", null);
                }
                interfaceC15891q.mo81224i(12);
                this.f86493e = 1;
                return 0;
            case 1:
                interfaceC15891q.readFully(this.f86489a.m90119f(), 0, 12);
                this.f86489a.m90112a0(0);
                this.f86490b.m83425b(this.f86489a);
                c cVar = this.f86490b;
                if (cVar.f86509c == 1819436136) {
                    this.f86500l = cVar.f86508b;
                    this.f86493e = 2;
                    return 0;
                }
                throw C17555d0.m85644a("hdrl expected, found: " + this.f86490b.f86509c, null);
            case 2:
                int i10 = this.f86500l - 4;
                C18615i0 c18615i0 = new C18615i0(i10);
                interfaceC15891q.readFully(c18615i0.m90119f(), 0, i10);
                m83418e(c18615i0);
                this.f86493e = 3;
                return 0;
            case 3:
                if (this.f86501m != -1) {
                    long position = interfaceC15891q.getPosition();
                    long j10 = this.f86501m;
                    if (position != j10) {
                        this.f86498j = j10;
                        return 0;
                    }
                }
                interfaceC15891q.mo81226k(this.f86489a.m90119f(), 0, 12);
                interfaceC15891q.mo81219d();
                this.f86489a.m90112a0(0);
                this.f86490b.m83424a(this.f86489a);
                int iM90136y = this.f86489a.m90136y();
                int i11 = this.f86490b.f86507a;
                if (i11 == 1179011410) {
                    interfaceC15891q.mo81224i(12);
                    return 0;
                }
                if (i11 != 1414744396 || iM90136y != 1769369453) {
                    this.f86498j = interfaceC15891q.getPosition() + ((long) this.f86490b.f86508b) + 8;
                    return 0;
                }
                long position2 = interfaceC15891q.getPosition();
                this.f86501m = position2;
                this.f86502n = position2 + ((long) this.f86490b.f86508b) + 8;
                if (!this.f86504p) {
                    if (((C16642c) C18598a.m90016e(this.f86495g)).m83427a()) {
                        this.f86493e = 4;
                        this.f86498j = this.f86502n;
                        return 0;
                    }
                    this.f86494f.mo72505u(new InterfaceC15878j0.b(this.f86496h));
                    this.f86504p = true;
                }
                this.f86498j = interfaceC15891q.getPosition() + 12;
                this.f86493e = 6;
                return 0;
            case 4:
                interfaceC15891q.readFully(this.f86489a.m90119f(), 0, 8);
                this.f86489a.m90112a0(0);
                int iM90136y2 = this.f86489a.m90136y();
                int iM90136y3 = this.f86489a.m90136y();
                if (iM90136y2 == 829973609) {
                    this.f86493e = 5;
                    this.f86503o = iM90136y3;
                } else {
                    this.f86498j = interfaceC15891q.getPosition() + ((long) iM90136y3);
                }
                return 0;
            case 5:
                C18615i0 c18615i1 = new C18615i0(this.f86503o);
                interfaceC15891q.readFully(c18615i1.m90119f(), 0, this.f86503o);
                m83419f(c18615i1);
                this.f86493e = 6;
                this.f86498j = this.f86501m;
                return 0;
            case 6:
                return m83422n(interfaceC15891q);
            default:
                C3531m.m15300a();
                return 0;
        }
    }

    /* JADX INFO: renamed from: m */
    public final C16644e m83421m(C16645f c16645f, int i10) {
        C16643d c16643d = (C16643d) c16645f.m83448b(C16643d.class);
        C16646g c16646g = (C16646g) c16645f.m83448b(C16646g.class);
        if (c16643d == null) {
            C18642w.m90344i("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (c16646g == null) {
            C18642w.m90344i("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jM83429a = c16643d.m83429a();
        C1072a c1072a = c16646g.f86537a;
        C1072a.b bVarM5405b = c1072a.m5405b();
        bVarM5405b.m5473i0(i10);
        int i11 = c16643d.f86519f;
        if (i11 != 0) {
            bVarM5405b.m5479o0(i11);
        }
        C16647h c16647h = (C16647h) c16645f.m83448b(C16647h.class);
        if (c16647h != null) {
            bVarM5405b.m5476l0(c16647h.f86538a);
        }
        int iM85621j = C17549a0.m85621j(c1072a.f4704o);
        if (iM85621j != 1 && iM85621j != 2) {
            return null;
        }
        InterfaceC15888o0 interfaceC15888o0Mo72503l = this.f86494f.mo72503l(i10, iM85621j);
        interfaceC15888o0Mo72503l.mo72592a(bVarM5405b.m5454P());
        interfaceC15888o0Mo72503l.m81266d(jM83429a);
        this.f86496h = Math.max(this.f86496h, jM83429a);
        return new C16644e(i10, c16643d, interfaceC15888o0Mo72503l);
    }

    /* JADX INFO: renamed from: n */
    public final int m83422n(InterfaceC15891q interfaceC15891q) throws IOException {
        if (interfaceC15891q.getPosition() >= this.f86502n) {
            return -1;
        }
        C16644e c16644e = this.f86499k;
        if (c16644e == null) {
            m83416c(interfaceC15891q);
            interfaceC15891q.mo81226k(this.f86489a.m90119f(), 0, 12);
            this.f86489a.m90112a0(0);
            int iM90136y = this.f86489a.m90136y();
            C18615i0 c18615i0 = this.f86489a;
            if (iM90136y == 1414744396) {
                c18615i0.m90112a0(8);
                interfaceC15891q.mo81224i(this.f86489a.m90136y() != 1769369453 ? 8 : 12);
                interfaceC15891q.mo81219d();
                return 0;
            }
            int iM90136y2 = c18615i0.m90136y();
            if (iM90136y == 1263424842) {
                this.f86498j = interfaceC15891q.getPosition() + ((long) iM90136y2) + 8;
                return 0;
            }
            interfaceC15891q.mo81224i(8);
            interfaceC15891q.mo81219d();
            C16644e c16644eM83417d = m83417d(iM90136y);
            if (c16644eM83417d == null) {
                this.f86498j = interfaceC15891q.getPosition() + ((long) iM90136y2);
                return 0;
            }
            c16644eM83417d.m83444n(iM90136y2);
            this.f86499k = c16644eM83417d;
        } else if (c16644e.m83443m(interfaceC15891q)) {
            this.f86499k = null;
        }
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m83423o(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        boolean z10;
        if (this.f86498j != -1) {
            long position = interfaceC15891q.getPosition();
            long j10 = this.f86498j;
            if (j10 < position || j10 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                c15876i0.f84255a = j10;
                z10 = true;
            } else {
                interfaceC15891q.mo81224i((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f86498j = -1L;
        return z10;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
