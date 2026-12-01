package p603rc;

import android.os.Looper;
import com.google.android.exoplayer2.drm.C8537c;
import com.google.android.exoplayer2.drm.InterfaceC8540f;
import p438kd.C15329z;
import p438kd.InterfaceC15294b;
import p438kd.InterfaceC15299d0;
import p438kd.InterfaceC15313k0;
import p438kd.InterfaceC15317n;
import p456ld.C15678a;
import p640tb.AbstractC18809l3;
import p640tb.C18863x1;
import p655ub.C19027o1;
import p727xb.InterfaceC20124q;
import p754yb.C20587f;
import p754yb.InterfaceC20594m;

/* JADX INFO: renamed from: rc.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18055d0 extends AbstractC18048a implements C18053c0.b {

    /* JADX INFO: renamed from: h */
    public final C18863x1 f92803h;

    /* JADX INFO: renamed from: i */
    public final C18863x1.h f92804i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC15317n.a f92805j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC18090y.a f92806k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC8540f f92807l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC15299d0 f92808m;

    /* JADX INFO: renamed from: n */
    public final int f92809n;

    /* JADX INFO: renamed from: o */
    public boolean f92810o;

    /* JADX INFO: renamed from: p */
    public long f92811p;

    /* JADX INFO: renamed from: q */
    public boolean f92812q;

    /* JADX INFO: renamed from: r */
    public boolean f92813r;

    /* JADX INFO: renamed from: s */
    public InterfaceC15313k0 f92814s;

    /* JADX INFO: renamed from: rc.d0$a */
    public class a extends AbstractC18066j {
        public a(C18055d0 c18055d0, AbstractC18809l3 abstractC18809l3) {
            super(abstractC18809l3);
        }

        @Override // p603rc.AbstractC18066j, p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: k */
        public AbstractC18809l3.b mo88086k(int i10, AbstractC18809l3.b bVar, boolean z10) {
            super.mo88086k(i10, bVar, z10);
            bVar.f95544f = true;
            return bVar;
        }

        @Override // p603rc.AbstractC18066j, p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: s */
        public AbstractC18809l3.d mo88087s(int i10, AbstractC18809l3.d dVar, long j10) {
            super.mo88087s(i10, dVar, j10);
            dVar.f95565l = true;
            return dVar;
        }
    }

    public C18055d0(C18863x1 c18863x1, InterfaceC15317n.a aVar, InterfaceC18090y.a aVar2, InterfaceC8540f interfaceC8540f, InterfaceC15299d0 interfaceC15299d0, int i10) {
        this.f92804i = (C18863x1.h) C15678a.m80393e(c18863x1.f95803b);
        this.f92803h = c18863x1;
        this.f92805j = aVar;
        this.f92806k = aVar2;
        this.f92807l = interfaceC8540f;
        this.f92808m = interfaceC15299d0;
        this.f92809n = i10;
        this.f92810o = true;
        this.f92811p = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: A */
    public final void m88081A() {
        AbstractC18809l3 c18071l0 = new C18071l0(this.f92811p, this.f92812q, false, this.f92813r, null, this.f92803h);
        if (this.f92810o) {
            c18071l0 = new a(this, c18071l0);
        }
        m87999y(c18071l0);
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: a */
    public C18863x1 mo88082a() {
        return this.f92803h;
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: b */
    public void mo88083b() {
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: e */
    public InterfaceC18078p mo88084e(InterfaceC18082r.b bVar, InterfaceC15294b interfaceC15294b, long j10) {
        InterfaceC15317n interfaceC15317nMo79147a = this.f92805j.mo79147a();
        InterfaceC15313k0 interfaceC15313k0 = this.f92814s;
        if (interfaceC15313k0 != null) {
            interfaceC15317nMo79147a.mo79196m(interfaceC15313k0);
        }
        return new C18053c0(this.f92804i.f95864a, interfaceC15317nMo79147a, this.f92806k.mo88103a(m87996v()), this.f92807l, m87991q(bVar), this.f92808m, m87993s(bVar), this, interfaceC15294b, this.f92804i.f95868e, this.f92809n);
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: f */
    public void mo88085f(InterfaceC18078p interfaceC18078p) {
        ((C18053c0) interfaceC18078p).m88062a0();
    }

    @Override // p603rc.C18053c0.b
    /* JADX INFO: renamed from: i */
    public void mo88078i(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f92811p;
        }
        if (!this.f92810o && this.f92811p == j10 && this.f92812q == z10 && this.f92813r == z11) {
            return;
        }
        this.f92811p = j10;
        this.f92812q = z10;
        this.f92813r = z11;
        this.f92810o = false;
        m88081A();
    }

    @Override // p603rc.AbstractC18048a
    /* JADX INFO: renamed from: x */
    public void mo87998x(InterfaceC15313k0 interfaceC15313k0) {
        this.f92814s = interfaceC15313k0;
        this.f92807l.mo45134a();
        this.f92807l.mo45136c((Looper) C15678a.m80393e(Looper.myLooper()), m87996v());
        m88081A();
    }

    @Override // p603rc.AbstractC18048a
    /* JADX INFO: renamed from: z */
    public void mo88000z() {
        this.f92807l.release();
    }

    /* JADX INFO: renamed from: rc.d0$b */
    public static final class b implements InterfaceC18082r.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15317n.a f92815a;

        /* JADX INFO: renamed from: b */
        public InterfaceC18090y.a f92816b;

        /* JADX INFO: renamed from: c */
        public InterfaceC20124q f92817c;

        /* JADX INFO: renamed from: d */
        public InterfaceC15299d0 f92818d;

        /* JADX INFO: renamed from: e */
        public int f92819e;

        /* JADX INFO: renamed from: f */
        public String f92820f;

        /* JADX INFO: renamed from: g */
        public Object f92821g;

        public b(InterfaceC15317n.a aVar, InterfaceC18090y.a aVar2) {
            this(aVar, aVar2, new C8537c(), new C15329z(), 1048576);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC18090y m88088a(InterfaceC20594m interfaceC20594m, C19027o1 c19027o1) {
            return new C18050b(interfaceC20594m);
        }

        /* JADX INFO: renamed from: b */
        public C18055d0 m88089b(C18863x1 c18863x1) {
            C15678a.m80393e(c18863x1.f95803b);
            C18863x1.h hVar = c18863x1.f95803b;
            boolean z10 = false;
            boolean z11 = hVar.f95871h == null && this.f92821g != null;
            if (hVar.f95868e == null && this.f92820f != null) {
                z10 = true;
            }
            if (z11 && z10) {
                c18863x1 = c18863x1.m91610b().m91616f(this.f92821g).m91612b(this.f92820f).m91611a();
            } else if (z11) {
                c18863x1 = c18863x1.m91610b().m91616f(this.f92821g).m91611a();
            } else if (z10) {
                c18863x1 = c18863x1.m91610b().m91612b(this.f92820f).m91611a();
            }
            C18863x1 c18863x2 = c18863x1;
            return new C18055d0(c18863x2, this.f92815a, this.f92816b, this.f92817c.mo45155a(c18863x2), this.f92818d, this.f92819e, null);
        }

        public b(InterfaceC15317n.a aVar, final InterfaceC20594m interfaceC20594m) {
            this(aVar, new InterfaceC18090y.a() { // from class: rc.e0
                @Override // p603rc.InterfaceC18090y.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC18090y mo88103a(C19027o1 c19027o1) {
                    return C18055d0.b.m88088a(interfaceC20594m, c19027o1);
                }
            });
        }

        public b(InterfaceC15317n.a aVar) {
            this(aVar, new C20587f());
        }

        public b(InterfaceC15317n.a aVar, InterfaceC18090y.a aVar2, InterfaceC20124q interfaceC20124q, InterfaceC15299d0 interfaceC15299d0, int i10) {
            this.f92815a = aVar;
            this.f92816b = aVar2;
            this.f92817c = interfaceC20124q;
            this.f92818d = interfaceC15299d0;
            this.f92819e = i10;
        }
    }

    public /* synthetic */ C18055d0(C18863x1 c18863x1, InterfaceC15317n.a aVar, InterfaceC18090y.a aVar2, InterfaceC8540f interfaceC8540f, InterfaceC15299d0 interfaceC15299d0, int i10, a aVar3) {
        this(c18863x1, aVar, aVar2, interfaceC8540f, interfaceC15299d0, i10);
    }
}
