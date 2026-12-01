package p321f3;

import android.net.Uri;
import androidx.media3.common.C1072a;
import kg.AbstractC15407z;
import p384i3.C14471i;
import p384i3.InterfaceC14464b;
import p384i3.InterfaceC14472j;
import p404j3.InterfaceExecutorC14734a;
import p416jg.C14886i;
import p416jg.InterfaceC14897t;
import p567q2.AbstractC17569k0;
import p567q2.C17590w;
import p631t2.C18598a;
import p671v2.C19189m;
import p671v2.InterfaceC19176a0;
import p671v2.InterfaceC19182f;

/* JADX INFO: renamed from: f3.e1 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C13512e1 extends AbstractC13498a {

    /* JADX INFO: renamed from: h */
    public final C19189m f75659h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC19182f.a f75660i;

    /* JADX INFO: renamed from: j */
    public final C1072a f75661j;

    /* JADX INFO: renamed from: k */
    public final long f75662k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC14472j f75663l;

    /* JADX INFO: renamed from: m */
    public final boolean f75664m;

    /* JADX INFO: renamed from: n */
    public final AbstractC17569k0 f75665n;

    /* JADX INFO: renamed from: o */
    public final C17590w f75666o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC14897t<InterfaceExecutorC14734a> f75667p;

    /* JADX INFO: renamed from: q */
    public InterfaceC19176a0 f75668q;

    /* JADX INFO: renamed from: f3.e1$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19182f.a f75669a;

        /* JADX INFO: renamed from: b */
        public InterfaceC14472j f75670b = new C14471i();

        /* JADX INFO: renamed from: c */
        public boolean f75671c = true;

        /* JADX INFO: renamed from: d */
        public Object f75672d;

        /* JADX INFO: renamed from: e */
        public String f75673e;

        /* JADX INFO: renamed from: f */
        public InterfaceC14897t<InterfaceExecutorC14734a> f75674f;

        public b(InterfaceC19182f.a aVar) {
            this.f75669a = (InterfaceC19182f.a) C18598a.m90016e(aVar);
        }

        /* JADX INFO: renamed from: a */
        public C13512e1 m72348a(C17590w.k kVar, long j10) {
            return new C13512e1(this.f75673e, kVar, this.f75669a, j10, this.f75670b, this.f75671c, this.f75672d, this.f75674f);
        }

        /* JADX INFO: renamed from: b */
        public b m72349b(InterfaceC14472j interfaceC14472j) {
            if (interfaceC14472j == null) {
                interfaceC14472j = new C14471i();
            }
            this.f75670b = interfaceC14472j;
            return this;
        }
    }

    public C13512e1(String str, C17590w.k kVar, InterfaceC19182f.a aVar, long j10, InterfaceC14472j interfaceC14472j, boolean z10, Object obj, InterfaceC14897t<InterfaceExecutorC14734a> interfaceC14897t) {
        this.f75660i = aVar;
        this.f75662k = j10;
        this.f75663l = interfaceC14472j;
        this.f75664m = z10;
        C17590w c17590wM85843a = new C17590w.c().m85852j(Uri.EMPTY).m85847e(kVar.f89857a.toString()).m85850h(AbstractC15407z.m79720D(kVar)).m85851i(obj).m85843a();
        this.f75666o = c17590wM85843a;
        C1072a.b bVarM5476l0 = new C1072a.b().m5489y0((String) C14886i.m77269a(kVar.f89858b, "text/x-unknown")).m5478n0(kVar.f89859c).m5450A0(kVar.f89860d).m5487w0(kVar.f89861e).m5476l0(kVar.f89862f);
        String str2 = kVar.f89863g;
        this.f75661j = bVarM5476l0.m5474j0(str2 != null ? str2 : str).m5454P();
        this.f75659h = new C19189m.b().m92698h(kVar.f89857a).m92692b(1).m92691a();
        this.f75665n = new C13506c1(j10, true, false, false, null, c17590wM85843a);
        this.f75667p = interfaceC14897t;
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: A */
    public void mo72232A() {
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: a */
    public C17590w mo72280a() {
        return this.f75666o;
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: b */
    public void mo72281b() {
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: f */
    public void mo72284f(InterfaceC13502b0 interfaceC13502b0) {
        ((C13509d1) interfaceC13502b0).m72324w();
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: k */
    public InterfaceC13502b0 mo72285k(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        C19189m c19189m = this.f75659h;
        InterfaceC19182f.a aVar = this.f75660i;
        InterfaceC19176a0 interfaceC19176a0 = this.f75668q;
        C1072a c1072a = this.f75661j;
        long j11 = this.f75662k;
        InterfaceC14472j interfaceC14472j = this.f75663l;
        InterfaceC13526j0.a aVarM72244t = m72244t(bVar);
        boolean z10 = this.f75664m;
        InterfaceC14897t<InterfaceExecutorC14734a> interfaceC14897t = this.f75667p;
        return new C13509d1(c19189m, aVar, interfaceC19176a0, c1072a, j11, interfaceC14472j, aVarM72244t, z10, interfaceC14897t != null ? interfaceC14897t.get() : null);
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: y */
    public void mo72249y(InterfaceC19176a0 interfaceC19176a0) {
        this.f75668q = interfaceC19176a0;
        m72250z(this.f75665n);
    }
}
