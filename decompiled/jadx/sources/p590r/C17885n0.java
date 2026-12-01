package p590r;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.room.C1207l0;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.google.gson.C10591b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p002a1.C0064c;
import p022b0.AbstractC1338a;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1440y0;
import p022b0.C1344b0;
import p022b0.C1352c3;
import p022b0.C1393m1;
import p022b0.C1396n0;
import p022b0.C1398n2;
import p022b0.C1412r0;
import p022b0.C1413r1;
import p022b0.InterfaceC1349c0;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1406p2;
import p022b0.InterfaceC1437x1;
import p022b0.InterfaceC1439y;
import p270d0.C12936a;
import p278d8.C13026c;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p293e0.InterfaceC13227c;
import p502o0.C16627f;
import p518og.InterfaceFutureC16850n;
import p596r5.C17995a;
import p615s.C18265a;
import p615s.C18268b0;
import p615s.C18277g;
import p615s.C18294o0;
import p628t.C18553g;
import p630t1.C18595i;
import p644u.C18916c;
import p742y.AbstractC20312j2;
import p742y.AbstractC20348v;
import p742y.C20303h1;
import p742y.C20332p1;
import p742y.C20351w;
import p768z.InterfaceC20931a;

/* JADX INFO: renamed from: r.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17885n0 implements InterfaceC1368g0 {

    /* JADX INFO: renamed from: A */
    public C17948x3 f91889A;

    /* JADX INFO: renamed from: B */
    public final C17836f3 f91890B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC17858i4.b f91891C;

    /* JADX INFO: renamed from: D */
    public final Set<String> f91892D;

    /* JADX INFO: renamed from: E */
    public InterfaceC1439y f91893E;

    /* JADX INFO: renamed from: F */
    public final Object f91894F;

    /* JADX INFO: renamed from: G */
    public InterfaceC1406p2 f91895G;

    /* JADX INFO: renamed from: H */
    public boolean f91896H;

    /* JADX INFO: renamed from: I */
    public final C17850h3 f91897I;

    /* JADX INFO: renamed from: J */
    public final C18268b0 f91898J;

    /* JADX INFO: renamed from: K */
    public final C18553g f91899K;

    /* JADX INFO: renamed from: L */
    public final C17851h4 f91900L;

    /* JADX INFO: renamed from: M */
    public final h f91901M;

    /* JADX INFO: renamed from: a */
    public final C1352c3 f91902a;

    /* JADX INFO: renamed from: b */
    public final C18294o0 f91903b;

    /* JADX INFO: renamed from: c */
    public final Executor f91904c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f91905d;

    /* JADX INFO: renamed from: e */
    public volatile i f91906e = i.INITIALIZED;

    /* JADX INFO: renamed from: f */
    public final C1413r1<InterfaceC1368g0.a> f91907f;

    /* JADX INFO: renamed from: g */
    public final C17905q2 f91908g;

    /* JADX INFO: renamed from: h */
    public final C17932v f91909h;

    /* JADX INFO: renamed from: i */
    public final j f91910i;

    /* JADX INFO: renamed from: j */
    public final C17927u0 f91911j;

    /* JADX INFO: renamed from: k */
    public CameraDevice f91912k;

    /* JADX INFO: renamed from: l */
    public int f91913l;

    /* JADX INFO: renamed from: m */
    public InterfaceC17815c3 f91914m;

    /* JADX INFO: renamed from: n */
    public final AtomicInteger f91915n;

    /* JADX INFO: renamed from: o */
    public C0064c.a<Void> f91916o;

    /* JADX INFO: renamed from: p */
    public final Map<InterfaceC17815c3, InterfaceFutureC16850n<Void>> f91917p;

    /* JADX INFO: renamed from: q */
    public int f91918q;

    /* JADX INFO: renamed from: r */
    public final e f91919r;

    /* JADX INFO: renamed from: s */
    public final f f91920s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC20931a f91921t;

    /* JADX INFO: renamed from: u */
    public final C1396n0 f91922u;

    /* JADX INFO: renamed from: v */
    public final boolean f91923v;

    /* JADX INFO: renamed from: w */
    public final boolean f91924w;

    /* JADX INFO: renamed from: x */
    public boolean f91925x;

    /* JADX INFO: renamed from: y */
    public boolean f91926y;

    /* JADX INFO: renamed from: z */
    public boolean f91927z;

    /* JADX INFO: renamed from: r.n0$a */
    public class a implements InterfaceC17832f {
        public a() {
        }

        @Override // p590r.InterfaceC17832f
        /* JADX INFO: renamed from: a */
        public CamcorderProfile mo87174a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p590r.InterfaceC17832f
        /* JADX INFO: renamed from: b */
        public boolean mo87175b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    /* JADX INFO: renamed from: r.n0$b */
    public class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0064c.a f91929a;

        public b(C0064c.a aVar) {
            this.f91929a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            C17885n0.this.m87351U("openCameraConfigAndClose camera closed");
            this.f91929a.m264c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            C17885n0.this.m87351U("openCameraConfigAndClose camera disconnected");
            this.f91929a.m264c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            C17885n0.this.m87351U("openCameraConfigAndClose camera error " + i10);
            this.f91929a.m264c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            C17885n0.this.m87351U("openCameraConfigAndClose camera opened");
            InterfaceFutureC16850n interfaceFutureC16850nM87348R = C17885n0.this.m87348R(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            interfaceFutureC16850nM87348R.mo245e(new Runnable() { // from class: r.o0
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, C17885n0.this.f91904c);
        }
    }

    /* JADX INFO: renamed from: r.n0$c */
    public class c implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC17815c3 f91931a;

        public c(InterfaceC17815c3 interfaceC17815c3) {
            this.f91931a = interfaceC17815c3;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C17885n0.this.f91917p.remove(this.f91931a);
            int iOrdinal = C17885n0.this.f91906e.ordinal();
            if (iOrdinal != 1 && iOrdinal != 4) {
                if (iOrdinal != 5 && (iOrdinal != 6 || C17885n0.this.f91913l == 0)) {
                    return;
                } else {
                    C17885n0.this.m87351U("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (C17885n0.this.m87357e0()) {
                C17885n0 c17885n0 = C17885n0.this;
                if (c17885n0.f91912k != null) {
                    c17885n0.m87351U("closing camera");
                    C18265a.m88807a(C17885n0.this.f91912k);
                    C17885n0.this.f91912k = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r.n0$d */
    public class d implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC17815c3 f91933a;

        public d(InterfaceC17815c3 interfaceC17815c3) {
            this.f91933a = interfaceC17815c3;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            if (th2 instanceof AbstractC1440y0.a) {
                C1398n2 c1398n2M87353W = C17885n0.this.m87353W(((AbstractC1440y0.a) th2).m7643a());
                if (c1398n2M87353W != null) {
                    C17885n0.this.m87366n0(c1398n2M87353W);
                    return;
                }
                return;
            }
            boolean z10 = th2 instanceof CancellationException;
            C17885n0 c17885n0 = C17885n0.this;
            if (z10) {
                c17885n0.m87351U("Unable to configure camera cancelled");
                return;
            }
            i iVar = c17885n0.f91906e;
            i iVar2 = i.OPENED;
            if (iVar == iVar2) {
                C17885n0.this.m87372t0(iVar2, AbstractC20348v.a.m95988b(4, th2));
            }
            C20303h1.m95787d("Camera2CameraImpl", "Unable to configure camera " + C17885n0.this, th2);
            C17885n0 c17885n1 = C17885n0.this;
            if (c17885n1.f91914m == this.f91933a) {
                c17885n1.m87369q0(false);
            }
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            if (C17885n0.this.f91921t.mo94014b() == 2 && C17885n0.this.f91906e == i.OPENED) {
                C17885n0.this.m87371s0(i.CONFIGURED);
            }
        }
    }

    /* JADX INFO: renamed from: r.n0$e */
    public final class e extends CameraManager.AvailabilityCallback implements C1396n0.c {

        /* JADX INFO: renamed from: a */
        public final String f91935a;

        /* JADX INFO: renamed from: b */
        public boolean f91936b = true;

        public e(String str) {
            this.f91935a = str;
        }

        @Override // p022b0.C1396n0.c
        /* JADX INFO: renamed from: a */
        public void mo7428a() {
            if (C17885n0.this.f91906e == i.PENDING_OPEN) {
                C17885n0.this.m87340B0(false);
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m87381b() {
            return this.f91936b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f91935a.equals(str)) {
                this.f91936b = true;
                if (C17885n0.this.f91906e == i.PENDING_OPEN) {
                    C17885n0.this.m87340B0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f91935a.equals(str)) {
                this.f91936b = false;
            }
        }
    }

    /* JADX INFO: renamed from: r.n0$f */
    public final class f implements C1396n0.b {
        public f() {
        }

        @Override // p022b0.C1396n0.b
        /* JADX INFO: renamed from: a */
        public void mo7427a() {
            if (C17885n0.this.f91906e == i.OPENED) {
                C17885n0.this.m87364l0();
            }
        }
    }

    /* JADX INFO: renamed from: r.n0$g */
    public final class g implements InterfaceC1349c0.d {
        public g() {
        }

        @Override // p022b0.InterfaceC1349c0.d
        /* JADX INFO: renamed from: a */
        public void mo7210a() {
            C17885n0.this.m87341C0();
        }

        @Override // p022b0.InterfaceC1349c0.d
        /* JADX INFO: renamed from: b */
        public void mo7211b(List<C1412r0> list) {
            C17885n0.this.m87374v0((List) C18595i.m90007g(list));
        }
    }

    /* JADX INFO: renamed from: r.n0$i */
    public enum i {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* JADX INFO: renamed from: r.n0$j */
    public final class j extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a */
        public final Executor f91956a;

        /* JADX INFO: renamed from: b */
        public final ScheduledExecutorService f91957b;

        /* JADX INFO: renamed from: c */
        public b f91958c;

        /* JADX INFO: renamed from: d */
        public ScheduledFuture<?> f91959d;

        /* JADX INFO: renamed from: e */
        public final a f91960e;

        /* JADX INFO: renamed from: r.n0$j$a */
        public class a {

            /* JADX INFO: renamed from: a */
            public final long f91962a;

            /* JADX INFO: renamed from: b */
            public long f91963b = -1;

            public a(long j10) {
                this.f91962a = j10;
            }

            /* JADX INFO: renamed from: a */
            public boolean m87399a() {
                if (m87400b() < m87402d()) {
                    return true;
                }
                m87403e();
                return false;
            }

            /* JADX INFO: renamed from: b */
            public long m87400b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.f91963b == -1) {
                    this.f91963b = jUptimeMillis;
                }
                return jUptimeMillis - this.f91963b;
            }

            /* JADX INFO: renamed from: c */
            public int m87401c() {
                if (!j.this.m87398f()) {
                    return 700;
                }
                long jM87400b = m87400b();
                if (jM87400b <= 120000) {
                    return 1000;
                }
                return jM87400b <= 300000 ? 2000 : 4000;
            }

            /* JADX INFO: renamed from: d */
            public int m87402d() {
                boolean zM87398f = j.this.m87398f();
                long j10 = this.f91962a;
                if (zM87398f) {
                    if (j10 > 0) {
                        return Math.min((int) j10, 1800000);
                    }
                    return 1800000;
                }
                if (j10 > 0) {
                    return Math.min((int) j10, 10000);
                }
                return 10000;
            }

            /* JADX INFO: renamed from: e */
            public void m87403e() {
                this.f91963b = -1L;
            }
        }

        /* JADX INFO: renamed from: r.n0$j$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public Executor f91965a;

            /* JADX INFO: renamed from: b */
            public boolean f91966b = false;

            public b(Executor executor) {
                this.f91965a = executor;
            }

            /* JADX INFO: renamed from: a */
            public static /* synthetic */ void m87404a(b bVar) {
                if (bVar.f91966b) {
                    return;
                }
                C18595i.m90009i(C17885n0.this.f91906e == i.REOPENING || C17885n0.this.f91906e == i.REOPENING_QUIRK);
                boolean zM87398f = j.this.m87398f();
                j jVar = j.this;
                if (zM87398f) {
                    C17885n0.this.m87339A0(true);
                } else {
                    C17885n0.this.m87340B0(true);
                }
            }

            public void cancel() {
                this.f91966b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f91965a.execute(new Runnable() { // from class: r.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C17885n0.j.b.m87404a(this.f92016a);
                    }
                });
            }
        }

        public j(Executor executor, ScheduledExecutorService scheduledExecutorService, long j10) {
            this.f91956a = executor;
            this.f91957b = scheduledExecutorService;
            this.f91960e = new a(j10);
        }

        /* JADX INFO: renamed from: a */
        public boolean m87393a() {
            if (this.f91959d == null) {
                return false;
            }
            C17885n0.this.m87351U("Cancelling scheduled re-open: " + this.f91958c);
            this.f91958c.cancel();
            this.f91958c = null;
            this.f91959d.cancel(false);
            this.f91959d = null;
            return true;
        }

        /* JADX INFO: renamed from: b */
        public final void m87394b(CameraDevice cameraDevice, int i10) {
            C18595i.m90010j(C17885n0.this.f91906e == i.OPENING || C17885n0.this.f91906e == i.OPENED || C17885n0.this.f91906e == i.CONFIGURED || C17885n0.this.f91906e == i.REOPENING || C17885n0.this.f91906e == i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + C17885n0.this.f91906e);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                C20303h1.m95784a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), C17885n0.m87327a0(i10)));
                m87395c(i10);
                return;
            }
            C20303h1.m95786c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + C17885n0.m87327a0(i10) + " closing camera.");
            C17885n0.this.m87372t0(i.CLOSING, AbstractC20348v.a.m95987a(i10 == 3 ? 5 : 6));
            C17885n0.this.m87346P(false);
        }

        /* JADX INFO: renamed from: c */
        public final void m87395c(int i10) {
            int i11 = 1;
            C18595i.m90010j(C17885n0.this.f91913l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            C17885n0.this.m87372t0(i.REOPENING, AbstractC20348v.a.m95987a(i11));
            C17885n0.this.m87346P(false);
        }

        /* JADX INFO: renamed from: d */
        public void m87396d() {
            this.f91960e.m87403e();
        }

        /* JADX INFO: renamed from: e */
        public void m87397e() {
            C18595i.m90009i(this.f91958c == null);
            C18595i.m90009i(this.f91959d == null);
            if (!this.f91960e.m87399a()) {
                C20303h1.m95786c("Camera2CameraImpl", "Camera reopening attempted for " + this.f91960e.m87402d() + "ms without success.");
                C17885n0.this.m87373u0(i.PENDING_OPEN, null, false);
                return;
            }
            this.f91958c = new b(this.f91956a);
            C17885n0.this.m87351U("Attempting camera re-open in " + this.f91960e.m87401c() + "ms: " + this.f91958c + " activeResuming = " + C17885n0.this.f91896H);
            this.f91959d = this.f91957b.schedule(this.f91958c, (long) this.f91960e.m87401c(), TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: renamed from: f */
        public boolean m87398f() {
            C17885n0 c17885n0 = C17885n0.this;
            if (!c17885n0.f91896H) {
                return false;
            }
            int i10 = c17885n0.f91913l;
            return i10 == 1 || i10 == 2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            C17885n0.this.m87351U("CameraDevice.onClosed()");
            C18595i.m90010j(C17885n0.this.f91912k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = C17885n0.this.f91906e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                C18595i.m90009i(C17885n0.this.m87357e0());
                C17885n0.this.m87349S();
                return;
            }
            if (iOrdinal != 5 && iOrdinal != 6) {
                C1207l0.m6522a("Camera closed while in state: ", C17885n0.this.f91906e);
                return;
            }
            C17885n0 c17885n0 = C17885n0.this;
            if (c17885n0.f91913l == 0) {
                c17885n0.m87340B0(false);
                return;
            }
            c17885n0.m87351U("Camera closed due to error: " + C17885n0.m87327a0(C17885n0.this.f91913l));
            m87397e();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            C17885n0.this.m87351U("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            C17885n0 c17885n0 = C17885n0.this;
            c17885n0.f91912k = cameraDevice;
            c17885n0.f91913l = i10;
            c17885n0.f91901M.m87383b();
            int iOrdinal = C17885n0.this.f91906e.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 4:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        C20303h1.m95784a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), C17885n0.m87327a0(i10), C17885n0.this.f91906e.name()));
                        m87394b(cameraDevice, i10);
                        break;
                    default:
                        C1207l0.m6522a("onError() should not be possible from state: ", C17885n0.this.f91906e);
                        break;
                }
                return;
            }
            C20303h1.m95786c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), C17885n0.m87327a0(i10), C17885n0.this.f91906e.name()));
            C17885n0.this.m87346P(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            C17885n0.this.m87351U("CameraDevice.onOpened()");
            C17885n0 c17885n0 = C17885n0.this;
            c17885n0.f91912k = cameraDevice;
            c17885n0.f91913l = 0;
            m87396d();
            int iOrdinal = C17885n0.this.f91906e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                C18595i.m90009i(C17885n0.this.m87357e0());
                C17885n0.this.f91912k.close();
                C17885n0.this.f91912k = null;
            } else {
                if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
                    C1207l0.m6522a("onOpened() should not be possible from state: ", C17885n0.this.f91906e);
                    return;
                }
                C17885n0.this.m87371s0(i.OPENED);
                C1396n0 c1396n0 = C17885n0.this.f91922u;
                String id2 = cameraDevice.getId();
                C17885n0 c17885n1 = C17885n0.this;
                if (c1396n0.m7420j(id2, c17885n1.f91921t.mo94013a(c17885n1.f91912k.getId()))) {
                    C17885n0.this.m87364l0();
                }
            }
        }
    }

    /* JADX INFO: renamed from: r.n0$k */
    public static abstract class k {
        /* JADX INFO: renamed from: a */
        public static k m87405a(String str, Class<?> cls, C1398n2 c1398n2, InterfaceC1357d3<?> interfaceC1357d3, Size size, AbstractC1418s2 abstractC1418s2, List<InterfaceC1362e3.b> list) {
            return new C17818d(str, cls, c1398n2, interfaceC1357d3, size, abstractC1418s2, list);
        }

        /* JADX INFO: renamed from: b */
        public static k m87406b(AbstractC20312j2 abstractC20312j2, boolean z10) {
            return m87405a(C17885n0.m87329c0(abstractC20312j2), abstractC20312j2.getClass(), z10 ? abstractC20312j2.m95872w() : abstractC20312j2.m95870u(), abstractC20312j2.m95860j(), abstractC20312j2.m95856f(), abstractC20312j2.m95855e(), C17885n0.m87326Z(abstractC20312j2));
        }

        /* JADX INFO: renamed from: c */
        public abstract List<InterfaceC1362e3.b> mo87127c();

        /* JADX INFO: renamed from: d */
        public abstract C1398n2 mo87128d();

        /* JADX INFO: renamed from: e */
        public abstract AbstractC1418s2 mo87129e();

        /* JADX INFO: renamed from: f */
        public abstract Size mo87130f();

        /* JADX INFO: renamed from: g */
        public abstract InterfaceC1357d3<?> mo87131g();

        /* JADX INFO: renamed from: h */
        public abstract String mo87132h();

        /* JADX INFO: renamed from: i */
        public abstract Class<?> mo87133i();
    }

    public C17885n0(Context context, C18294o0 c18294o0, String str, C17927u0 c17927u0, InterfaceC20931a interfaceC20931a, C1396n0 c1396n0, Executor executor, Handler handler, C17850h3 c17850h3, long j10) throws C20351w {
        C1413r1<InterfaceC1368g0.a> c1413r1 = new C1413r1<>();
        this.f91907f = c1413r1;
        this.f91913l = 0;
        this.f91915n = new AtomicInteger(0);
        this.f91917p = new LinkedHashMap();
        this.f91918q = 0;
        this.f91925x = false;
        this.f91926y = false;
        this.f91927z = true;
        this.f91892D = new HashSet();
        this.f91893E = C1344b0.m7184a();
        this.f91894F = new Object();
        this.f91896H = false;
        this.f91901M = new h(this, null);
        this.f91903b = c18294o0;
        this.f91921t = interfaceC20931a;
        this.f91922u = c1396n0;
        ScheduledExecutorService scheduledExecutorServiceM69828e = C12936a.m69828e(handler);
        this.f91905d = scheduledExecutorServiceM69828e;
        Executor executorM69829f = C12936a.m69829f(executor);
        this.f91904c = executorM69829f;
        this.f91910i = new j(executorM69829f, scheduledExecutorServiceM69828e, j10);
        this.f91902a = new C1352c3(str);
        c1413r1.m7556e(InterfaceC1368g0.a.CLOSED);
        C17905q2 c17905q2 = new C17905q2(c1396n0);
        this.f91908g = c17905q2;
        C17836f3 c17836f3 = new C17836f3(executorM69829f);
        this.f91890B = c17836f3;
        this.f91897I = c17850h3;
        try {
            C18268b0 c18268b0M88859c = c18294o0.m88859c(str);
            this.f91898J = c18268b0M88859c;
            C17932v c17932v = new C17932v(c18268b0M88859c, scheduledExecutorServiceM69828e, executorM69829f, new g(), c17927u0.mo7279g());
            this.f91909h = c17932v;
            this.f91911j = c17927u0;
            c17927u0.m87480p(c17932v);
            c17927u0.m87483s(c17905q2.m87423a());
            this.f91899K = C18553g.m89930a(c18268b0M88859c);
            this.f91914m = m87359g0();
            this.f91891C = new InterfaceC17858i4.b(executorM69829f, scheduledExecutorServiceM69828e, handler, c17836f3, c17927u0.mo7279g(), C18916c.m91909c());
            this.f91923v = c17927u0.mo7279g().m7333a(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.f91924w = c17927u0.mo7279g().m7333a(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f91919r = eVar;
            f fVar = new f();
            this.f91920s = fVar;
            c1396n0.m7418g(this, executorM69829f, fVar, eVar);
            c18294o0.m88863g(executorM69829f, eVar);
            this.f91900L = new C17851h4(context, str, c18294o0, new a());
        } catch (C18277g e10) {
            throw C17911r2.m87426a(e10);
        }
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m87315B(C17885n0 c17885n0) {
        if (c17885n0.m87356d0()) {
            c17885n0.m87370r0(m87328b0(c17885n0.f91889A), c17885n0.f91889A.m87557h(), c17885n0.f91889A.m87558i(), null, Collections.singletonList(InterfaceC1362e3.b.METERING_REPEATING));
        }
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m87316C(C17885n0 c17885n0, C0064c.a aVar) {
        C17948x3 c17948x3 = c17885n0.f91889A;
        if (c17948x3 == null) {
            aVar.m264c(Boolean.FALSE);
        } else {
            aVar.m264c(Boolean.valueOf(c17885n0.f91902a.m7227o(m87328b0(c17948x3))));
        }
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m87317D(C17885n0 c17885n0, String str, C1398n2 c1398n2, InterfaceC1357d3 interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List list) {
        c17885n0.getClass();
        c17885n0.m87351U("Use case " + str + " ACTIVE");
        c17885n0.f91902a.m7229q(str, c1398n2, interfaceC1357d3, abstractC1418s2, list);
        c17885n0.f91902a.m7233u(str, c1398n2, interfaceC1357d3, abstractC1418s2, list);
        c17885n0.m87341C0();
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m87318E(C17885n0 c17885n0, String str, C1398n2 c1398n2, InterfaceC1357d3 interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List list) {
        c17885n0.getClass();
        c17885n0.m87351U("Use case " + str + " RESET");
        c17885n0.f91902a.m7233u(str, c1398n2, interfaceC1357d3, abstractC1418s2, list);
        c17885n0.m87344N();
        c17885n0.m87369q0(false);
        c17885n0.m87341C0();
        if (c17885n0.f91906e == i.OPENED) {
            c17885n0.m87364l0();
        }
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m87319F(C17885n0 c17885n0, List list) {
        c17885n0.getClass();
        try {
            c17885n0.m87377y0(list);
        } finally {
            c17885n0.f91909h.m87530w();
        }
    }

    /* JADX INFO: renamed from: Z */
    public static List<InterfaceC1362e3.b> m87326Z(AbstractC20312j2 abstractC20312j2) {
        if (abstractC20312j2.m95857g() == null) {
            return null;
        }
        return C16627f.m83354g0(abstractC20312j2);
    }

    /* JADX INFO: renamed from: a0 */
    public static String m87327a0(int i10) {
        if (i10 == 0) {
            return "ERROR_NONE";
        }
        if (i10 == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i10 == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i10 == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i10 != 4) {
            return i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    /* JADX INFO: renamed from: b0 */
    public static String m87328b0(C17948x3 c17948x3) {
        return c17948x3.m87555f() + c17948x3.hashCode();
    }

    /* JADX INFO: renamed from: c0 */
    public static String m87329c0(AbstractC20312j2 abstractC20312j2) {
        return abstractC20312j2.m95864o() + abstractC20312j2.hashCode();
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ Object m87330r(C17885n0 c17885n0, C0064c.a aVar) {
        c17885n0.getClass();
        try {
            ArrayList arrayList = new ArrayList(c17885n0.f91902a.m7219g().m7479c().m7434c());
            arrayList.add(c17885n0.f91890B.m87179c());
            arrayList.add(c17885n0.new b(aVar));
            c17885n0.f91903b.m88862f(c17885n0.f91911j.mo7276b(), c17885n0.f91904c, C17887n2.m87407a(arrayList));
            return "configAndCloseTask";
        } catch (SecurityException | C18277g e10) {
            c17885n0.m87352V("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
            aVar.m267f(e10);
            return "configAndCloseTask";
        }
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ Object m87331s(final C17885n0 c17885n0, final C0064c.a aVar) {
        c17885n0.getClass();
        try {
            c17885n0.f91904c.execute(new Runnable() { // from class: r.g0
                @Override // java.lang.Runnable
                public final void run() {
                    C17885n0.m87316C(this.f91745a, aVar);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.m267f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m87332t(C17885n0 c17885n0) {
        c17885n0.f91926y = false;
        c17885n0.f91925x = false;
        c17885n0.m87351U("OpenCameraConfigAndClose is done, state: " + c17885n0.f91906e);
        int iOrdinal = c17885n0.f91906e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            C18595i.m90009i(c17885n0.m87357e0());
            c17885n0.m87354X();
            return;
        }
        if (iOrdinal != 6) {
            c17885n0.m87351U("OpenCameraConfigAndClose finished while in state: " + c17885n0.f91906e);
        } else {
            if (c17885n0.f91913l == 0) {
                c17885n0.m87340B0(false);
                return;
            }
            c17885n0.m87351U("OpenCameraConfigAndClose in error: " + m87327a0(c17885n0.f91913l));
            c17885n0.f91910i.m87397e();
        }
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m87333u(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m87334v(C17885n0 c17885n0, String str) {
        c17885n0.getClass();
        c17885n0.m87351U("Use case " + str + " INACTIVE");
        c17885n0.f91902a.m7232t(str);
        c17885n0.m87341C0();
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m87335w(C17885n0 c17885n0, boolean z10) {
        c17885n0.f91896H = z10;
        if (z10 && c17885n0.f91906e == i.PENDING_OPEN) {
            c17885n0.m87339A0(false);
        }
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m87336x(C17885n0 c17885n0, String str, C1398n2 c1398n2, InterfaceC1357d3 interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List list) {
        c17885n0.getClass();
        c17885n0.m87351U("Use case " + str + " UPDATED");
        c17885n0.f91902a.m7233u(str, c1398n2, interfaceC1357d3, abstractC1418s2, list);
        c17885n0.m87341C0();
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ InterfaceFutureC16850n m87338z(C17808b3 c17808b3, AbstractC1440y0 abstractC1440y0, Void r10) {
        c17808b3.close();
        abstractC1440y0.mo7631d();
        return c17808b3.mo87093e(false);
    }

    /* JADX INFO: renamed from: A0 */
    public void m87339A0(boolean z10) {
        m87351U("Attempting to force open the camera.");
        if (this.f91922u.m7419i(this)) {
            m87363k0(z10);
        } else {
            m87351U("No cameras available. Waiting for available camera before opening camera.");
            m87371s0(i.PENDING_OPEN);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void m87340B0(boolean z10) {
        m87351U("Attempting to open the camera.");
        if (this.f91919r.m87381b() && this.f91922u.m7419i(this)) {
            m87363k0(z10);
        } else {
            m87351U("No cameras available. Waiting for available camera before opening camera.");
            m87371s0(i.PENDING_OPEN);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m87341C0() {
        C1398n2.h hVarM7217e = this.f91902a.m7217e();
        if (!hVarM7217e.m7482f()) {
            this.f91909h.m87519T();
            this.f91914m.mo87089a(this.f91909h.m87504B());
            return;
        }
        this.f91909h.m87522W(hVarM7217e.m7479c().m7446p());
        hVarM7217e.m7478b(this.f91909h.m87504B());
        this.f91914m.mo87089a(hVarM7217e.m7479c());
    }

    /* JADX INFO: renamed from: D0 */
    public final void m87342D0() {
        Iterator<InterfaceC1357d3<?>> it = this.f91902a.m7221i().iterator();
        boolean zM7254L = false;
        while (it.hasNext()) {
            zM7254L |= it.next().m7254L(false);
        }
        this.f91909h.m87523X(zM7254L);
    }

    /* JADX INFO: renamed from: M */
    public final void m87343M() {
        C17948x3 c17948x3 = this.f91889A;
        if (c17948x3 != null) {
            String strM87328b0 = m87328b0(c17948x3);
            C1352c3 c1352c3 = this.f91902a;
            C1398n2 c1398n2M87557h = this.f91889A.m87557h();
            InterfaceC1357d3<?> interfaceC1357d3M87558i = this.f91889A.m87558i();
            InterfaceC1362e3.b bVar = InterfaceC1362e3.b.METERING_REPEATING;
            c1352c3.m7230r(strM87328b0, c1398n2M87557h, interfaceC1357d3M87558i, null, Collections.singletonList(bVar));
            this.f91902a.m7229q(strM87328b0, this.f91889A.m87557h(), this.f91889A.m87558i(), null, Collections.singletonList(bVar));
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m87344N() {
        C1398n2 c1398n2M7479c = this.f91902a.m7219g().m7479c();
        C1412r0 c1412r0M7441k = c1398n2M7479c.m7441k();
        int size = c1412r0M7441k.m7522i().size();
        int size2 = c1398n2M7479c.m7445o().size();
        if (c1398n2M7479c.m7445o().isEmpty()) {
            return;
        }
        if (c1412r0M7441k.m7522i().isEmpty()) {
            if (this.f91889A == null) {
                this.f91889A = new C17948x3(this.f91911j.m87477m(), this.f91897I, new C17948x3.c() { // from class: r.d0
                    @Override // p590r.C17948x3.c
                    /* JADX INFO: renamed from: a */
                    public final void mo87134a() {
                        C17885n0.m87315B(this.f91687a);
                    }
                });
            }
            if (m87358f0()) {
                m87343M();
                return;
            } else {
                C20303h1.m95786c("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
                return;
            }
        }
        if (size2 == 1 && size == 1) {
            m87368p0();
            return;
        }
        if (size >= 2) {
            m87368p0();
            return;
        }
        if (this.f91889A != null && !m87358f0()) {
            m87368p0();
            return;
        }
        C20303h1.m95784a("Camera2CameraImpl", "No need to remove a previous mMeteringRepeating, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
    }

    /* JADX INFO: renamed from: O */
    public final boolean m87345O(C1412r0.a aVar) {
        if (!aVar.m7540m().isEmpty()) {
            C20303h1.m95795l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator<C1398n2> it = this.f91902a.m7218f().iterator();
        while (it.hasNext()) {
            C1412r0 c1412r0M7441k = it.next().m7441k();
            List<AbstractC1440y0> listM7522i = c1412r0M7441k.m7522i();
            if (!listM7522i.isEmpty()) {
                if (c1412r0M7441k.m7521h() != 0) {
                    aVar.m7547t(c1412r0M7441k.m7521h());
                }
                if (c1412r0M7441k.m7525l() != 0) {
                    aVar.m7550w(c1412r0M7441k.m7525l());
                }
                Iterator<AbstractC1440y0> it2 = listM7522i.iterator();
                while (it2.hasNext()) {
                    aVar.m7535f(it2.next());
                }
            }
        }
        if (!aVar.m7540m().isEmpty()) {
            return true;
        }
        C20303h1.m95795l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    /* JADX INFO: renamed from: P */
    public void m87346P(boolean z10) {
        C18595i.m90010j(this.f91906e == i.CLOSING || this.f91906e == i.RELEASING || (this.f91906e == i.REOPENING && this.f91913l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f91906e + " (error: " + m87327a0(this.f91913l) + ")");
        m87369q0(z10);
        this.f91914m.mo87092d();
    }

    /* JADX INFO: renamed from: Q */
    public final void m87347Q() {
        m87351U("Closing camera.");
        boolean z10 = true;
        switch (this.f91906e.ordinal()) {
            case 3:
                C18595i.m90009i(this.f91912k == null);
                m87371s0(i.INITIALIZED);
                break;
            case 4:
            default:
                m87351U("close() ignored due to being in state: " + this.f91906e);
                break;
            case 5:
            case 6:
            case 7:
                if (!this.f91910i.m87393a() && !this.f91901M.m87384c()) {
                    z10 = false;
                }
                this.f91901M.m87382a();
                m87371s0(i.CLOSING);
                if (z10) {
                    C18595i.m90009i(m87357e0());
                    m87349S();
                }
                break;
            case 8:
            case 9:
                m87371s0(i.CLOSING);
                m87346P(false);
                break;
        }
    }

    /* JADX INFO: renamed from: R */
    public final InterfaceFutureC16850n<Void> m87348R(CameraDevice cameraDevice) {
        final C17808b3 c17808b3 = new C17808b3(this.f91899K);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(ScreenUtil.SCREEN_SIZE_Y_LARGE, 480);
        final Surface surface = new Surface(surfaceTexture);
        final C1393m1 c1393m1 = new C1393m1(surface);
        c1393m1.m7638k().mo245e(new Runnable() { // from class: r.e0
            @Override // java.lang.Runnable
            public final void run() {
                C17885n0.m87333u(surface, surfaceTexture);
            }
        }, C12936a.m69824a());
        C1398n2.b bVar = new C1398n2.b();
        bVar.m7455h(c1393m1);
        bVar.m7470x(1);
        m87351U("Start configAndClose.");
        return C13228d.m70989a(C13238n.m71019z(c17808b3.mo87097i(bVar.m7462o(), cameraDevice, this.f91891C.m87298a()))).m70993f(new InterfaceC13225a() { // from class: r.f0
            @Override // p293e0.InterfaceC13225a
            public final InterfaceFutureC16850n apply(Object obj) {
                return C17885n0.m87338z(c17808b3, c1393m1, (Void) obj);
            }
        }, this.f91904c);
    }

    /* JADX INFO: renamed from: S */
    public final void m87349S() {
        C18595i.m90009i(this.f91906e == i.RELEASING || this.f91906e == i.CLOSING);
        C18595i.m90009i(this.f91917p.isEmpty());
        if (!this.f91925x) {
            m87354X();
            return;
        }
        if (this.f91926y) {
            m87351U("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f91919r.m87381b()) {
            this.f91925x = false;
            m87354X();
            m87351U("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            m87351U("Open camera to configAndClose");
            InterfaceFutureC16850n<Void> interfaceFutureC16850nM87362j0 = m87362j0();
            this.f91926y = true;
            interfaceFutureC16850nM87362j0.mo245e(new Runnable() { // from class: r.h0
                @Override // java.lang.Runnable
                public final void run() {
                    C17885n0.m87332t(this.f91759a);
                }
            }, this.f91904c);
        }
    }

    /* JADX INFO: renamed from: T */
    public final CameraDevice.StateCallback m87350T() {
        ArrayList arrayList = new ArrayList(this.f91902a.m7219g().m7479c().m7434c());
        arrayList.add(this.f91890B.m87179c());
        arrayList.add(this.f91910i);
        return C17887n2.m87407a(arrayList);
    }

    /* JADX INFO: renamed from: U */
    public void m87351U(String str) {
        m87352V(str, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m87352V(String str, Throwable th2) {
        C20303h1.m95785b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th2);
    }

    /* JADX INFO: renamed from: W */
    public C1398n2 m87353W(AbstractC1440y0 abstractC1440y0) {
        for (C1398n2 c1398n2 : this.f91902a.m7220h()) {
            if (c1398n2.m7445o().contains(abstractC1440y0)) {
                return c1398n2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public void m87354X() {
        C18595i.m90009i(this.f91906e == i.RELEASING || this.f91906e == i.CLOSING);
        C18595i.m90009i(this.f91917p.isEmpty());
        this.f91912k = null;
        if (this.f91906e == i.CLOSING) {
            m87371s0(i.INITIALIZED);
            return;
        }
        this.f91903b.m88864h(this.f91919r);
        m87371s0(i.RELEASED);
        C0064c.a<Void> aVar = this.f91916o;
        if (aVar != null) {
            aVar.m264c(null);
            this.f91916o = null;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final int m87355Y() {
        synchronized (this.f91894F) {
            try {
                return this.f91921t.mo94014b() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: c */
    public void mo83379c(AbstractC20312j2 abstractC20312j2) {
        C18595i.m90007g(abstractC20312j2);
        final String strM87329c0 = m87329c0(abstractC20312j2);
        this.f91904c.execute(new Runnable() { // from class: r.k0
            @Override // java.lang.Runnable
            public final void run() {
                C17885n0.m87334v(this.f91853a, strM87329c0);
            }
        });
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: d */
    public void mo83380d(AbstractC20312j2 abstractC20312j2) {
        C18595i.m90007g(abstractC20312j2);
        m87370r0(m87329c0(abstractC20312j2), this.f91927z ? abstractC20312j2.m95872w() : abstractC20312j2.m95870u(), abstractC20312j2.m95860j(), abstractC20312j2.m95855e(), m87326Z(abstractC20312j2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    public boolean m87356d0() {
        try {
            return ((Boolean) C0064c.m261a(new C0064c.c() { // from class: r.y
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C17885n0.m87331s(this.f92161a, aVar);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            C13026c.m70180a("Unable to check if MeteringRepeating is attached.", e10);
            return false;
        }
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: e */
    public InterfaceC1349c0 mo7293e() {
        return this.f91909h;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m87357e0() {
        return this.f91917p.isEmpty();
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: f */
    public InterfaceC1439y mo7294f() {
        return this.f91893E;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m87358f0() {
        ArrayList arrayList = new ArrayList();
        int iM87355Y = m87355Y();
        for (C1352c3.b bVar : this.f91902a.m7222j()) {
            if (bVar.m7236c() == null || bVar.m7236c().get(0) != InterfaceC1362e3.b.METERING_REPEATING) {
                if (bVar.m7238e() == null || bVar.m7236c() == null) {
                    C20303h1.m95795l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                C1398n2 c1398n2M7237d = bVar.m7237d();
                InterfaceC1357d3<?> interfaceC1357d3M7239f = bVar.m7239f();
                for (AbstractC1440y0 abstractC1440y0 : c1398n2M7237d.m7445o()) {
                    arrayList.add(AbstractC1338a.m7168a(this.f91900L.m87235M(iM87355Y, interfaceC1357d3M7239f.mo7212c(), abstractC1440y0.m7635h()), interfaceC1357d3M7239f.mo7212c(), abstractC1440y0.m7635h(), bVar.m7238e().mo7355b(), bVar.m7236c(), bVar.m7238e().mo7357d(), interfaceC1357d3M7239f.m7260x(null)));
                }
            }
        }
        C18595i.m90007g(this.f91889A);
        HashMap map = new HashMap();
        map.put(this.f91889A.m87558i(), Collections.singletonList(this.f91889A.m87554e()));
        try {
            this.f91900L.m87225A(iM87355Y, arrayList, map, false, false);
            m87351U("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e10) {
            m87352V("Surface combination with metering repeating  not supported!", e10);
            return false;
        }
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: g */
    public void mo7295g(final boolean z10) {
        this.f91904c.execute(new Runnable() { // from class: r.b0
            @Override // java.lang.Runnable
            public final void run() {
                C17885n0.m87335w(this.f91624a, z10);
            }
        });
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC17815c3 m87359g0() {
        synchronized (this.f91894F) {
            try {
                if (this.f91895G == null) {
                    return new C17808b3(this.f91899K, this.f91911j.mo7279g());
                }
                return new C17823d4(this.f91895G, this.f91911j, this.f91899K, this.f91904c, this.f91905d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: h */
    public void mo7296h(Collection<AbstractC20312j2> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f91909h.m87513L();
        m87360h0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(m87375w0(arrayList));
        try {
            this.f91904c.execute(new Runnable() { // from class: r.i0
                @Override // java.lang.Runnable
                public final void run() {
                    C17885n0.m87319F(this.f91810a, arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            m87352V("Unable to attach use cases.", e10);
            this.f91909h.m87530w();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m87360h0(List<AbstractC20312j2> list) {
        for (AbstractC20312j2 abstractC20312j2 : list) {
            String strM87329c0 = m87329c0(abstractC20312j2);
            if (!this.f91892D.contains(strM87329c0)) {
                this.f91892D.add(strM87329c0);
                abstractC20312j2.mo83359L();
                abstractC20312j2.mo3008J();
            }
        }
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: i */
    public void mo7297i(InterfaceC1439y interfaceC1439y) {
        if (interfaceC1439y == null) {
            interfaceC1439y = C1344b0.m7184a();
        }
        InterfaceC1406p2 interfaceC1406p2M7626o = interfaceC1439y.m7626o(null);
        this.f91893E = interfaceC1439y;
        synchronized (this.f91894F) {
            this.f91895G = interfaceC1406p2M7626o;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m87361i0(List<AbstractC20312j2> list) {
        for (AbstractC20312j2 abstractC20312j2 : list) {
            String strM87329c0 = m87329c0(abstractC20312j2);
            if (this.f91892D.contains(strM87329c0)) {
                abstractC20312j2.mo3010M();
                this.f91892D.remove(strM87329c0);
            }
        }
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: j */
    public void mo7298j(Collection<AbstractC20312j2> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(m87375w0(arrayList));
        m87361i0(new ArrayList(arrayList));
        this.f91904c.execute(new Runnable() { // from class: r.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f92174a.m87378z0(arrayList2);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: j0 */
    public final InterfaceFutureC16850n<Void> m87362j0() {
        return C0064c.m261a(new C0064c.c() { // from class: r.c0
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C17885n0.m87330r(this.f91674a, aVar);
            }
        });
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: k */
    public InterfaceC1364f0 mo7299k() {
        return this.f91911j;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: k0 */
    public final void m87363k0(boolean z10) {
        if (!z10) {
            this.f91910i.m87396d();
        }
        this.f91910i.m87393a();
        this.f91901M.m87382a();
        m87351U("Opening camera.");
        m87371s0(i.OPENING);
        try {
            this.f91903b.m88862f(this.f91911j.mo7276b(), this.f91904c, m87350T());
        } catch (SecurityException e10) {
            m87351U("Unable to open camera due to " + e10.getMessage());
            m87371s0(i.REOPENING);
            this.f91910i.m87397e();
        } catch (C18277g e11) {
            m87351U("Unable to open camera due to " + e11.getMessage());
            if (e11.m88831d() != 10001) {
                this.f91901M.m87385d();
            } else {
                m87372t0(i.INITIALIZED, AbstractC20348v.a.m95988b(7, e11));
            }
        }
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: l */
    public void mo83381l(AbstractC20312j2 abstractC20312j2) {
        C18595i.m90007g(abstractC20312j2);
        final String strM87329c0 = m87329c0(abstractC20312j2);
        final C1398n2 c1398n2M95872w = this.f91927z ? abstractC20312j2.m95872w() : abstractC20312j2.m95870u();
        final InterfaceC1357d3<?> interfaceC1357d3M95860j = abstractC20312j2.m95860j();
        final AbstractC1418s2 abstractC1418s2M95855e = abstractC20312j2.m95855e();
        final List<InterfaceC1362e3.b> listM87326Z = m87326Z(abstractC20312j2);
        this.f91904c.execute(new Runnable() { // from class: r.j0
            @Override // java.lang.Runnable
            public final void run() {
                C17885n0.m87336x(this.f91833a, strM87329c0, c1398n2M95872w, interfaceC1357d3M95860j, abstractC1418s2M95855e, listM87326Z);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public void m87364l0() {
        C18595i.m90009i(this.f91906e == i.OPENED);
        C1398n2.h hVarM7219g = this.f91902a.m7219g();
        if (!hVarM7219g.m7482f()) {
            m87351U("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.f91922u.m7420j(this.f91912k.getId(), this.f91921t.mo94013a(this.f91912k.getId()))) {
            m87351U("Unable to create capture session in camera operating mode = " + this.f91921t.mo94014b());
        } else {
            HashMap map = new HashMap();
            C17837f4.m87205m(this.f91902a.m7220h(), this.f91902a.m7221i(), map);
            this.f91914m.mo87096h(map);
            InterfaceC17815c3 interfaceC17815c3 = this.f91914m;
            C13238n.m71003j(interfaceC17815c3.mo87097i(hVarM7219g.m7479c(), (CameraDevice) C18595i.m90007g(this.f91912k), this.f91891C.m87298a()), new d(interfaceC17815c3), this.f91904c);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m87365m0() {
        int iOrdinal = this.f91906e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            m87339A0(false);
            return;
        }
        if (iOrdinal != 4) {
            m87351U("open() ignored due to being in state: " + this.f91906e);
            return;
        }
        m87371s0(i.REOPENING);
        if (m87357e0() || this.f91926y || this.f91913l != 0) {
            return;
        }
        C18595i.m90010j(this.f91912k != null, "Camera Device should be open if session close is not complete");
        m87371s0(i.OPENED);
        m87364l0();
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: n */
    public InterfaceC1437x1<InterfaceC1368g0.a> mo7301n() {
        return this.f91907f;
    }

    /* JADX INFO: renamed from: n0 */
    public void m87366n0(final C1398n2 c1398n2) {
        ScheduledExecutorService scheduledExecutorServiceM69827d = C12936a.m69827d();
        final C1398n2.d dVarM7435d = c1398n2.m7435d();
        if (dVarM7435d != null) {
            m87352V("Posting surface closed", new Throwable());
            scheduledExecutorServiceM69827d.execute(new Runnable() { // from class: r.m0
                @Override // java.lang.Runnable
                public final void run() {
                    dVarM7435d.mo7472a(c1398n2, C1398n2.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o0 */
    public InterfaceFutureC16850n<Void> m87367o0(InterfaceC17815c3 interfaceC17815c3, boolean z10) {
        interfaceC17815c3.close();
        InterfaceFutureC16850n<Void> interfaceFutureC16850nMo87093e = interfaceC17815c3.mo87093e(z10);
        m87351U("Releasing session in state " + this.f91906e.name());
        this.f91917p.put(interfaceC17815c3, interfaceFutureC16850nMo87093e);
        C13238n.m71003j(interfaceFutureC16850nMo87093e, new c(interfaceC17815c3), C12936a.m69824a());
        return interfaceFutureC16850nMo87093e;
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: p */
    public void mo7303p(boolean z10) {
        this.f91927z = z10;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m87368p0() {
        if (this.f91889A != null) {
            this.f91902a.m7231s(this.f91889A.m87555f() + this.f91889A.hashCode());
            this.f91902a.m7232t(this.f91889A.m87555f() + this.f91889A.hashCode());
            this.f91889A.m87552c();
            this.f91889A = null;
        }
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: q */
    public void mo83382q(AbstractC20312j2 abstractC20312j2) {
        C18595i.m90007g(abstractC20312j2);
        final String strM87329c0 = m87329c0(abstractC20312j2);
        final C1398n2 c1398n2M95872w = this.f91927z ? abstractC20312j2.m95872w() : abstractC20312j2.m95870u();
        final InterfaceC1357d3<?> interfaceC1357d3M95860j = abstractC20312j2.m95860j();
        final AbstractC1418s2 abstractC1418s2M95855e = abstractC20312j2.m95855e();
        final List<InterfaceC1362e3.b> listM87326Z = m87326Z(abstractC20312j2);
        this.f91904c.execute(new Runnable() { // from class: r.l0
            @Override // java.lang.Runnable
            public final void run() {
                C17885n0.m87317D(this.f91864a, strM87329c0, c1398n2M95872w, interfaceC1357d3M95860j, abstractC1418s2M95855e, listM87326Z);
            }
        });
    }

    /* JADX INFO: renamed from: q0 */
    public void m87369q0(boolean z10) {
        C18595i.m90009i(this.f91914m != null);
        m87351U("Resetting Capture Session");
        InterfaceC17815c3 interfaceC17815c3 = this.f91914m;
        C1398n2 c1398n2Mo87095g = interfaceC17815c3.mo87095g();
        List<C1412r0> listMo87094f = interfaceC17815c3.mo87094f();
        InterfaceC17815c3 interfaceC17815c3M87359g0 = m87359g0();
        this.f91914m = interfaceC17815c3M87359g0;
        interfaceC17815c3M87359g0.mo87089a(c1398n2Mo87095g);
        this.f91914m.mo87090b(listMo87094f);
        if (this.f91906e.ordinal() != 8) {
            m87351U("Skipping Capture Session state check due to current camera state: " + this.f91906e + " and previous session status: " + interfaceC17815c3.mo87091c());
        } else if (this.f91923v && interfaceC17815c3.mo87091c()) {
            m87351U("Close camera before creating new session");
            m87371s0(i.REOPENING_QUIRK);
        }
        if (this.f91924w && interfaceC17815c3.mo87091c()) {
            m87351U("ConfigAndClose is required when close the camera.");
            this.f91925x = true;
        }
        m87367o0(interfaceC17815c3, z10);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m87370r0(final String str, final C1398n2 c1398n2, final InterfaceC1357d3<?> interfaceC1357d3, final AbstractC1418s2 abstractC1418s2, final List<InterfaceC1362e3.b> list) {
        this.f91904c.execute(new Runnable() { // from class: r.a0
            @Override // java.lang.Runnable
            public final void run() {
                C17885n0.m87318E(this.f91566a, str, c1398n2, interfaceC1357d3, abstractC1418s2, list);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public void m87371s0(i iVar) {
        m87372t0(iVar, null);
    }

    /* JADX INFO: renamed from: t0 */
    public void m87372t0(i iVar, AbstractC20348v.a aVar) {
        m87373u0(iVar, aVar, true);
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f91911j.mo7276b());
    }

    /* JADX INFO: renamed from: u0 */
    public void m87373u0(i iVar, AbstractC20348v.a aVar, boolean z10) {
        InterfaceC1368g0.a aVar2;
        m87351U("Transitioning camera internal state: " + this.f91906e + " --> " + iVar);
        m87376x0(iVar, aVar);
        this.f91906e = iVar;
        switch (iVar) {
            case RELEASED:
                aVar2 = InterfaceC1368g0.a.RELEASED;
                break;
            case RELEASING:
                aVar2 = InterfaceC1368g0.a.RELEASING;
                break;
            case INITIALIZED:
                aVar2 = InterfaceC1368g0.a.CLOSED;
                break;
            case PENDING_OPEN:
                aVar2 = InterfaceC1368g0.a.PENDING_OPEN;
                break;
            case CLOSING:
            case REOPENING_QUIRK:
                aVar2 = InterfaceC1368g0.a.CLOSING;
                break;
            case REOPENING:
            case OPENING:
                aVar2 = InterfaceC1368g0.a.OPENING;
                break;
            case OPENED:
                aVar2 = InterfaceC1368g0.a.OPEN;
                break;
            case CONFIGURED:
                aVar2 = InterfaceC1368g0.a.CONFIGURED;
                break;
            default:
                C10591b.m61653a("Unknown state: ", iVar);
                return;
        }
        this.f91922u.m7416e(this, aVar2, z10);
        this.f91907f.m7556e(aVar2);
        this.f91908g.m87425c(aVar2, aVar);
    }

    /* JADX INFO: renamed from: v0 */
    public void m87374v0(List<C1412r0> list) {
        ArrayList arrayList = new ArrayList();
        for (C1412r0 c1412r0 : list) {
            C1412r0.a aVarM7529k = C1412r0.a.m7529k(c1412r0);
            if (c1412r0.m7524k() == 5 && c1412r0.m7517d() != null) {
                aVarM7529k.m7542o(c1412r0.m7517d());
            }
            if (!c1412r0.m7522i().isEmpty() || !c1412r0.m7527n() || m87345O(aVarM7529k)) {
                arrayList.add(aVarM7529k.m7537h());
            }
        }
        m87351U("Issue capture request");
        this.f91914m.mo87090b(arrayList);
    }

    /* JADX INFO: renamed from: w0 */
    public final Collection<k> m87375w0(Collection<AbstractC20312j2> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC20312j2> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(k.m87406b(it.next(), this.f91927z));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: x0 */
    public void m87376x0(i iVar, AbstractC20348v.a aVar) {
        if (C17995a.m87754d()) {
            C17995a.m87756f("CX:C2State[" + this + "]", iVar.ordinal());
            if (aVar != null) {
                this.f91918q++;
            }
            if (this.f91918q > 0) {
                C17995a.m87756f("CX:C2StateErrorCode[" + this + "]", aVar != null ? aVar.mo95765d() : 0);
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m87377y0(Collection<k> collection) {
        Size sizeMo87130f;
        boolean zIsEmpty = this.f91902a.m7220h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (k kVar : collection) {
            if (!this.f91902a.m7227o(kVar.mo87132h())) {
                this.f91902a.m7230r(kVar.mo87132h(), kVar.mo87128d(), kVar.mo87131g(), kVar.mo87129e(), kVar.mo87127c());
                arrayList.add(kVar.mo87132h());
                if (kVar.mo87133i() == C20332p1.class && (sizeMo87130f = kVar.mo87130f()) != null) {
                    rational = new Rational(sizeMo87130f.getWidth(), sizeMo87130f.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m87351U("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.f91909h.m87520U(true);
            this.f91909h.m87513L();
        }
        m87344N();
        m87342D0();
        m87341C0();
        m87369q0(false);
        if (this.f91906e == i.OPENED) {
            m87364l0();
        } else {
            m87365m0();
        }
        if (rational != null) {
            this.f91909h.m87521V(rational);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m87378z0(Collection<k> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (k kVar : collection) {
            if (this.f91902a.m7227o(kVar.mo87132h())) {
                this.f91902a.m7228p(kVar.mo87132h());
                arrayList.add(kVar.mo87132h());
                if (kVar.mo87133i() == C20332p1.class) {
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m87351U("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z10) {
            this.f91909h.m87521V(null);
        }
        m87344N();
        if (this.f91902a.m7221i().isEmpty()) {
            this.f91909h.m87523X(false);
        } else {
            m87342D0();
        }
        if (this.f91902a.m7220h().isEmpty()) {
            this.f91909h.m87530w();
            m87369q0(false);
            this.f91909h.m87520U(false);
            this.f91914m = m87359g0();
            m87347Q();
            return;
        }
        m87341C0();
        m87369q0(false);
        if (this.f91906e == i.OPENED) {
            m87364l0();
        }
    }

    /* JADX INFO: renamed from: r.n0$h */
    public class h {

        /* JADX INFO: renamed from: a */
        public a f91940a;

        /* JADX INFO: renamed from: r.n0$h$a */
        public class a {

            /* JADX INFO: renamed from: a */
            public final ScheduledFuture<?> f91942a;

            /* JADX INFO: renamed from: b */
            public final AtomicBoolean f91943b = new AtomicBoolean(false);

            public a() {
                this.f91942a = C17885n0.this.f91905d.schedule(new Runnable() { // from class: r.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f91997a.m87389d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: renamed from: c */
            public void m87388c() {
                this.f91943b.set(true);
                this.f91942a.cancel(true);
            }

            /* JADX INFO: renamed from: d */
            public final void m87389d() {
                if (this.f91943b.getAndSet(true)) {
                    return;
                }
                C17885n0.this.f91904c.execute(new Runnable() { // from class: r.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f92005a.m87390e();
                    }
                });
            }

            /* JADX INFO: renamed from: e */
            public final void m87390e() {
                i iVar = C17885n0.this.f91906e;
                i iVar2 = i.OPENING;
                h hVar = h.this;
                if (iVar == iVar2) {
                    C17885n0.this.m87351U("Camera onError timeout, reopen it.");
                    C17885n0.this.m87371s0(i.REOPENING);
                    C17885n0.this.f91910i.m87397e();
                } else {
                    C17885n0.this.m87351U("Camera skip reopen at state: " + C17885n0.this.f91906e);
                }
            }

            /* JADX INFO: renamed from: f */
            public boolean m87391f() {
                return this.f91943b.get();
            }
        }

        public h() {
            this.f91940a = null;
        }

        /* JADX INFO: renamed from: a */
        public void m87382a() {
            a aVar = this.f91940a;
            if (aVar != null) {
                aVar.m87388c();
            }
            this.f91940a = null;
        }

        /* JADX INFO: renamed from: b */
        public void m87383b() {
            C17885n0.this.m87351U("Camera receive onErrorCallback");
            m87382a();
        }

        /* JADX INFO: renamed from: c */
        public boolean m87384c() {
            a aVar = this.f91940a;
            return (aVar == null || aVar.m87391f()) ? false : true;
        }

        /* JADX INFO: renamed from: d */
        public void m87385d() {
            i iVar = C17885n0.this.f91906e;
            i iVar2 = i.OPENING;
            C17885n0 c17885n0 = C17885n0.this;
            if (iVar != iVar2) {
                c17885n0.m87351U("Don't need the onError timeout handler.");
                return;
            }
            c17885n0.m87351U("Camera waiting for onError.");
            m87382a();
            this.f91940a = new a();
        }

        public /* synthetic */ h(C17885n0 c17885n0, a aVar) {
            this();
        }
    }
}
