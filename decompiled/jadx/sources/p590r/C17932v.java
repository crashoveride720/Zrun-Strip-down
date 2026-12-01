package p590r;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.core.ImageCapture;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import p001a0.InterfaceC0030k;
import p002a1.C0064c;
import p022b0.AbstractC1391m;
import p022b0.C1374h2;
import p022b0.C1398n2;
import p022b0.C1399o;
import p022b0.C1412r0;
import p022b0.C1434w2;
import p022b0.InterfaceC1349c0;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1431w;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p518og.InterfaceFutureC16850n;
import p564q.C17527a;
import p615s.C18268b0;
import p630t1.C18595i;
import p668v.C19143a;
import p668v.C19145b;
import p715x.C19813g;
import p715x.C19816j;
import p742y.C20303h1;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: r.v */
/* JADX INFO: loaded from: classes.dex */
public class C17932v implements InterfaceC1349c0 {

    /* JADX INFO: renamed from: b */
    public final b f92094b;

    /* JADX INFO: renamed from: c */
    public final Executor f92095c;

    /* JADX INFO: renamed from: d */
    public final Object f92096d = new Object();

    /* JADX INFO: renamed from: e */
    public final C18268b0 f92097e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1349c0.d f92098f;

    /* JADX INFO: renamed from: g */
    public final C1398n2.b f92099g;

    /* JADX INFO: renamed from: h */
    public final C17912r3 f92100h;

    /* JADX INFO: renamed from: i */
    public final C17810b5 f92101i;

    /* JADX INFO: renamed from: j */
    public final C17955y4 f92102j;

    /* JADX INFO: renamed from: k */
    public final C17864j3 f92103k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17824d5 f92104l;

    /* JADX INFO: renamed from: m */
    public final C19813g f92105m;

    /* JADX INFO: renamed from: n */
    public final C17799a1 f92106n;

    /* JADX INFO: renamed from: o */
    public final C17803a5 f92107o;

    /* JADX INFO: renamed from: p */
    public int f92108p;

    /* JADX INFO: renamed from: q */
    public ImageCapture.InterfaceC0661g f92109q;

    /* JADX INFO: renamed from: r */
    public volatile boolean f92110r;

    /* JADX INFO: renamed from: s */
    public volatile int f92111s;

    /* JADX INFO: renamed from: t */
    public final C19143a f92112t;

    /* JADX INFO: renamed from: u */
    public final C19145b f92113u;

    /* JADX INFO: renamed from: v */
    public final AtomicLong f92114v;

    /* JADX INFO: renamed from: w */
    public volatile InterfaceFutureC16850n<Void> f92115w;

    /* JADX INFO: renamed from: x */
    public int f92116x;

    /* JADX INFO: renamed from: y */
    public long f92117y;

    /* JADX INFO: renamed from: z */
    public final a f92118z;

    /* JADX INFO: renamed from: r.v$a */
    public static final class a extends AbstractC1391m {

        /* JADX INFO: renamed from: a */
        public Set<AbstractC1391m> f92119a = new HashSet();

