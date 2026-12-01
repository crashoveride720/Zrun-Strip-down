package androidx.media3.effect;

import android.content.Context;
import android.util.SparseArray;
import android.view.Surface;
import java.util.concurrent.Executor;
import p567q2.C17564i;
import p567q2.C17581q0;
import p567q2.C17582r;
import p567q2.C17586t;
import p567q2.InterfaceC17551b0;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p631t2.C18643w0;
import p718x2.C19906t;
import p718x2.InterfaceC19895q0;

/* JADX INFO: renamed from: androidx.media3.effect.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1086k {

    /* JADX INFO: renamed from: a */
    public final Context f4949a;

    /* JADX INFO: renamed from: b */
    public final C17564i f4950b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17584s f4951c;

    /* JADX INFO: renamed from: d */
    public final C1093r f4952d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1084i.a f4953e;

    /* JADX INFO: renamed from: f */
    public final Executor f4954f;

    /* JADX INFO: renamed from: g */
    public final SparseArray<b> f4955g;

    /* JADX INFO: renamed from: h */
    public final int f4956h;

    /* JADX INFO: renamed from: i */
    public final boolean f4957i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1084i f4958j;

    /* JADX INFO: renamed from: k */
    public AbstractC1091p f4959k;

    /* JADX INFO: renamed from: androidx.media3.effect.k$a */
    public static final class a implements InterfaceC1084i.c, InterfaceC1084i.b {

        /* JADX INFO: renamed from: a */
        public final C1078c f4960a;

        /* JADX INFO: renamed from: b */
        public boolean f4961b;

        public a(InterfaceC17584s interfaceC17584s, InterfaceC1084i interfaceC1084i, InterfaceC1084i interfaceC1084i2, C1093r c1093r) {
            this.f4960a = new C1078c(interfaceC17584s, interfaceC1084i, interfaceC1084i2, c1093r);
        }

        @Override // androidx.media3.effect.InterfaceC1084i.b
        /* JADX INFO: renamed from: a */
        public void mo5604a(C17586t c17586t) {
            if (this.f4961b) {
                this.f4960a.mo5604a(c17586t);
            }
        }

        @Override // androidx.media3.effect.InterfaceC1084i.b
        /* JADX INFO: renamed from: b */
        public synchronized void mo5605b() {
            if (this.f4961b) {
                this.f4960a.mo5605b();
            }
        }

        @Override // androidx.media3.effect.InterfaceC1084i.c
        /* JADX INFO: renamed from: c */
        public synchronized void mo5606c() {
            if (this.f4961b) {
                this.f4960a.mo5606c();
            }
        }

        @Override // androidx.media3.effect.InterfaceC1084i.c
        /* JADX INFO: renamed from: d */
        public synchronized void mo5607d(C17586t c17586t, long j10) {
            if (this.f4961b) {
                this.f4960a.mo5607d(c17586t, j10);
            }
        }

        @Override // androidx.media3.effect.InterfaceC1084i.b
        /* JADX INFO: renamed from: e */
        public void mo5592e() {
            if (this.f4961b) {
                this.f4960a.mo5592e();
            }
        }

        /* JADX INFO: renamed from: f */
        public void m5697f(boolean z10) {
            this.f4961b = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final AbstractC1091p f4962a;

        /* JADX INFO: renamed from: b */
        public InterfaceC19895q0 f4963b;

        /* JADX INFO: renamed from: c */
        public a f4964c;

        /* JADX INFO: renamed from: d */
        public boolean f4965d;

        public b(AbstractC1091p abstractC1091p) {
            this.f4962a = abstractC1091p;
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC19895q0 m5699b() {
            return this.f4963b;
        }

        /* JADX INFO: renamed from: c */
        public void m5700c() throws C17581q0 {
            if (this.f4965d) {
                return;
            }
            this.f4965d = true;
            this.f4962a.mo5595k();
            InterfaceC19895q0 interfaceC19895q0 = this.f4963b;
            if (interfaceC19895q0 != null) {
                interfaceC19895q0.release();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m5701d(boolean z10) {
            a aVar = this.f4964c;
            if (aVar == null) {
                return;
            }
            aVar.m5697f(z10);
        }

        /* JADX INFO: renamed from: e */
        public void m5702e(a aVar) {
            this.f4964c = aVar;
            ((InterfaceC19895q0) C18598a.m90016e(this.f4963b)).mo5583l(aVar);
        }

        /* JADX INFO: renamed from: f */
        public void m5703f(InterfaceC19895q0 interfaceC19895q0) throws C17581q0 {
            InterfaceC19895q0 interfaceC19895q1 = this.f4963b;
            if (interfaceC19895q1 != null) {
                interfaceC19895q1.release();
            }
            this.f4963b = interfaceC19895q0;
            this.f4962a.mo5596p(interfaceC19895q0);
            interfaceC19895q0.mo5585n(this.f4962a);
        }
    }

    public C1086k(Context context, C17564i c17564i, InterfaceC17584s interfaceC17584s, C1093r c1093r, Executor executor, InterfaceC1084i.a aVar, int i10, boolean z10, boolean z11, boolean z12) throws C17581q0 {
        this.f4949a = context;
        this.f4950b = c17564i;
        this.f4951c = interfaceC17584s;
        this.f4952d = c1093r;
        this.f4954f = executor;
        this.f4953e = aVar;
        SparseArray<b> sparseArray = new SparseArray<>();
        this.f4955g = sparseArray;
        this.f4956h = i10;
        this.f4957i = z11;
        b bVar = new b(new C1081f(interfaceC17584s, c1093r, z10, z11));
        sparseArray.put(1, bVar);
        sparseArray.put(4, bVar);
        sparseArray.put(2, new b(new C1077b(interfaceC17584s, c1093r, z12)));
        sparseArray.put(3, new b(new C1090o(interfaceC17584s, c1093r)));
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1091p m5688a() {
        return (AbstractC1091p) C18598a.m90020i(this.f4959k);
    }

    /* JADX INFO: renamed from: b */
    public final C19906t m5689b(C17564i c17564i, int i10) throws C17581q0 {
        C19906t c19906tM94530t;
        if (i10 == 1) {
            c19906tM94530t = C19906t.m94530t(this.f4949a, c17564i, this.f4950b, this.f4956h, this.f4957i);
        } else if (i10 == 2 || i10 == 3) {
            c19906tM94530t = C19906t.m94531u(this.f4949a, c17564i, this.f4950b, this.f4956h, i10);
        } else {
            if (i10 != 4) {
                throw new C17581q0("Unsupported input type " + i10);
            }
            c19906tM94530t = C19906t.m94530t(this.f4949a, c17564i, this.f4950b, this.f4956h, this.f4957i);
        }
        c19906tM94530t.mo5580i(this.f4954f, this.f4953e);
        return c19906tM94530t;
    }

    /* JADX INFO: renamed from: c */
    public Surface m5690c() {
        C18598a.m90018g(C18643w0.m90440p(this.f4955g, 1));
        return this.f4955g.get(1).f4962a.mo5654f();
    }

    /* JADX INFO: renamed from: d */
    public boolean m5691d() {
        return this.f4959k != null;
    }

    /* JADX INFO: renamed from: e */
    public void m5692e() throws C17581q0 {
        for (int i10 = 0; i10 < this.f4955g.size(); i10++) {
            SparseArray<b> sparseArray = this.f4955g;
            sparseArray.get(sparseArray.keyAt(i10)).m5700c();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m5693f(InterfaceC1084i interfaceC1084i) {
        this.f4958j = interfaceC1084i;
    }

    /* JADX INFO: renamed from: g */
    public void m5694g(InterfaceC17551b0 interfaceC17551b0) {
        C18598a.m90018g(C18643w0.m90440p(this.f4955g, 3));
        this.f4955g.get(3).f4962a.mo5753o(interfaceC17551b0);
    }

    /* JADX INFO: renamed from: h */
    public void m5695h() {
        ((AbstractC1091p) C18598a.m90016e(this.f4959k)).mo5597q();
    }

    /* JADX INFO: renamed from: i */
    public void m5696i(int i10, C17582r c17582r) throws C17581q0 {
        SparseArray<b> sparseArray;
        C18598a.m90020i(this.f4958j);
        C18598a.m90019h(C18643w0.m90440p(this.f4955g, i10), "Input type not registered: " + i10);
        int i11 = 0;
        while (true) {
            int size = this.f4955g.size();
            sparseArray = this.f4955g;
            if (i11 >= size) {
                break;
            }
            sparseArray.get(sparseArray.keyAt(i11)).m5701d(false);
            i11++;
        }
        b bVar = sparseArray.get(i10);
        bVar.m5703f(m5689b((C17564i) C18598a.m90016e(c17582r.f89704a.f4677E), i10));
        bVar.m5702e(new a(this.f4951c, (InterfaceC1084i) C18598a.m90016e(bVar.m5699b()), this.f4958j, this.f4952d));
        bVar.m5701d(true);
        this.f4958j.mo5585n((InterfaceC1084i.b) C18598a.m90016e(bVar.f4964c));
        AbstractC1091p abstractC1091p = bVar.f4962a;
        this.f4959k = abstractC1091p;
        ((AbstractC1091p) C18598a.m90016e(abstractC1091p)).mo5657m(c17582r, i10 == 4);
    }
}
