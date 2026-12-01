package p590r;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Log;
import android.util.Rational;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import p002a1.C0064c;
import p022b0.AbstractC1391m;
import p022b0.C1374h2;
import p022b0.C1399o;
import p022b0.C1412r0;
import p022b0.InterfaceC1349c0;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1431w;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;
import p564q.C17527a;
import p668v.C19156l;
import p742y.C20303h1;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: r.r3 */
/* JADX INFO: loaded from: classes.dex */
public class C17912r3 {

    /* JADX INFO: renamed from: x */
    public static final MeteringRectangle[] f92018x = new MeteringRectangle[0];

    /* JADX INFO: renamed from: a */
    public final C17932v f92019a;

    /* JADX INFO: renamed from: b */
    public final Executor f92020b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f92021c;

    /* JADX INFO: renamed from: f */
    public final C19156l f92024f;

    /* JADX INFO: renamed from: i */
    public ScheduledFuture<?> f92027i;

    /* JADX INFO: renamed from: j */
    public ScheduledFuture<?> f92028j;

    /* JADX INFO: renamed from: q */
    public MeteringRectangle[] f92035q;

    /* JADX INFO: renamed from: r */
    public MeteringRectangle[] f92036r;

    /* JADX INFO: renamed from: s */
    public MeteringRectangle[] f92037s;

    /* JADX INFO: renamed from: t */
    public C0064c.a<Object> f92038t;

    /* JADX INFO: renamed from: u */
    public C0064c.a<Void> f92039u;

    /* JADX INFO: renamed from: v */
    public boolean f92040v;

    /* JADX INFO: renamed from: w */
    public C17932v.c f92041w;

    /* JADX INFO: renamed from: d */
    public volatile boolean f92022d = false;

    /* JADX INFO: renamed from: e */
    public volatile Rational f92023e = null;

    /* JADX INFO: renamed from: g */
    public boolean f92025g = false;

    /* JADX INFO: renamed from: h */
    public Integer f92026h = 0;

    /* JADX INFO: renamed from: k */
    public long f92029k = 0;

    /* JADX INFO: renamed from: l */
    public boolean f92030l = false;

    /* JADX INFO: renamed from: m */
    public boolean f92031m = false;

    /* JADX INFO: renamed from: n */
    public int f92032n = 1;

    /* JADX INFO: renamed from: o */
    public C17932v.c f92033o = null;

    /* JADX INFO: renamed from: p */
    public C17932v.c f92034p = null;

    /* JADX INFO: renamed from: r.r3$a */
    public class a extends AbstractC1391m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0064c.a f92042a;