        /* JADX INFO: renamed from: b */
        public Map<AbstractC1391m, Executor> f92120b = new ArrayMap();

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: a */
        public void mo7404a(final int i10) {
            for (final AbstractC1391m abstractC1391m : this.f92119a) {
                try {
                    this.f92120b.get(abstractC1391m).execute(new Runnable() { // from class: r.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1391m.mo7404a(i10);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C20303h1.m95787d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(final int i10, final InterfaceC1431w interfaceC1431w) {
            for (final AbstractC1391m abstractC1391m : this.f92119a) {
                try {
                    this.f92120b.get(abstractC1391m).execute(new Runnable() { // from class: r.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1391m.mo3109b(i10, interfaceC1431w);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C20303h1.m95787d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: c */
        public void mo7405c(final int i10, final C1399o c1399o) {
            for (final AbstractC1391m abstractC1391m : this.f92119a) {
                try {
                    this.f92120b.get(abstractC1391m).execute(new Runnable() { // from class: r.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1391m.mo7405c(i10, c1399o);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C20303h1.m95787d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public void m87537i(Executor executor, AbstractC1391m abstractC1391m) {
            this.f92119a.add(abstractC1391m);
            this.f92120b.put(abstractC1391m, executor);
        }

        /* JADX INFO: renamed from: j */
        public void m87538j(AbstractC1391m abstractC1391m) {
            this.f92119a.remove(abstractC1391m);
            this.f92120b.remove(abstractC1391m);
        }
    }

    /* JADX INFO: renamed from: r.v$b */
    public static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a */
        public final Set<c> f92121a = new HashSet();

        /* JADX INFO: renamed from: b */
        public final Executor f92122b;

        public b(Executor executor) {
            this.f92122b = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m87539a(b bVar, TotalCaptureResult totalCaptureResult) {
            bVar.getClass();
            HashSet hashSet = new HashSet();
            for (c cVar : bVar.f92121a) {
                if (cVar.mo87055a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            bVar.f92121a.removeAll(hashSet);
        }

        /* JADX INFO: renamed from: b */
        public void m87540b(c cVar) {
            this.f92121a.add(cVar);
        }

        /* JADX INFO: renamed from: c */
        public void m87541c(c cVar) {
            this.f92121a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f92122b.execute(new Runnable() { // from class: r.w
                @Override // java.lang.Runnable
                public final void run() {
                    C17932v.b.m87539a(this.f92129a, totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: r.v$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo87055a(TotalCaptureResult totalCaptureResult);
    }

    public C17932v(C18268b0 c18268b0, ScheduledExecutorService scheduledExecutorService, Executor executor, InterfaceC1349c0.d dVar, C1374h2 c1374h2) {
        C1398n2.b bVar = new C1398n2.b();
        this.f92099g = bVar;
        this.f92108p = 0;
        this.f92110r = false;
        this.f92111s = 2;
        this.f92114v = new AtomicLong(0L);
        this.f92115w = C13238n.m71009p(null);
        this.f92116x = 1;
        this.f92117y = 0L;
        a aVar = new a();
        this.f92118z = aVar;
        this.f92097e = c18268b0;
        this.f92098f = dVar;
        this.f92095c = executor;
        this.f92107o = new C17803a5(executor);
        b bVar2 = new b(executor);
        this.f92094b = bVar2;
        bVar.m7470x(this.f92116x);
        bVar.m7457j(C17923t2.m87473f(bVar2));
        bVar.m7457j(aVar);
        this.f92103k = new C17864j3(this, c18268b0, executor);
        this.f92100h = new C17912r3(this, scheduledExecutorService, executor, c1374h2);
        this.f92101i = new C17810b5(this, c18268b0, executor);
        this.f92102j = new C17955y4(this, c18268b0, executor);
        this.f92104l = new C17852h5(c18268b0);
        this.f92112t = new C19143a(c1374h2);
        this.f92113u = new C19145b(c1374h2);
        this.f92105m = new C19813g(this, executor);
        this.f92106n = new C17799a1(this, c18268b0, c1374h2, executor, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: E */
    public static int m87490E(C18268b0 c18268b0, int i10) {
        int[] iArr = (int[]) c18268b0.m88811a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m87491O(i10, iArr)) {
            return i10;
        }
        return m87491O(1, iArr) ? 1 : 0;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m87491O(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m87492P(TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof C1434w2) && (l10 = (Long) ((C1434w2) tag).m7620d("CameraControlSessionUpdateId")) != null && l10.longValue() >= j10;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m87493k() {
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m87494l() {
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Object m87498p(C17932v c17932v, final long j10, final C0064c.a aVar) {
        c17932v.getClass();
        c17932v.m87528u(new c() { // from class: r.j
            @Override // p590r.C17932v.c
            /* JADX INFO: renamed from: a */
            public final boolean mo87055a(TotalCaptureResult totalCaptureResult) {
                return C17932v.m87502t(j10, aVar, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j10;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Object m87499q(final C17932v c17932v, final C0064c.a aVar) {
        c17932v.f92095c.execute(new Runnable() { // from class: r.q
            @Override // java.lang.Runnable
            public final void run() {
                C17932v c17932v2 = this.f92003a;
                C13238n.m71013t(c17932v2.m87527b0(c17932v2.m87526a0()), aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m87502t(long j10, C0064c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!m87492P(totalCaptureResult, j10)) {
            return false;
        }
        aVar.m264c(null);
        return true;
    }

    /* JADX INFO: renamed from: A */
    public ImageCapture.InterfaceC0661g m87503A() {
        return this.f92109q;
    }

    /* JADX INFO: renamed from: B */
    public C1398n2 m87504B() {
        this.f92099g.m7470x(this.f92116x);
        this.f92099g.m7466t(m87505C());
        this.f92099g.m7461n("CameraControlSessionUpdateId", Long.valueOf(this.f92117y));
        return this.f92099g.m7462o();
    }

    /* JADX INFO: renamed from: C */
    public InterfaceC1420t0 m87505C() {
        C17527a.a aVar = new C17527a.a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        InterfaceC1420t0.c cVar = InterfaceC1420t0.c.REQUIRED;
        aVar.m85558g(key, 1, cVar);
        this.f92100h.m87433g(aVar);
        this.f92112t.m92625a(aVar);
        this.f92101i.m87116a(aVar);
        int iM92627a = this.f92100h.m87445s() ? 5 : 1;
        if (this.f92110r) {
            aVar.m85558g(CaptureRequest.FLASH_MODE, 2, cVar);
        } else {
            int i10 = this.f92111s;
            if (i10 == 0) {
                iM92627a = this.f92113u.m92627a(2);
            } else if (i10 == 1) {
                iM92627a = 3;
            } else if (i10 == 2) {
                iM92627a = 1;
            }
        }
        aVar.m85558g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m87506D(iM92627a)), cVar);
        aVar.m85558g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(m87508G(1)), cVar);
        this.f92103k.m87306c(aVar);
        this.f92105m.m94447i(aVar);
        return aVar.m85554c();
    }

    /* JADX INFO: renamed from: D */
    public int m87506D(int i10) {
        return m87490E(this.f92097e, i10);
    }

    /* JADX INFO: renamed from: F */
    public int m87507F(int i10) {
        int[] iArr = (int[]) this.f92097e.m88811a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m87491O(i10, iArr)) {
            return i10;
        }
        if (m87491O(4, iArr)) {
            return 4;
        }
        return m87491O(1, iArr) ? 1 : 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m87508G(int i10) {
        int[] iArr = (int[]) this.f92097e.m88811a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (m87491O(i10, iArr)) {
            return i10;
        }
        return m87491O(1, iArr) ? 1 : 0;
    }

    /* JADX INFO: renamed from: H */
    public C17955y4 m87509H() {
        return this.f92102j;
    }

    /* JADX INFO: renamed from: I */
    public int m87510I() {
        int i10;
        synchronized (this.f92096d) {
            i10 = this.f92108p;
        }
        return i10;
    }

    /* JADX INFO: renamed from: J */
    public C17810b5 m87511J() {
        return this.f92101i;
    }

    /* JADX INFO: renamed from: K */
    public InterfaceC17824d5 m87512K() {
        return this.f92104l;
    }

    /* JADX INFO: renamed from: L */
    public void m87513L() {
        synchronized (this.f92096d) {
            this.f92108p++;
        }
    }

    /* JADX INFO: renamed from: M */
    public final boolean m87514M() {
        return m87510I() > 0;
    }

    /* JADX INFO: renamed from: N */
    public boolean m87515N() {
        int iM87077a = this.f92107o.m87077a();
        C20303h1.m95784a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iM87077a);
        return iM87077a > 0;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m87516Q() {
        return this.f92110r;
    }

    /* JADX INFO: renamed from: R */
    public void m87517R(c cVar) {
        this.f92094b.m87541c(cVar);
    }

    /* JADX INFO: renamed from: S */
    public void m87518S(final AbstractC1391m abstractC1391m) {
        this.f92095c.execute(new Runnable() { // from class: r.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f92014a.f92118z.m87538j(abstractC1391m);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public void m87519T() {
        m87522W(1);
    }

    /* JADX INFO: renamed from: U */
    public void m87520U(boolean z10) {
        C20303h1.m95784a("Camera2CameraControlImp", "setActive: isActive = " + z10);
        this.f92100h.m87446t(z10);
        this.f92101i.m87118f(z10);
        this.f92102j.m87567g(z10);
        this.f92103k.m87305b(z10);
        this.f92105m.m94453o(z10);
        if (z10) {
            return;
        }
        this.f92109q = null;
        this.f92107o.m87078b();
    }

    /* JADX INFO: renamed from: V */
    public void m87521V(Rational rational) {
        this.f92100h.m87447u(rational);
    }

    /* JADX INFO: renamed from: W */
    public void m87522W(int i10) {
        this.f92116x = i10;
        this.f92100h.m87448v(i10);
        this.f92106n.m87031g(this.f92116x);
    }

    /* JADX INFO: renamed from: X */
    public void m87523X(boolean z10) {
        this.f92104l.mo87157d(z10);
    }

    /* JADX INFO: renamed from: Y */
    public void m87524Y(List<C1412r0> list) {
        this.f92098f.mo7211b(list);
    }

    /* JADX INFO: renamed from: Z */
    public InterfaceFutureC16850n<Void> m87525Z() {
        return C13238n.m71012s(C0064c.m261a(new C0064c.c() { // from class: r.o
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C17932v.m87499q(this.f91977a, aVar);
            }
        }));
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: a */
    public void mo7200a(C1398n2.b bVar) {
        this.f92104l.mo87154a(bVar);
    }

    /* JADX INFO: renamed from: a0 */
    public long m87526a0() {
        this.f92117y = this.f92114v.getAndIncrement();
        this.f92098f.mo7210a();
        return this.f92117y;
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: b */
    public InterfaceFutureC16850n<List<Void>> mo7201b(final List<C1412r0> list, final int i10, final int i11) {
        if (m87514M()) {
            final int iM87532y = m87532y();
            return C13228d.m70989a(C13238n.m71012s(this.f92115w)).m70993f(new InterfaceC13225a() { // from class: r.k
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return this.f91848a.f92106n.m87032h(list, i10, iM87532y, i11);
                }
            }, this.f92095c);
        }
        C20303h1.m95795l("Camera2CameraControlImp", "Camera is not active.");
        return C13238n.m71007n(new InterfaceC20321m.a("Camera is not active."));
    }

    /* JADX INFO: renamed from: b0 */
    public final InterfaceFutureC16850n<Void> m87527b0(final long j10) {
        return C0064c.m261a(new C0064c.c() { // from class: r.i
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C17932v.m87498p(this.f91808a, j10, aVar);
            }
        });
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: c */
    public void mo7202c(InterfaceC1420t0 interfaceC1420t0) {
        this.f92105m.m94445g(C19816j.a.m94460e(interfaceC1420t0).m94461d()).mo245e(new Runnable() { // from class: r.m
            @Override // java.lang.Runnable
            public final void run() {
                C17932v.m87493k();
            }
        }, C12936a.m69824a());
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: d */
    public Rect mo7203d() {
        Rect rect = (Rect) this.f92097e.m88811a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, 3000) : (Rect) C18595i.m90007g(rect);
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: e */
    public void mo7204e(int i10) {
        if (!m87514M()) {
            C20303h1.m95795l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f92111s = i10;
        C20303h1.m95784a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f92111s);
        InterfaceC17824d5 interfaceC17824d5 = this.f92104l;
        boolean z10 = true;
        if (this.f92111s != 1 && this.f92111s != 0) {
            z10 = false;
        }
        interfaceC17824d5.mo87156c(z10);
        this.f92115w = m87525Z();
    }

    @Override // p742y.InterfaceC20321m
    /* JADX INFO: renamed from: f */
    public InterfaceFutureC16850n<Void> mo7209f(boolean z10) {
        return !m87514M() ? C13238n.m71007n(new InterfaceC20321m.a("Camera is not active.")) : C13238n.m71012s(this.f92102j.m87564d(z10));
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: g */
    public InterfaceC1420t0 mo7205g() {
        return this.f92105m.m94452n();
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n<InterfaceC0030k> mo7206h(final int i10, final int i11) {
        if (m87514M()) {
            final int iM87532y = m87532y();
            return C13228d.m70989a(C13238n.m71012s(this.f92115w)).m70993f(new InterfaceC13225a() { // from class: r.n
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return C13238n.m71009p(this.f91885a.f92106n.m87029c(i10, iM87532y, i11));
                }
            }, this.f92095c);
        }
        C20303h1.m95795l("Camera2CameraControlImp", "Camera is not active.");
        return C13238n.m71007n(new InterfaceC20321m.a("Camera is not active."));
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: i */
    public void mo7207i(ImageCapture.InterfaceC0661g interfaceC0661g) {
        this.f92109q = interfaceC0661g;
    }

    @Override // p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: j */
    public void mo7208j() {
        this.f92105m.m94448j().mo245e(new Runnable() { // from class: r.p
            @Override // java.lang.Runnable
            public final void run() {
                C17932v.m87494l();
            }
        }, C12936a.m69824a());
    }

    /* JADX INFO: renamed from: u */
    public void m87528u(c cVar) {
        this.f92094b.m87540b(cVar);
    }

    /* JADX INFO: renamed from: v */
    public void m87529v(final Executor executor, final AbstractC1391m abstractC1391m) {
        this.f92095c.execute(new Runnable() { // from class: r.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f91861a.f92118z.m87537i(executor, abstractC1391m);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public void m87530w() {
        synchronized (this.f92096d) {
            try {
                int i10 = this.f92108p;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f92108p = i10 - 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m87531x(boolean z10) {
        this.f92110r = z10;
        if (!z10) {
            C1412r0.a aVar = new C1412r0.a();
            aVar.m7548u(this.f92116x);
            aVar.m7549v(true);
            C17527a.a aVar2 = new C17527a.a();
            aVar2.m85557f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(m87506D(1)));
            aVar2.m85557f(CaptureRequest.FLASH_MODE, 0);
            aVar.m7534e(aVar2.m85554c());
            m87524Y(Collections.singletonList(aVar.m7537h()));
        }
        m87526a0();
    }

    /* JADX INFO: renamed from: y */
    public int m87532y() {
        return this.f92111s;
    }

    /* JADX INFO: renamed from: z */
    public C17912r3 m87533z() {
        return this.f92100h;
    }
}
