package p745y2;

import android.content.Context;
import android.os.Looper;
import com.zijun.baidu.location.BaiduLocationProvider;
import p321f3.C13542q;
import p321f3.InterfaceC13505c0;
import p359h3.AbstractC14121e0;
import p359h3.C14131n;
import p384i3.C14470h;
import p384i3.InterfaceC14466d;
import p416jg.InterfaceC14884g;
import p416jg.InterfaceC14897t;
import p472m3.C15883m;
import p567q2.C17550b;
import p567q2.C17563h0;
import p567q2.InterfaceC17561g0;
import p631t2.C18598a;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p771z2.C21005n1;
import p771z2.InterfaceC20937a;

/* JADX INFO: renamed from: y2.q0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20477q0 extends InterfaceC17561g0 {

    /* JADX INFO: renamed from: y2.q0$a */
    public interface a {
        /* JADX INFO: renamed from: B */
        default void m96550B(boolean z10) {
        }

        /* JADX INFO: renamed from: C */
        default void mo96326C(boolean z10) {
        }
    }

    /* JADX INFO: renamed from: y2.q0$c */
    public static class c {

        /* JADX INFO: renamed from: b */
        public static final c f100902b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a */
        public final long f100903a;

        public c(long j10) {
            this.f100903a = j10;
        }
    }

    void release();

    /* JADX INFO: renamed from: y2.q0$b */
    public static final class b {

        /* JADX INFO: renamed from: A */
        public InterfaceC20512w2 f100865A;

        /* JADX INFO: renamed from: B */
        public long f100866B;

        /* JADX INFO: renamed from: C */
        public long f100867C;

        /* JADX INFO: renamed from: D */
        public boolean f100868D;

        /* JADX INFO: renamed from: E */
        public boolean f100869E;

        /* JADX INFO: renamed from: F */
        public C20498t3 f100870F;

        /* JADX INFO: renamed from: G */
        public boolean f100871G;

        /* JADX INFO: renamed from: H */
        public boolean f100872H;

        /* JADX INFO: renamed from: I */
        public String f100873I;

        /* JADX INFO: renamed from: J */
        public boolean f100874J;

        /* JADX INFO: renamed from: K */
        public InterfaceC20457m4 f100875K;

        /* JADX INFO: renamed from: a */
        public final Context f100876a;

        /* JADX INFO: renamed from: b */
        public InterfaceC18614i f100877b;

        /* JADX INFO: renamed from: c */
        public long f100878c;

        /* JADX INFO: renamed from: d */
        public InterfaceC14897t<InterfaceC20385a4> f100879d;

        /* JADX INFO: renamed from: e */
        public InterfaceC14897t<InterfaceC13505c0.a> f100880e;

        /* JADX INFO: renamed from: f */
        public InterfaceC14897t<AbstractC14121e0> f100881f;

        /* JADX INFO: renamed from: g */
        public InterfaceC14897t<InterfaceC20517x2> f100882g;

        /* JADX INFO: renamed from: h */
        public InterfaceC14897t<InterfaceC14466d> f100883h;

        /* JADX INFO: renamed from: i */
        public InterfaceC14884g<InterfaceC18614i, InterfaceC20937a> f100884i;

        /* JADX INFO: renamed from: j */
        public Looper f100885j;

        /* JADX INFO: renamed from: k */
        public int f100886k;

        /* JADX INFO: renamed from: l */
        public C17563h0 f100887l;

        /* JADX INFO: renamed from: m */
        public C17550b f100888m;

        /* JADX INFO: renamed from: n */
        public boolean f100889n;

        /* JADX INFO: renamed from: o */
        public int f100890o;

        /* JADX INFO: renamed from: p */
        public boolean f100891p;

        /* JADX INFO: renamed from: q */
        public boolean f100892q;

        /* JADX INFO: renamed from: r */
        public boolean f100893r;

        /* JADX INFO: renamed from: s */
        public int f100894s;

        /* JADX INFO: renamed from: t */
        public int f100895t;

        /* JADX INFO: renamed from: u */
        public boolean f100896u;

        /* JADX INFO: renamed from: v */
        public C20397c4 f100897v;

        /* JADX INFO: renamed from: w */
        public C20391b4 f100898w;

        /* JADX INFO: renamed from: x */
        public long f100899x;

        /* JADX INFO: renamed from: y */
        public long f100900y;

        /* JADX INFO: renamed from: z */
        public long f100901z;

        public b(Context context, InterfaceC14897t<InterfaceC20385a4> interfaceC14897t, InterfaceC14897t<InterfaceC13505c0.a> interfaceC14897t2, InterfaceC14897t<AbstractC14121e0> interfaceC14897t3, InterfaceC14897t<InterfaceC20517x2> interfaceC14897t4, InterfaceC14897t<InterfaceC14466d> interfaceC14897t5, InterfaceC14884g<InterfaceC18614i, InterfaceC20937a> interfaceC14884g) {
            this.f100876a = (Context) C18598a.m90016e(context);
            this.f100879d = interfaceC14897t;
            this.f100880e = interfaceC14897t2;
            this.f100881f = interfaceC14897t3;
            this.f100882g = interfaceC14897t4;
            this.f100883h = interfaceC14897t5;
            this.f100884i = interfaceC14884g;
            this.f100885j = C18643w0.m90386S();
            this.f100888m = C17550b.f89404h;
            this.f100890o = 0;
            this.f100894s = 1;
            this.f100895t = 0;
            this.f100896u = true;
            this.f100897v = C20397c4.f100596g;
            this.f100899x = 5000L;
            this.f100900y = BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
            this.f100901z = 3000L;
            this.f100898w = C20391b4.f100485i;
            this.f100865A = new C20446l.b().m96480a();
            this.f100877b = InterfaceC18614i.f94451a;
            this.f100866B = 500L;
            this.f100867C = 2000L;
            this.f100869E = true;
            this.f100873I = "";
            this.f100886k = -1000;
            this.f100875K = new C20470p();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC20385a4 m96551a(Context context) {
            return new C20464o(context);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ InterfaceC13505c0.a m96552b(Context context) {
            return new C13542q(context, new C15883m());
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ InterfaceC13505c0.a m96553c(Context context) {
            return new C13542q(context, new C15883m());
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ InterfaceC20517x2 m96554d(InterfaceC20517x2 interfaceC20517x2) {
            return interfaceC20517x2;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ InterfaceC13505c0.a m96555e(InterfaceC13505c0.a aVar) {
            return aVar;
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ AbstractC14121e0 m96557g(AbstractC14121e0 abstractC14121e0) {
            return abstractC14121e0;
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ InterfaceC20385a4 m96558h(InterfaceC20385a4 interfaceC20385a4) {
            return interfaceC20385a4;
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ AbstractC14121e0 m96559i(Context context) {
            return new C14131n(context);
        }

        /* JADX INFO: renamed from: j */
        public InterfaceC20477q0 m96560j() {
            C18598a.m90018g(!this.f100871G);
            this.f100871G = true;
            return new C20395c2(this, null);
        }

        /* JADX INFO: renamed from: k */
        public b m96561k(boolean z10) {
            C18598a.m90018g(!this.f100871G);
            this.f100874J = z10;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m96562l(InterfaceC18614i interfaceC18614i) {
            C18598a.m90018g(!this.f100871G);
            this.f100877b = interfaceC18614i;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m96563m(final InterfaceC20517x2 interfaceC20517x2) {
            C18598a.m90018g(!this.f100871G);
            C18598a.m90016e(interfaceC20517x2);
            this.f100882g = new InterfaceC14897t() { // from class: y2.r0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96554d(interfaceC20517x2);
                }
            };
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m96564n(Looper looper) {
            C18598a.m90018g(!this.f100871G);
            C18598a.m90016e(looper);
            this.f100885j = looper;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m96565o(final InterfaceC13505c0.a aVar) {
            C18598a.m90018g(!this.f100871G);
            C18598a.m90016e(aVar);
            this.f100880e = new InterfaceC14897t() { // from class: y2.u0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96555e(aVar);
                }
            };
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m96566p(final AbstractC14121e0 abstractC14121e0) {
            C18598a.m90018g(!this.f100871G);
            C18598a.m90016e(abstractC14121e0);
            this.f100881f = new InterfaceC14897t() { // from class: y2.t0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96557g(abstractC14121e0);
                }
            };
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m96567q(boolean z10) {
            C18598a.m90018g(!this.f100871G);
            this.f100869E = z10;
            return this;
        }

        public b(final Context context, final InterfaceC20385a4 interfaceC20385a4) {
            this(context, new InterfaceC14897t() { // from class: y2.v0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96558h(interfaceC20385a4);
                }
            }, new InterfaceC14897t() { // from class: y2.w0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96552b(context);
                }
            });
            C18598a.m90016e(interfaceC20385a4);
        }

        public b(final Context context, InterfaceC14897t<InterfaceC20385a4> interfaceC14897t, InterfaceC14897t<InterfaceC13505c0.a> interfaceC14897t2) {
            this(context, interfaceC14897t, interfaceC14897t2, new InterfaceC14897t() { // from class: y2.x0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96559i(context);
                }
            }, new InterfaceC14897t() { // from class: y2.y0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return new C20452m();
                }
            }, new InterfaceC14897t() { // from class: y2.z0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return C14470h.m75723l(context);
                }
            }, new InterfaceC14884g() { // from class: y2.a1
                @Override // p416jg.InterfaceC14884g
                public final Object apply(Object obj) {
                    return new C21005n1((InterfaceC18614i) obj);
                }
            });
        }

        public b(final Context context) {
            this(context, new InterfaceC14897t() { // from class: y2.b1
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96551a(context);
                }
            }, new InterfaceC14897t() { // from class: y2.s0
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return InterfaceC20477q0.b.m96553c(context);
                }
            });
        }
    }
}
