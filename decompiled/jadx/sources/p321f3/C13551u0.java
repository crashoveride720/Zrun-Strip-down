package p321f3;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.C1072a;
import p025b3.C1494l;
import p025b3.InterfaceC1507t;
import p025b3.InterfaceC1508u;
import p025b3.InterfaceC1510w;
import p384i3.C14471i;
import p384i3.InterfaceC14464b;
import p384i3.InterfaceC14472j;
import p404j3.InterfaceExecutorC14734a;
import p416jg.InterfaceC14897t;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15898u;
import p567q2.AbstractC17569k0;
import p567q2.C17590w;
import p631t2.C18598a;
import p631t2.C18643w0;
import p671v2.InterfaceC19176a0;
import p671v2.InterfaceC19182f;
import p771z2.C20942a4;

/* JADX INFO: renamed from: f3.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13551u0 extends AbstractC13498a implements C13549t0.c {

    /* JADX INFO: renamed from: h */
    public final InterfaceC19182f.a f75881h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC13539o0.a f75882i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC1508u f75883j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC14472j f75884k;

    /* JADX INFO: renamed from: l */
    public final int f75885l;

    /* JADX INFO: renamed from: m */
    public final int f75886m;

    /* JADX INFO: renamed from: n */
    public final C1072a f75887n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC14897t<InterfaceExecutorC14734a> f75888o;

    /* JADX INFO: renamed from: p */
    public boolean f75889p;

    /* JADX INFO: renamed from: q */
    public long f75890q;

    /* JADX INFO: renamed from: r */
    public boolean f75891r;

    /* JADX INFO: renamed from: s */
    public boolean f75892s;

    /* JADX INFO: renamed from: t */
    public InterfaceC19176a0 f75893t;

    /* JADX INFO: renamed from: u */
    public C17590w f75894u;

    /* JADX INFO: renamed from: f3.u0$a */
    public class a extends AbstractC13552v {
        public a(AbstractC17569k0 abstractC17569k0) {
            super(abstractC17569k0);
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: g */
        public AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
            super.mo72298g(i10, bVar, z10);
            bVar.f89519f = true;
            return bVar;
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: o */
        public AbstractC17569k0.c mo72301o(int i10, AbstractC17569k0.c cVar, long j10) {
            super.mo72301o(i10, cVar, j10);
            cVar.f89547k = true;
            return cVar;
        }
    }

    public C13551u0(C17590w c17590w, InterfaceC19182f.a aVar, InterfaceC13539o0.a aVar2, InterfaceC1508u interfaceC1508u, InterfaceC14472j interfaceC14472j, int i10, int i11, C1072a c1072a, InterfaceC14897t<InterfaceExecutorC14734a> interfaceC14897t) {
        this.f75894u = c17590w;
        this.f75881h = aVar;
        this.f75882i = aVar2;
        this.f75883j = interfaceC1508u;
        this.f75884k = interfaceC14472j;
        this.f75885l = i10;
        this.f75887n = c1072a;
        this.f75886m = i11;
        this.f75889p = true;
        this.f75890q = -9223372036854775807L;
        this.f75888o = interfaceC14897t;
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: A */
    public void mo72232A() {
        this.f75883j.release();
    }

    /* JADX INFO: renamed from: B */
    public final C17590w.h m72518B() {
        return (C17590w.h) C18598a.m90016e(mo72280a().f89736b);
    }

    /* JADX INFO: renamed from: C */
    public final void m72519C() {
        AbstractC17569k0 c13506c1 = new C13506c1(this.f75890q, this.f75891r, false, this.f75892s, null, mo72280a());
        if (this.f75889p) {
            c13506c1 = new a(c13506c1);
        }
        m72250z(c13506c1);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: a */
    public synchronized C17590w mo72280a() {
        return this.f75894u;
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: b */
    public void mo72281b() {
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: f */
    public void mo72284f(InterfaceC13502b0 interfaceC13502b0) {
        ((C13549t0) interfaceC13502b0).m72495f0();
    }

    @Override // p321f3.C13549t0.c
    /* JADX INFO: renamed from: h */
    public void mo72515h(long j10, InterfaceC15878j0 interfaceC15878j0, boolean z10) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f75890q;
        }
        boolean zMo72629d = interfaceC15878j0.mo72629d();
        if (!this.f75889p && this.f75890q == j10 && this.f75891r == zMo72629d && this.f75892s == z10) {
            return;
        }
        this.f75890q = j10;
        this.f75891r = zMo72629d;
        this.f75892s = z10;
        this.f75889p = false;
        m72519C();
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: k */
    public InterfaceC13502b0 mo72285k(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        InterfaceC19182f interfaceC19182fMo92679a = this.f75881h.mo92679a();
        InterfaceC19176a0 interfaceC19176a0 = this.f75893t;
        if (interfaceC19176a0 != null) {
            interfaceC19182fMo92679a.mo72532n(interfaceC19176a0);
        }
        C17590w.h hVarM72518B = m72518B();
        Uri uri = hVarM72518B.f89831a;
        InterfaceC13539o0 interfaceC13539o0Mo72423a = this.f75882i.mo72423a(m72247w());
        InterfaceC1508u interfaceC1508u = this.f75883j;
        InterfaceC1507t.a aVarM72242r = m72242r(bVar);
        InterfaceC14472j interfaceC14472j = this.f75884k;
        InterfaceC13526j0.a aVarM72244t = m72244t(bVar);
        String str = hVarM72518B.f89835e;
        int i10 = this.f75885l;
        int i11 = this.f75886m;
        C1072a c1072a = this.f75887n;
        long jM90371K0 = C18643w0.m90371K0(hVarM72518B.f89839i);
        InterfaceC14897t<InterfaceExecutorC14734a> interfaceC14897t = this.f75888o;
        return new C13549t0(uri, interfaceC19182fMo92679a, interfaceC13539o0Mo72423a, interfaceC1508u, aVarM72242r, interfaceC14472j, aVarM72244t, this, interfaceC14464b, str, i10, i11, c1072a, jM90371K0, interfaceC14897t != null ? interfaceC14897t.get() : null);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: o */
    public synchronized void mo72286o(C17590w c17590w) {
        this.f75894u = c17590w;
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: y */
    public void mo72249y(InterfaceC19176a0 interfaceC19176a0) {
        this.f75893t = interfaceC19176a0;
        this.f75883j.mo7903b((Looper) C18598a.m90016e(Looper.myLooper()), m72247w());
        this.f75883j.mo7902a();
        m72519C();
    }

    /* JADX INFO: renamed from: f3.u0$b */
    public static final class b implements InterfaceC13529k0 {

        /* JADX INFO: renamed from: c */
        public final InterfaceC19182f.a f75896c;

        /* JADX INFO: renamed from: d */
        public InterfaceC13539o0.a f75897d;

        /* JADX INFO: renamed from: e */
        public InterfaceC1510w f75898e;

        /* JADX INFO: renamed from: f */
        public InterfaceC14472j f75899f;

        /* JADX INFO: renamed from: g */
        public int f75900g;

        /* JADX INFO: renamed from: h */
        public InterfaceC14897t<InterfaceExecutorC14734a> f75901h;

        /* JADX INFO: renamed from: i */
        public int f75902i;

        /* JADX INFO: renamed from: j */
        public C1072a f75903j;

        public b(InterfaceC19182f.a aVar, InterfaceC13539o0.a aVar2) {
            this(aVar, aVar2, new C1494l(), new C14471i(), 1048576);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC13539o0 m72520a(InterfaceC15898u interfaceC15898u, C20942a4 c20942a4) {
            return new C13504c(interfaceC15898u);
        }

        @Override // p321f3.InterfaceC13505c0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C13551u0 mo72290f(C17590w c17590w) {
            C18598a.m90016e(c17590w.f89736b);
            return new C13551u0(c17590w, this.f75896c, this.f75897d, this.f75898e.mo7946a(c17590w), this.f75899f, this.f75900g, this.f75902i, this.f75903j, this.f75901h, null);
        }

        /* JADX INFO: renamed from: j */
        public b m72522j(int i10, C1072a c1072a) {
            this.f75902i = i10;
            this.f75903j = (C1072a) C18598a.m90016e(c1072a);
            return this;
        }

        @Override // p321f3.InterfaceC13505c0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b mo72291g(InterfaceC1510w interfaceC1510w) {
            this.f75898e = (InterfaceC1510w) C18598a.m90017f(interfaceC1510w, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // p321f3.InterfaceC13505c0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b mo72289e(InterfaceC14472j interfaceC14472j) {
            this.f75899f = (InterfaceC14472j) C18598a.m90017f(interfaceC14472j, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(InterfaceC19182f.a aVar, final InterfaceC15898u interfaceC15898u) {
            this(aVar, new InterfaceC13539o0.a() { // from class: f3.v0
                @Override // p321f3.InterfaceC13539o0.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC13539o0 mo72423a(C20942a4 c20942a4) {
                    return C13551u0.b.m72520a(interfaceC15898u, c20942a4);
                }
            });
        }

        public b(InterfaceC19182f.a aVar, InterfaceC13539o0.a aVar2, InterfaceC1510w interfaceC1510w, InterfaceC14472j interfaceC14472j, int i10) {
            this.f75896c = aVar;
            this.f75897d = aVar2;
            this.f75898e = interfaceC1510w;
            this.f75899f = interfaceC14472j;
            this.f75900g = i10;
        }
    }

    public /* synthetic */ C13551u0(C17590w c17590w, InterfaceC19182f.a aVar, InterfaceC13539o0.a aVar2, InterfaceC1508u interfaceC1508u, InterfaceC14472j interfaceC14472j, int i10, int i11, C1072a c1072a, InterfaceC14897t interfaceC14897t, a aVar3) {
        this(c17590w, aVar, aVar2, interfaceC1508u, interfaceC14472j, i10, i11, c1072a, interfaceC14897t);
    }
}
