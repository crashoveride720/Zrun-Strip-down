package p745y2;

import android.os.Looper;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: y2.u3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20503u3 {

    /* JADX INFO: renamed from: a */
    public final b f101072a;

    /* JADX INFO: renamed from: b */
    public final a f101073b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18614i f101074c;

    /* JADX INFO: renamed from: d */
    public final AbstractC17569k0 f101075d;

    /* JADX INFO: renamed from: e */
    public int f101076e;

    /* JADX INFO: renamed from: f */
    public Object f101077f;

    /* JADX INFO: renamed from: g */
    public Looper f101078g;

    /* JADX INFO: renamed from: h */
    public int f101079h;

    /* JADX INFO: renamed from: i */
    public long f101080i = -9223372036854775807L;

    /* JADX INFO: renamed from: j */
    public boolean f101081j = true;

    /* JADX INFO: renamed from: k */
    public boolean f101082k;

    /* JADX INFO: renamed from: l */
    public boolean f101083l;

    /* JADX INFO: renamed from: m */
    public boolean f101084m;

    /* JADX INFO: renamed from: n */
    public boolean f101085n;

    /* JADX INFO: renamed from: y2.u3$a */
    public interface a {
        /* JADX INFO: renamed from: d */
        void mo96730d(C20503u3 c20503u3);
    }

    /* JADX INFO: renamed from: y2.u3$b */
    public interface b {
        /* JADX INFO: renamed from: p */
        void mo641p(int i10, Object obj) throws C20471p0;
    }

    public C20503u3(a aVar, b bVar, AbstractC17569k0 abstractC17569k0, int i10, InterfaceC18614i interfaceC18614i, Looper looper) {
        this.f101073b = aVar;
        this.f101072a = bVar;
        this.f101075d = abstractC17569k0;
        this.f101078g = looper;
        this.f101074c = interfaceC18614i;
        this.f101079h = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m96799a() {
        return this.f101081j;
    }

    /* JADX INFO: renamed from: b */
    public Looper m96800b() {
        return this.f101078g;
    }

    /* JADX INFO: renamed from: c */
    public int m96801c() {
        return this.f101079h;
    }

    /* JADX INFO: renamed from: d */
    public Object m96802d() {
        return this.f101077f;
    }

    /* JADX INFO: renamed from: e */
    public long m96803e() {
        return this.f101080i;
    }

    /* JADX INFO: renamed from: f */
    public b m96804f() {
        return this.f101072a;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC17569k0 m96805g() {
        return this.f101075d;
    }

    /* JADX INFO: renamed from: h */
    public int m96806h() {
        return this.f101076e;
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m96807i() {
        return this.f101085n;
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m96808j(boolean z10) {
        this.f101083l = z10 | this.f101083l;
        this.f101084m = true;
        notifyAll();
    }

    /* JADX INFO: renamed from: k */
    public C20503u3 m96809k() {
        C18598a.m90018g(!this.f101082k);
        if (this.f101080i == -9223372036854775807L) {
            C18598a.m90012a(this.f101081j);
        }
        this.f101082k = true;
        this.f101073b.mo96730d(this);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C20503u3 m96810l(Object obj) {
        C18598a.m90018g(!this.f101082k);
        this.f101077f = obj;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C20503u3 m96811m(int i10) {
        C18598a.m90018g(!this.f101082k);
        this.f101076e = i10;
        return this;
    }
}