        public a(C0064c.a aVar) {
            this.f92042a = aVar;
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: a */
        public void mo7404a(int i10) {
            C0064c.a aVar = this.f92042a;
            if (aVar != null) {
                aVar.m267f(new InterfaceC20321m.a("Camera is closed"));
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
            C0064c.a aVar = this.f92042a;
            if (aVar != null) {
                aVar.m264c(interfaceC1431w);
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: c */
        public void mo7405c(int i10, C1399o c1399o) {
            C0064c.a aVar = this.f92042a;
            if (aVar != null) {
                aVar.m267f(new InterfaceC1349c0.c(c1399o));
            }
        }
    }

    /* JADX INFO: renamed from: r.r3$b */
    public class b extends AbstractC1391m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0064c.a f92044a;

        public b(C0064c.a aVar) {
            this.f92044a = aVar;
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: a */
        public void mo7404a(int i10) {
            C0064c.a aVar = this.f92044a;
            if (aVar != null) {
                aVar.m267f(new InterfaceC20321m.a("Camera is closed"));
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
            if (this.f92044a != null) {
                C20303h1.m95784a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f92044a.m264c(null);
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: c */
        public void mo7405c(int i10, C1399o c1399o) {
            C0064c.a aVar = this.f92044a;
            if (aVar != null) {
                aVar.m267f(new InterfaceC1349c0.c(c1399o));
            }
        }
    }

    public C17912r3(C17932v c17932v, ScheduledExecutorService scheduledExecutorService, Executor executor, C1374h2 c1374h2) {
        MeteringRectangle[] meteringRectangleArr = f92018x;
        this.f92035q = meteringRectangleArr;
        this.f92036r = meteringRectangleArr;
        this.f92037s = meteringRectangleArr;
        this.f92038t = null;
        this.f92039u = null;
        this.f92040v = false;
        this.f92041w = null;
        this.f92019a = c17932v;
        this.f92020b = executor;
        this.f92021c = scheduledExecutorService;
        this.f92024f = new C19156l(c1374h2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m87427a(C17912r3 c17912r3, int i10, long j10, TotalCaptureResult totalCaptureResult) {
        c17912r3.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !C17932v.m87492P(totalCaptureResult, j10)) {
            return false;
        }
        c17912r3.m87438l();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m87428b(C17912r3 c17912r3, boolean z10, C0064c.a aVar) {
        c17912r3.f92019a.m87517R(c17912r3.f92041w);
        c17912r3.f92040v = z10;
        c17912r3.m87441o(aVar);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m87429c(final C17912r3 c17912r3, final boolean z10, final C0064c.a aVar) {
        c17912r3.f92020b.execute(new Runnable() { // from class: r.n3
            @Override // java.lang.Runnable
            public final void run() {
                C17912r3.m87428b(this.f91972a, z10, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m87431e(C17912r3 c17912r3, long j10, C0064c.a aVar, TotalCaptureResult totalCaptureResult) {
        c17912r3.getClass();
        boolean z10 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        C20303h1.m95784a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z10);
        if (z10 != c17912r3.f92040v || !C17932v.m87492P(totalCaptureResult, j10)) {
            return false;
        }
        C20303h1.m95784a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z10);
        if (aVar != null) {
            aVar.m264c(null);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m87432f(final C17912r3 c17912r3, final C0064c.a aVar) {
        c17912r3.f92020b.execute(new Runnable() { // from class: r.o3
            @Override // java.lang.Runnable
            public final void run() {
                this.f91979a.m87451y(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    /* JADX INFO: renamed from: g */
    public void m87433g(C17527a.a aVar) {
        int iM87444r = this.f92025g ? 1 : m87444r();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer numValueOf = Integer.valueOf(this.f92019a.m87507F(iM87444r));
        InterfaceC1420t0.c cVar = InterfaceC1420t0.c.REQUIRED;
        aVar.m85558g(key, numValueOf, cVar);
        MeteringRectangle[] meteringRectangleArr = this.f92035q;
        if (meteringRectangleArr.length != 0) {
            aVar.m85558g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, cVar);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f92036r;
        if (meteringRectangleArr2.length != 0) {
            aVar.m85558g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, cVar);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f92037s;
        if (meteringRectangleArr3.length != 0) {
            aVar.m85558g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, cVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m87434h(boolean z10, boolean z11) {
        if (this.f92022d) {
            C1412r0.a aVar = new C1412r0.a();
            aVar.m7549v(true);
            aVar.m7548u(this.f92032n);
            C17527a.a aVar2 = new C17527a.a();
            if (z10) {
                aVar2.m85557f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z11) {
                aVar2.m85557f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.m7534e(aVar2.m85554c());
            this.f92019a.m87524Y(Collections.singletonList(aVar.m7537h()));
        }
    }

    /* JADX INFO: renamed from: i */
    public void m87435i(C0064c.a<Void> aVar) {
        m87443q("Cancelled by another cancelFocusAndMetering()");
        m87442p("Cancelled by cancelFocusAndMetering()");
        this.f92039u = aVar;
        m87439m();
        m87437k();
        if (m87449w()) {
            m87434h(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f92018x;
        this.f92035q = meteringRectangleArr;
        this.f92036r = meteringRectangleArr;
        this.f92037s = meteringRectangleArr;
        this.f92025g = false;
        final long jM87526a0 = this.f92019a.m87526a0();
        if (this.f92039u != null) {
            final int iM87507F = this.f92019a.m87507F(m87444r());
            C17932v.c cVar = new C17932v.c() { // from class: r.q3
                @Override // p590r.C17932v.c
                /* JADX INFO: renamed from: a */
                public final boolean mo87055a(TotalCaptureResult totalCaptureResult) {
                    return C17912r3.m87427a(this.f92010a, iM87507F, jM87526a0, totalCaptureResult);
                }
            };
            this.f92034p = cVar;
            this.f92019a.m87528u(cVar);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m87436j() {
        m87435i(null);
    }

    /* JADX INFO: renamed from: k */
    public final void m87437k() {
        ScheduledFuture<?> scheduledFuture = this.f92028j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f92028j = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m87438l() {
        C0064c.a<Void> aVar = this.f92039u;
        if (aVar != null) {
            aVar.m264c(null);
            this.f92039u = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m87439m() {
        ScheduledFuture<?> scheduledFuture = this.f92027i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f92027i = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public InterfaceFutureC16850n<Void> m87440n(final boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in API " + i10);
            return C13238n.m71009p(null);
        }
        if (this.f92019a.m87506D(5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return C13238n.m71009p(null);
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        return C0064c.m261a(new C0064c.c() { // from class: r.l3
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C17912r3.m87429c(this.f91872a, z10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final void m87441o(final C0064c.a<Void> aVar) {
        if (!this.f92022d) {
            if (aVar != null) {
                aVar.m267f(new InterfaceC20321m.a("Camera is not active."));
            }
        } else {
            final long jM87526a0 = this.f92019a.m87526a0();
            C17932v.c cVar = new C17932v.c() { // from class: r.p3
                @Override // p590r.C17932v.c
                /* JADX INFO: renamed from: a */
                public final boolean mo87055a(TotalCaptureResult totalCaptureResult) {
                    return C17912r3.m87431e(this.f91999a, jM87526a0, aVar, totalCaptureResult);
                }
            };
            this.f92041w = cVar;
            this.f92019a.m87528u(cVar);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m87442p(String str) {
        this.f92019a.m87517R(this.f92033o);
        C0064c.a<Object> aVar = this.f92038t;
        if (aVar != null) {
            aVar.m267f(new InterfaceC20321m.a(str));
            this.f92038t = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m87443q(String str) {
        this.f92019a.m87517R(this.f92034p);
        C0064c.a<Void> aVar = this.f92039u;
        if (aVar != null) {
            aVar.m267f(new InterfaceC20321m.a(str));
            this.f92039u = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public int m87444r() {
        return this.f92032n != 3 ? 4 : 3;
    }

    /* JADX INFO: renamed from: s */
    public boolean m87445s() {
        return this.f92040v;
    }

    /* JADX INFO: renamed from: t */
    public void m87446t(boolean z10) {
        if (z10 == this.f92022d) {
            return;
        }
        this.f92022d = z10;
        if (this.f92022d) {
            return;
        }
        m87436j();
    }

    /* JADX INFO: renamed from: u */
    public void m87447u(Rational rational) {
        this.f92023e = rational;
    }

    /* JADX INFO: renamed from: v */
    public void m87448v(int i10) {
        this.f92032n = i10;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m87449w() {
        return this.f92035q.length > 0;
    }

    /* JADX INFO: renamed from: x */
    public InterfaceFutureC16850n<Void> m87450x() {
        return C0064c.m261a(new C0064c.c() { // from class: r.m3
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C17912r3.m87432f(this.f91882a, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public void m87451y(C0064c.a<Void> aVar) {
        C20303h1.m95784a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f92022d) {
            if (aVar != null) {
                aVar.m267f(new InterfaceC20321m.a("Camera is not active."));
                return;
            }
            return;
        }
        C1412r0.a aVar2 = new C1412r0.a();
        aVar2.m7548u(this.f92032n);
        aVar2.m7549v(true);
        C17527a.a aVar3 = new C17527a.a();
        aVar3.m85557f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.m7534e(aVar3.m85554c());
        aVar2.m7532c(new b(aVar));
        this.f92019a.m87524Y(Collections.singletonList(aVar2.m7537h()));
    }

    /* JADX INFO: renamed from: z */
    public void m87452z(C0064c.a<InterfaceC1431w> aVar, boolean z10) {
        if (!this.f92022d) {
            if (aVar != null) {
                aVar.m267f(new InterfaceC20321m.a("Camera is not active."));
                return;
            }
            return;
        }
        C1412r0.a aVar2 = new C1412r0.a();
        aVar2.m7548u(this.f92032n);
        aVar2.m7549v(true);
        C17527a.a aVar3 = new C17527a.a();
        aVar3.m85557f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z10) {
            aVar3.m85558g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f92019a.m87506D(1)), InterfaceC1420t0.c.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.m7534e(aVar3.m85554c());
        aVar2.m7532c(new a(aVar));
        this.f92019a.m87524Y(Collections.singletonList(aVar2.m7537h()));
    }
}
