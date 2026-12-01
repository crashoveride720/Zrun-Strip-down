package p640tb;

import android.content.Context;
import android.os.Looper;
import com.zijun.baidu.location.BaiduLocationProvider;
import id.AbstractC14586a0;
import id.C14598l;
import p416jg.InterfaceC14884g;
import p416jg.InterfaceC14897t;
import p438kd.C15324u;
import p438kd.InterfaceC15300e;
import p456ld.C15678a;
import p456ld.C15685d0;
import p456ld.C15703m0;
import p456ld.InterfaceC15684d;
import p603rc.C18062h;
import p603rc.InterfaceC18082r;
import p655ub.C19024n1;
import p655ub.InterfaceC18983a;
import p679vb.C19292e;
import p754yb.C20587f;

/* JADX INFO: renamed from: tb.s */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18840s extends InterfaceC18838r2 {

    /* JADX INFO: renamed from: tb.s$a */
    public interface a {
        /* JADX INFO: renamed from: A */
        default void mo91577A(boolean z10) {
        }

        /* JADX INFO: renamed from: C */
        default void m91578C(boolean z10) {
        }
    }

    /* JADX INFO: renamed from: J */
    void mo91575J(InterfaceC18082r interfaceC18082r);

    /* JADX INFO: renamed from: f */
    void mo91576f(C19292e c19292e, boolean z10);

    /* JADX INFO: renamed from: tb.s$b */
    public static final class b {

        /* JADX INFO: renamed from: A */
        public boolean f95732A;

        /* JADX INFO: renamed from: a */
        public final Context f95733a;

        /* JADX INFO: renamed from: b */
        public InterfaceC15684d f95734b;

        /* JADX INFO: renamed from: c */
        public long f95735c;

        /* JADX INFO: renamed from: d */
        public InterfaceC14897t<InterfaceC18764c3> f95736d;

        /* JADX INFO: renamed from: e */
        public InterfaceC14897t<InterfaceC18082r.a> f95737e;

        /* JADX INFO: renamed from: f */
        public InterfaceC14897t<AbstractC14586a0> f95738f;

        /* JADX INFO: renamed from: g */
        public InterfaceC14897t<InterfaceC18855v1> f95739g;

        /* JADX INFO: renamed from: h */
        public InterfaceC14897t<InterfaceC15300e> f95740h;

        /* JADX INFO: renamed from: i */
        public InterfaceC14884g<InterfaceC15684d, InterfaceC18983a> f95741i;

        /* JADX INFO: renamed from: j */
        public Looper f95742j;

        /* JADX INFO: renamed from: k */
        public C15685d0 f95743k;

        /* JADX INFO: renamed from: l */
        public C19292e f95744l;

        /* JADX INFO: renamed from: m */
        public boolean f95745m;

        /* JADX INFO: renamed from: n */
        public int f95746n;

        /* JADX INFO: renamed from: o */
        public boolean f95747o;

        /* JADX INFO: renamed from: p */
        public boolean f95748p;

        /* JADX INFO: renamed from: q */
        public int f95749q;

        /* JADX INFO: renamed from: r */
        public int f95750r;

        /* JADX INFO: renamed from: s */
        public boolean f95751s;

        /* JADX INFO: renamed from: t */
        public C18769d3 f95752t;

        /* JADX INFO: renamed from: u */
        public long f95753u;

        /* JADX INFO: renamed from: v */
        public long f95754v;

        /* JADX INFO: renamed from: w */
        public InterfaceC18851u1 f95755w;

        /* JADX INFO: renamed from: x */
        public long f95756x;

        /* JADX INFO: renamed from: y */
        public long f95757y;

        /* JADX INFO: renamed from: z */
        public boolean f95758z;

        public b(Context context, InterfaceC14897t<InterfaceC18764c3> interfaceC14897t, InterfaceC14897t<InterfaceC18082r.a> interfaceC14897t2, InterfaceC14897t<AbstractC14586a0> interfaceC14897t3, InterfaceC14897t<InterfaceC18855v1> interfaceC14897t4, InterfaceC14897t<InterfaceC15300e> interfaceC14897t5, InterfaceC14884g<InterfaceC15684d, InterfaceC18983a> interfaceC14884g) {
            this.f95733a = context;
            this.f95736d = interfaceC14897t;
            this.f95737e = interfaceC14897t2;
            this.f95738f = interfaceC14897t3;
            this.f95739g = interfaceC14897t4;
            this.f95740h = interfaceC14897t5;
            this.f95741i = interfaceC14884g;
            this.f95742j = C15703m0.m80595K();
            this.f95744l = C19292e.f97464g;
            this.f95746n = 0;
            this.f95749q = 1;
            this.f95750r = 0;
            this.f95751s = true;
            this.f95752t = C18769d3.f95328g;
            this.f95753u = 5000L;
            this.f95754v = BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
            this.f95755w = new C18800k.b().m91199a();
            this.f95734b = InterfaceC15684d.f83778a;
            this.f95756x = 500L;
            this.f95757y = 2000L;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC18764c3 m91579a(Context context) {
            return new C18815n(context);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ InterfaceC18082r.a m91580b(Context context) {
            return new C18062h(context, new C20587f());
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ AbstractC14586a0 m91582d(Context context) {
            return new C14598l(context);
        }

        /* JADX INFO: renamed from: e */
        public InterfaceC18840s m91583e() {
            C15678a.m80394f(!this.f95732A);
            this.f95732A = true;
            return new C18870z0(this, null);
        }

        public b(final Context context, InterfaceC14897t<InterfaceC18764c3> interfaceC14897t, InterfaceC14897t<InterfaceC18082r.a> interfaceC14897t2) {
            this(context, interfaceC14897t, interfaceC14897t2, new InterfaceC14897t() { // from class: tb.v
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC18840s.b.m91582d(context);
                }
            }, new InterfaceC14897t() { // from class: tb.w
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return new C18805l();
                }
            }, new InterfaceC14897t() { // from class: tb.x
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return C15324u.m79244l(context);
                }
            }, new InterfaceC14884g() { // from class: tb.y
                @Override // p416jg.InterfaceC14884g
                public final Object apply(Object obj) {
                    return new C19024n1((InterfaceC15684d) obj);
                }
            });
        }

        public b(final Context context) {
            this(context, new InterfaceC14897t() { // from class: tb.t
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC18840s.b.m91579a(context);
                }
            }, new InterfaceC14897t() { // from class: tb.u
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC18840s.b.m91580b(context);
                }
            });
        }
    }
}
