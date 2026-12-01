package p720x4;

import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import p593r2.C17978f;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C19947c {

    /* JADX INFO: renamed from: b */
    public final InterfaceC19957e f98946b;

    /* JADX INFO: renamed from: c */
    public final C17978f f98947c;

    /* JADX INFO: renamed from: e */
    public boolean f98949e;

    /* JADX INFO: renamed from: f */
    public boolean f98950f;

    /* JADX INFO: renamed from: g */
    public long f98951g;

    /* JADX INFO: renamed from: i */
    public int f98953i;

    /* JADX INFO: renamed from: a */
    public final List<a> f98945a = new ArrayList();

    /* JADX INFO: renamed from: d */
    public InterfaceC17979g.a f98948d = InterfaceC17979g.a.f92266e;

    /* JADX INFO: renamed from: h */
    public ByteBuffer f98952h = InterfaceC17979g.f92265a;

    /* JADX INFO: renamed from: x4.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C19952d f98954a;

        /* JADX INFO: renamed from: b */
        public int f98955b = -1;

        public a(C19952d c19952d) {
            this.f98954a = c19952d;
        }
    }

    public C19947c(InterfaceC19957e.a aVar, AbstractC15407z<InterfaceC17979g> abstractC15407z) {
        this.f98946b = aVar.create();
        this.f98947c = new C17978f(abstractC15407z);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m94669h(InterfaceC17979g.a aVar) {
        return (aVar.f92269c == -1 || aVar.f92267a == -1 || aVar.f92268b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m94670a() throws C20013q1 {
        if (this.f98950f) {
            return true;
        }
        if (!this.f98949e) {
            try {
                this.f98946b.mo94725e(this.f98948d, -1, this.f98951g);
                this.f98949e = true;
            } catch (InterfaceC17979g.b e10) {
                throw C20013q1.m95010b(e10, "Error while configuring mixer");
            }
        }
        this.f98950f = true;
        for (int i10 = 0; i10 < this.f98945a.size(); i10++) {
            a aVar = this.f98945a.get(i10);
            if (aVar.f98955b == -1) {
                C19952d c19952d = aVar.f98954a;
                try {
                    c19952d.m94710p();
                    long jM94713s = c19952d.m94713s();
                    if (jM94713s == -9223372036854775807L) {
                        this.f98950f = false;
                    } else if (jM94713s != Long.MIN_VALUE) {
                        aVar.f98955b = this.f98946b.mo94724d(c19952d.m94711q(), jM94713s);
                    }
                } catch (InterfaceC17979g.b e11) {
                    throw C20013q1.m95010b(e11, "Unhandled format while adding source " + aVar.f98955b);
                }
            }
        }
        return this.f98950f;
    }

    /* JADX INFO: renamed from: b */
    public final void m94671b() throws C20013q1 {
        for (int i10 = 0; i10 < this.f98945a.size(); i10++) {
            m94672c(this.f98945a.get(i10));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m94672c(a aVar) throws C20013q1 {
        int i10 = aVar.f98955b;
        if (this.f98946b.mo94726f(i10)) {
            C19952d c19952d = aVar.f98954a;
            boolean zM94715u = c19952d.m94715u();
            InterfaceC19957e interfaceC19957e = this.f98946b;
            if (zM94715u) {
                interfaceC19957e.mo94723c(i10);
                aVar.f98955b = -1;
                this.f98953i++;
            } else {
                try {
                    interfaceC19957e.mo94727g(i10, c19952d.m94710p());
                } catch (InterfaceC17979g.b e10) {
                    throw C20013q1.m95010b(e10, "AudioGraphInput (sourceId=" + i10 + ") reconfiguration");
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m94673d() {
        boolean zM94677i = m94677i();
        C17978f c17978f = this.f98947c;
        if (zM94677i) {
            c17978f.m87662i();
        } else {
            c17978f.m87663j(this.f98952h);
        }
    }

    /* JADX INFO: renamed from: e */
    public ByteBuffer m94674e() throws C20013q1 {
        if (!m94670a()) {
            return InterfaceC17979g.f92265a;
        }
        if (!this.f98946b.mo94721a()) {
            m94671b();
        }
        if (!this.f98952h.hasRemaining()) {
            this.f98952h = this.f98946b.mo94722b();
        }
        if (!this.f98947c.m87660g()) {
            return this.f98952h;
        }
        m94673d();
        return this.f98947c.m87657d();
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC17979g.a m94675f() {
        return this.f98947c.m87658e();
    }

    /* JADX INFO: renamed from: g */
    public boolean m94676g() {
        return this.f98947c.m87660g() ? this.f98947c.m87659f() : m94677i();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m94677i() {
        return !this.f98952h.hasRemaining() && this.f98953i >= this.f98945a.size() && this.f98946b.mo94721a();
    }

    /* JADX INFO: renamed from: j */
    public C19952d m94678j(C20047z c20047z, C1072a c1072a) throws C20013q1 {
        C18598a.m90012a(c1072a.f4681I != -1);
        try {
            C19952d c19952d = new C19952d(this.f98948d, c20047z, c1072a);
            if (Objects.equals(this.f98948d, InterfaceC17979g.a.f92266e)) {
                InterfaceC17979g.a aVarM94711q = c19952d.m94711q();
                this.f98948d = aVarM94711q;
                this.f98947c.m87654a(aVarM94711q);
                this.f98947c.m87655b();
            }
            this.f98945a.add(new a(c19952d));
            C19874l.m94510f("AudioGraph", "RegisterNewInputStream", -9223372036854775807L, "%s", c1072a);
            return c19952d;
        } catch (InterfaceC17979g.b e10) {
            throw C20013q1.m95010b(e10, "Error while registering input " + this.f98945a.size());
        }
    }

    /* JADX INFO: renamed from: k */
    public void m94679k() {
        int i10 = 0;
        while (true) {
            int size = this.f98945a.size();
            List<a> list = this.f98945a;
            if (i10 >= size) {
                list.clear();
                this.f98946b.reset();
                this.f98947c.m87664k();
                this.f98953i = 0;
                this.f98952h = InterfaceC17979g.f92265a;
                this.f98948d = InterfaceC17979g.a.f92266e;
                return;
            }
            list.get(i10).f98954a.m94716v();
            i10++;
        }
    }
}
