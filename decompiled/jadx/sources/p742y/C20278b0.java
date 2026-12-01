package p742y;

import android.os.Handler;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p022b0.C1361e2;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1354d0;
import p022b0.InterfaceC1359e0;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1421t1;
import p318f0.InterfaceC13467m;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: y.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20278b0 implements InterfaceC13467m<C20274a0> {

    /* JADX INFO: renamed from: J */
    public static final InterfaceC1420t0.a<InterfaceC1359e0.a> f100082J = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.cameraFactoryProvider", InterfaceC1359e0.a.class);

    /* JADX INFO: renamed from: K */
    public static final InterfaceC1420t0.a<InterfaceC1354d0.a> f100083K = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.deviceSurfaceManagerProvider", InterfaceC1354d0.a.class);

    /* JADX INFO: renamed from: L */
    public static final InterfaceC1420t0.a<InterfaceC1362e3.c> f100084L = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.useCaseConfigFactoryProvider", InterfaceC1362e3.c.class);

    /* JADX INFO: renamed from: M */
    public static final InterfaceC1420t0.a<Executor> f100085M = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* JADX INFO: renamed from: N */
    public static final InterfaceC1420t0.a<Handler> f100086N = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* JADX INFO: renamed from: O */
    public static final InterfaceC1420t0.a<Integer> f100087O = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);

    /* JADX INFO: renamed from: P */
    public static final InterfaceC1420t0.a<C20345u> f100088P = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.availableCamerasLimiter", C20345u.class);

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC1420t0.a<Long> f100089Q = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);

    /* JADX INFO: renamed from: R */
    public static final InterfaceC1420t0.a<InterfaceC20341s1> f100090R = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.cameraProviderInitRetryPolicy", InterfaceC20341s1.class);

    /* JADX INFO: renamed from: S */
    public static final InterfaceC1420t0.a<C1361e2> f100091S = InterfaceC1420t0.a.m7581a("camerax.core.appConfig.quirksSettings", C1361e2.class);

    /* JADX INFO: renamed from: I */
    public final C1445z1 f100092I;

    /* JADX INFO: renamed from: y.b0$b */
    public interface b {
        C20278b0 getCameraXConfig();
    }

    public C20278b0(C1445z1 c1445z1) {
        this.f100092I = c1445z1;
    }

    /* JADX INFO: renamed from: Y */
    public C20345u m95730Y(C20345u c20345u) {
        return (C20345u) this.f100092I.mo7353h(f100088P, c20345u);
    }

    /* JADX INFO: renamed from: Z */
    public Executor m95731Z(Executor executor) {
        return (Executor) this.f100092I.mo7353h(f100085M, executor);
    }

    /* JADX INFO: renamed from: a0 */
    public InterfaceC1359e0.a m95732a0(InterfaceC1359e0.a aVar) {
        return (InterfaceC1359e0.a) this.f100092I.mo7353h(f100082J, aVar);
    }

    /* JADX INFO: renamed from: b0 */
    public long m95733b0() {
        return ((Long) this.f100092I.mo7353h(f100089Q, -1L)).longValue();
    }

    /* JADX INFO: renamed from: c0 */
    public InterfaceC20341s1 m95734c0() {
        InterfaceC20341s1 interfaceC20341s1 = (InterfaceC20341s1) this.f100092I.mo7353h(f100090R, InterfaceC20341s1.f100305b);
        Objects.requireNonNull(interfaceC20341s1);
        return interfaceC20341s1;
    }

    /* JADX INFO: renamed from: d0 */
    public InterfaceC1354d0.a m95735d0(InterfaceC1354d0.a aVar) {
        return (InterfaceC1354d0.a) this.f100092I.mo7353h(f100083K, aVar);
    }

    /* JADX INFO: renamed from: e0 */
    public C1361e2 m95736e0() {
        return (C1361e2) this.f100092I.mo7353h(f100091S, null);
    }

    /* JADX INFO: renamed from: f0 */
    public Handler m95737f0(Handler handler) {
        return (Handler) this.f100092I.mo7353h(f100086N, handler);
    }

    /* JADX INFO: renamed from: g0 */
    public InterfaceC1362e3.c m95738g0(InterfaceC1362e3.c cVar) {
        return (InterfaceC1362e3.c) this.f100092I.mo7353h(f100084L, cVar);
    }

    @Override // p022b0.InterfaceC1378i2
    /* JADX INFO: renamed from: q */
    public InterfaceC1420t0 mo7186q() {
        return this.f100092I;
    }

    /* JADX INFO: renamed from: y.b0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C1425u1 f100093a;

        public a(C1425u1 c1425u1) {
            this.f100093a = c1425u1;
            Class cls = (Class) c1425u1.mo7353h(InterfaceC13467m.f75434G, null);
            if (cls == null || cls.equals(C20274a0.class)) {
                m95743e(C20274a0.class);
            } else {
                C18113c0.m88308a("Invalid target class configuration for ", this, ": ", cls);
                throw null;
            }
        }

        /* JADX INFO: renamed from: a */
        public C20278b0 m95739a() {
            return new C20278b0(C1445z1.m7646a0(this.f100093a));
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC1421t1 m95740b() {
            return this.f100093a;
        }

        /* JADX INFO: renamed from: c */
        public a m95741c(InterfaceC1359e0.a aVar) {
            m95740b().mo7586v(C20278b0.f100082J, aVar);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m95742d(InterfaceC1354d0.a aVar) {
            m95740b().mo7586v(C20278b0.f100083K, aVar);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m95743e(Class<C20274a0> cls) {
            m95740b().mo7586v(InterfaceC13467m.f75434G, cls);
            if (m95740b().mo7353h(InterfaceC13467m.f75433F, null) == null) {
                m95744f(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m95744f(String str) {
            m95740b().mo7586v(InterfaceC13467m.f75433F, str);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m95745g(InterfaceC1362e3.c cVar) {
            m95740b().mo7586v(C20278b0.f100084L, cVar);
            return this;
        }

        public a() {
            this(C1425u1.m7593b0());
        }
    }
}
