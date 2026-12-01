package p590r;

import android.annotation.SuppressLint;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.MultiResolutionStreamInfo;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import p002a1.C0064c;
import p022b0.AbstractC1391m;
import p022b0.AbstractC1440y0;
import p022b0.C1374h2;
import p022b0.C1398n2;
import p022b0.C1412r0;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p293e0.InterfaceC13227c;
import p518og.InterfaceFutureC16850n;
import p564q.C17527a;
import p628t.C18550d;
import p628t.C18553g;
import p628t.C18556j;
import p628t.C18557k;
import p628t.C18563q;
import p630t1.C18595i;
import p668v.C19163s;
import p668v.C19166v;
import p668v.C19169y;
import p668v.C19170z;
import p742y.C20286d0;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C17808b3 implements InterfaceC17815c3 {

    /* JADX INFO: renamed from: a */
    public final Object f91628a;

    /* JADX INFO: renamed from: b */
    public final List<C1412r0> f91629b;

    /* JADX INFO: renamed from: c */
    public final d f91630c;

    /* JADX INFO: renamed from: d */
    public InterfaceC17858i4.a f91631d;

    /* JADX INFO: renamed from: e */
    public InterfaceC17858i4 f91632e;

    /* JADX INFO: renamed from: f */
    public C1398n2 f91633f;

    /* JADX INFO: renamed from: g */
    public final Map<AbstractC1440y0, Surface> f91634g;

    /* JADX INFO: renamed from: h */
    public List<AbstractC1440y0> f91635h;

    /* JADX INFO: renamed from: i */
    public c f91636i;

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC16850n<Void> f91637j;

    /* JADX INFO: renamed from: k */
    public C0064c.a<Void> f91638k;

    /* JADX INFO: renamed from: l */
    public Map<AbstractC1440y0, Long> f91639l;

    /* JADX INFO: renamed from: m */
    public final C19166v f91640m;

    /* JADX INFO: renamed from: n */
    public final C19170z f91641n;

    /* JADX INFO: renamed from: o */
    public final C19163s f91642o;

    /* JADX INFO: renamed from: p */
    public final C18553g f91643p;

    /* JADX INFO: renamed from: q */
    public final C19169y f91644q;

    /* JADX INFO: renamed from: r */
    public final boolean f91645r;

    /* JADX INFO: renamed from: r.b3$a */
    public class a implements InterfaceC13227c<Void> {
        public a() {
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            synchronized (C17808b3.this.f91628a) {
                try {
                    C17808b3.this.f91631d.stop();
                    int iOrdinal = C17808b3.this.f91636i.ordinal();
                    if ((iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 6) && !(th2 instanceof CancellationException)) {
                        C20303h1.m95796m("CaptureSession", "Opening session with fail " + C17808b3.this.f91636i, th2);
                        C17808b3.this.m87100s();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: renamed from: r.b3$b */
    public class b extends CameraCaptureSession.CaptureCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (C17808b3.this.f91628a) {
                try {
                    C1398n2 c1398n2 = C17808b3.this.f91633f;
                    if (c1398n2 == null) {
                        return;
                    }
                    C1412r0 c1412r0M7441k = c1398n2.m7441k();
                    C20303h1.m95784a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    C17808b3 c17808b3 = C17808b3.this;
                    c17808b3.mo87090b(Collections.singletonList(c17808b3.f91641n.m92665a(c1412r0M7441k)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r.b3$c */
    public enum c {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    /* JADX INFO: renamed from: r.b3$d */
    public final class d extends InterfaceC17858i4.c {
        public d() {
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: r */
        public void mo87109r(InterfaceC17858i4 interfaceC17858i4) {
            synchronized (C17808b3.this.f91628a) {
                try {
                    switch (C17808b3.this.f91636i) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + C17808b3.this.f91636i);
                        case OPENING:
                        case CLOSED:
                        case RELEASING:
                            C17808b3.this.m87100s();
                            break;
                        case RELEASED:
                            C20303h1.m95784a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                    }
                    C20303h1.m95786c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + C17808b3.this.f91636i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: s */
        public void mo87110s(InterfaceC17858i4 interfaceC17858i4) {
            synchronized (C17808b3.this.f91628a) {
                try {
                    switch (C17808b3.this.f91636i) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                        case RELEASED:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + C17808b3.this.f91636i);
                        case OPENING:
                            C17808b3 c17808b3 = C17808b3.this;
                            c17808b3.f91636i = c.OPENED;
                            c17808b3.f91632e = interfaceC17858i4;
                            C20303h1.m95784a("CaptureSession", "Attempting to send capture request onConfigured");
                            C17808b3 c17808b4 = C17808b3.this;
                            c17808b4.m87105y(c17808b4.f91633f);
                            C17808b3.this.m87104x();
                            break;
                        case CLOSED:
                            C17808b3.this.f91632e = interfaceC17858i4;
                            break;
                        case RELEASING:
                            interfaceC17858i4.close();
                            break;
                    }
                    C20303h1.m95784a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + C17808b3.this.f91636i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: t */
        public void mo87111t(InterfaceC17858i4 interfaceC17858i4) {
            synchronized (C17808b3.this.f91628a) {
                try {
                    if (C17808b3.this.f91636i.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + C17808b3.this.f91636i);
                    }
                    C20303h1.m95784a("CaptureSession", "CameraCaptureSession.onReady() " + C17808b3.this.f91636i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: u */
        public void m87410A(InterfaceC17858i4 interfaceC17858i4) {
            synchronized (C17808b3.this.f91628a) {
                try {
                    if (C17808b3.this.f91636i == c.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + C17808b3.this.f91636i);
                    }
                    C20303h1.m95784a("CaptureSession", "onSessionFinished()");
                    C17808b3.this.m87100s();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C17808b3(C18553g c18553g, C1374h2 c1374h2, boolean z10) {
        this.f91628a = new Object();
        this.f91629b = new ArrayList();
        this.f91634g = new HashMap();
        this.f91635h = Collections.EMPTY_LIST;
        this.f91636i = c.UNINITIALIZED;
        this.f91639l = new HashMap();
        this.f91640m = new C19166v();
        this.f91641n = new C19170z();
        this.f91636i = c.INITIALIZED;
        this.f91643p = c18553g;
        this.f91630c = new d();
        this.f91642o = new C19163s(c1374h2.m7333a(CaptureNoResponseQuirk.class));
        this.f91644q = new C19169y(c1374h2);
        this.f91645r = z10;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m87080j(C17808b3 c17808b3) {
        synchronized (c17808b3.f91628a) {
            if (c17808b3.f91629b.isEmpty()) {
                return;
            }
            try {
                c17808b3.m87103w(c17808b3.f91629b);
                c17808b3.f91629b.clear();
            } catch (Throwable th2) {
                c17808b3.f91629b.clear();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m87081k(C17808b3 c17808b3, C0064c.a aVar) {
        String str;
        synchronized (c17808b3.f91628a) {
            C18595i.m90010j(c17808b3.f91638k == null, "Release completer expected to be null");
            c17808b3.f91638k = aVar;
            str = "Release[session=" + c17808b3 + "]";
        }
        return str;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m87083m(C17808b3 c17808b3, CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (c17808b3.f91628a) {
            try {
                if (c17808b3.f91636i == c.OPENED) {
                    c17808b3.m87105y(c17808b3.f91633f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: q */
    public static List<OutputConfiguration> m87085q(List<MultiResolutionStreamInfo> list, int i10) {
        try {
            return (List) OutputConfiguration.class.getMethod("createInstancesForMultiResolutionOutput", Collection.class, Integer.TYPE).invoke(null, list, Integer.valueOf(i10));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            C20303h1.m95786c("CaptureSession", "Failed to create instances for multi-resolution output, " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static Map<C1398n2.f, C18557k> m87086r(Map<Integer, List<C1398n2.f>> map, Map<AbstractC1440y0, Surface> map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (C1398n2.f fVar : map.get(num)) {
                SurfaceUtil.C0670a c0670aM3116a = SurfaceUtil.m3116a(map2.get(fVar.mo7316f()));
                if (i10 == 0) {
                    i10 = c0670aM3116a.f2911a;
                }
                C17941w2.m87546a();
                int i11 = c0670aM3116a.f2912b;
                int i12 = c0670aM3116a.f2913c;
                String strMo7314d = fVar.mo7314d();
                Objects.requireNonNull(strMo7314d);
                arrayList.add(C17935v2.m87545a(i11, i12, strMo7314d));
            }
            if (i10 == 0 || arrayList.isEmpty()) {
                C20303h1.m95786c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i10 + ", streamInfos size: " + arrayList.size());
            } else {
                List<OutputConfiguration> listM87085q = m87085q(arrayList, i10);
                if (listM87085q != null) {
                    for (C1398n2.f fVar2 : map.get(num)) {
                        OutputConfiguration outputConfigurationRemove = listM87085q.remove(0);
                        outputConfigurationRemove.addSurface(map2.get(fVar2.mo7316f()));
                        map3.put(fVar2, new C18557k(outputConfigurationRemove));
                    }
                }
            }
        }
        return map3;
    }

    /* JADX INFO: renamed from: v */
    public static Map<Integer, List<C1398n2.f>> m87087v(Collection<C1398n2.f> collection) {
        HashMap map = new HashMap();
        for (C1398n2.f fVar : collection) {
            if (fVar.mo7317g() > 0 && fVar.mo7315e().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(fVar.mo7317g()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(fVar.mo7317g()), arrayList);
                }
                arrayList.add(fVar);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: A */
    public void m87088A() {
        synchronized (this.f91628a) {
            if (this.f91636i != c.OPENED) {
                C20303h1.m95786c("CaptureSession", "Unable to stop repeating. Incorrect state:" + this.f91636i);
            } else {
                try {
                    this.f91632e.mo87284a();
                } catch (CameraAccessException e10) {
                    C20303h1.m95787d("CaptureSession", "Unable to stop repeating.", e10);
                }
            }
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: a */
    public void mo87089a(C1398n2 c1398n2) {
        synchronized (this.f91628a) {
            try {
                switch (this.f91636i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f91636i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f91633f = c1398n2;
                        break;
                    case OPENED:
                        this.f91633f = c1398n2;
                        if (c1398n2 == null) {
                            return;
                        }
                        if (!this.f91634g.keySet().containsAll(c1398n2.m7445o())) {
                            C20303h1.m95786c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            C20303h1.m95784a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            m87105y(this.f91633f);
                        }
                        break;
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: b */
    public void mo87090b(List<C1412r0> list) {
        synchronized (this.f91628a) {
            try {
                switch (this.f91636i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f91636i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f91629b.addAll(list);
                        break;
                    case OPENED:
                        this.f91629b.addAll(list);
                        m87104x();
                        break;
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: c */
    public boolean mo87091c() {
        boolean z10;
        synchronized (this.f91628a) {
            try {
                c cVar = this.f91636i;
                z10 = cVar == c.OPENED || cVar == c.OPENING;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p590r.InterfaceC17815c3
    public void close() {
        synchronized (this.f91628a) {
            try {
                int iOrdinal = this.f91636i.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f91636i);
                }
                if (iOrdinal == 1) {
                    this.f91636i = c.RELEASED;
                } else if (iOrdinal == 2) {
                    C18595i.m90008h(this.f91631d, "The Opener shouldn't null in state:" + this.f91636i);
                    this.f91631d.stop();
                    this.f91636i = c.RELEASED;
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    C18595i.m90008h(this.f91631d, "The Opener shouldn't null in state:" + this.f91636i);
                    this.f91631d.stop();
                    this.f91636i = c.CLOSED;
                    this.f91642o.m92656g();
                    this.f91633f = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: d */
    public void mo87092d() {
        ArrayList<C1412r0> arrayList;
        synchronized (this.f91628a) {
            try {
                if (this.f91629b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f91629b);
                    this.f91629b.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayList != null) {
            for (C1412r0 c1412r0 : arrayList) {
                Iterator<AbstractC1391m> it = c1412r0.m7516c().iterator();
                while (it.hasNext()) {
                    it.next().mo7404a(c1412r0.m7519f());
                }
            }
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: e */
    public InterfaceFutureC16850n<Void> mo87093e(boolean z10) {
        synchronized (this.f91628a) {
            switch (this.f91636i) {
                case UNINITIALIZED:
                    throw new IllegalStateException("release() should not be possible in state: " + this.f91636i);
                case GET_SURFACE:
                    C18595i.m90008h(this.f91631d, "The Opener shouldn't null in state:" + this.f91636i);
                    this.f91631d.stop();
                case INITIALIZED:
                    this.f91636i = c.RELEASED;
                    return C13238n.m71009p(null);
                case OPENED:
                case CLOSED:
                    InterfaceC17858i4 interfaceC17858i4 = this.f91632e;
                    if (interfaceC17858i4 != null) {
                        if (z10) {
                            try {
                                interfaceC17858i4.mo87285b();
                            } catch (CameraAccessException e10) {
                                C20303h1.m95787d("CaptureSession", "Unable to abort captures.", e10);
                            }
                        }
                        this.f91632e.close();
                        break;
                    }
                case OPENING:
                    this.f91636i = c.RELEASING;
                    this.f91642o.m92656g();
                    C18595i.m90008h(this.f91631d, "The Opener shouldn't null in state:" + this.f91636i);
                    if (this.f91631d.stop()) {
                        m87100s();
                        return C13238n.m71009p(null);
                    }
                case RELEASING:
                    if (this.f91637j == null) {
                        this.f91637j = C0064c.m261a(new C0064c.c() { // from class: r.x2
                            @Override // p002a1.C0064c.c
                            /* JADX INFO: renamed from: a */
                            public final Object mo138a(C0064c.a aVar) {
                                return C17808b3.m87081k(this.f92146a, aVar);
                            }
                        });
                    }
                    return this.f91637j;
                default:
                    return C13238n.m71009p(null);
            }
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: f */
    public List<C1412r0> mo87094f() {
        List<C1412r0> listUnmodifiableList;
        synchronized (this.f91628a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f91629b);
        }
        return listUnmodifiableList;
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: g */
    public C1398n2 mo87095g() {
        C1398n2 c1398n2;
        synchronized (this.f91628a) {
            c1398n2 = this.f91633f;
        }
        return c1398n2;
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: h */
    public void mo87096h(Map<AbstractC1440y0, Long> map) {
        synchronized (this.f91628a) {
            this.f91639l = map;
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<Void> mo87097i(final C1398n2 c1398n2, final CameraDevice cameraDevice, InterfaceC17858i4.a aVar) {
        synchronized (this.f91628a) {
            try {
                if (this.f91636i.ordinal() != 1) {
                    C20303h1.m95786c("CaptureSession", "Open not allowed in state: " + this.f91636i);
                    return C13238n.m71007n(new IllegalStateException("open() should not allow the state: " + this.f91636i));
                }
                this.f91636i = c.GET_SURFACE;
                ArrayList arrayList = new ArrayList(c1398n2.m7445o());
                this.f91635h = arrayList;
                this.f91631d = aVar;
                C13228d c13228dM70993f = C13228d.m70989a(aVar.mo87295i(arrayList, 5000L)).m70993f(new InterfaceC13225a() { // from class: r.y2
                    @Override // p293e0.InterfaceC13225a
                    public final InterfaceFutureC16850n apply(Object obj) {
                        return this.f92163a.m87106z((List) obj, c1398n2, cameraDevice);
                    }
                }, this.f91631d.mo87294c());
                C13238n.m71003j(c13228dM70993f, new a(), this.f91631d.mo87294c());
                return C13238n.m71012s(c13228dM70993f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m87098n() {
        synchronized (this.f91628a) {
            if (this.f91636i != c.OPENED) {
                C20303h1.m95786c("CaptureSession", "Unable to abort captures. Incorrect state:" + this.f91636i);
            } else {
                try {
                    this.f91632e.mo87285b();
                } catch (CameraAccessException e10) {
                    C20303h1.m95787d("CaptureSession", "Unable to abort captures.", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final CameraCaptureSession.CaptureCallback m87099p(List<AbstractC1391m> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<AbstractC1391m> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C17929u2.m87485a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return C17933v0.m87542a(arrayList);
    }

    /* JADX INFO: renamed from: s */
    public void m87100s() {
        c cVar = this.f91636i;
        c cVar2 = c.RELEASED;
        if (cVar == cVar2) {
            C20303h1.m95784a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f91636i = cVar2;
        this.f91632e = null;
        C0064c.a<Void> aVar = this.f91638k;
        if (aVar != null) {
            aVar.m264c(null);
            this.f91638k = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final C18557k m87101t(C1398n2.f fVar, Map<AbstractC1440y0, Surface> map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesM89934d;
        Surface surface = map.get(fVar.mo7316f());
        C18595i.m90008h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        C18557k c18557k = new C18557k(fVar.mo7317g(), surface);
        if (str != null) {
            c18557k.m89951g(str);
        } else {
            c18557k.m89951g(fVar.mo7314d());
        }
        if (fVar.mo7313c() == 0) {
            c18557k.m89950f(1);
        } else if (fVar.mo7313c() == 1) {
            c18557k.m89950f(2);
        }
        if (!fVar.mo7315e().isEmpty()) {
            c18557k.m89946b();
            Iterator<AbstractC1440y0> it = fVar.mo7315e().iterator();
            while (it.hasNext()) {
                Surface surface2 = map.get(it.next());
                C18595i.m90008h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                c18557k.m89945a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesM89934d = this.f91643p.m89934d()) == null) {
            jLongValue = 1;
        } else {
            C20286d0 c20286d0Mo7312b = fVar.mo7312b();
            Long lM89926a = C18550d.m89926a(c20286d0Mo7312b, dynamicRangeProfilesM89934d);
            if (lM89926a == null) {
                C20303h1.m95786c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + c20286d0Mo7312b);
                jLongValue = 1;
            } else {
                jLongValue = lM89926a.longValue();
            }
        }
        c18557k.m89949e(jLongValue);
        return c18557k;
    }

    /* JADX INFO: renamed from: u */
    public final List<C18557k> m87102u(List<C18557k> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C18557k c18557k : list) {
            if (!arrayList.contains(c18557k.m89948d())) {
                arrayList.add(c18557k.m89948d());
                arrayList2.add(c18557k);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: w */
    public int m87103w(List<C1412r0> list) {
        synchronized (this.f91628a) {
            try {
                if (this.f91636i != c.OPENED) {
                    C20303h1.m95784a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    C17875l2 c17875l2 = new C17875l2();
                    ArrayList arrayList = new ArrayList();
                    C20303h1.m95784a("CaptureSession", "Issuing capture request.");
                    boolean z10 = false;
                    for (C1412r0 c1412r0 : list) {
                        if (!c1412r0.m7522i().isEmpty()) {
                            Iterator<AbstractC1440y0> it = c1412r0.m7522i().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (c1412r0.m7524k() == 2) {
                                        z10 = true;
                                    }
                                    C1412r0.a aVarM7529k = C1412r0.a.m7529k(c1412r0);
                                    if (c1412r0.m7524k() == 5 && c1412r0.m7517d() != null) {
                                        aVarM7529k.m7542o(c1412r0.m7517d());
                                    }
                                    C1398n2 c1398n2 = this.f91633f;
                                    if (c1398n2 != null) {
                                        aVarM7529k.m7534e(c1398n2.m7441k().m7520g());
                                    }
                                    aVarM7529k.m7534e(c1412r0.m7520g());
                                    CaptureRequest captureRequestM87169e = C17828e2.m87169e(aVarM7529k.m7537h(), this.f91632e.mo87289g(), this.f91634g, false, this.f91644q);
                                    if (captureRequestM87169e != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator<AbstractC1391m> it2 = c1412r0.m7516c().iterator();
                                        while (it2.hasNext()) {
                                            C17929u2.m87486b(it2.next(), arrayList2);
                                        }
                                        c17875l2.m87309a(captureRequestM87169e, arrayList2);
                                        arrayList.add(captureRequestM87169e);
                                        break;
                                    }
                                    C20303h1.m95784a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                AbstractC1440y0 next = it.next();
                                if (!this.f91634g.containsKey(next)) {
                                    C20303h1.m95784a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                    break;
                                }
                            }
                        } else {
                            C20303h1.m95784a("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList.isEmpty()) {
                        C20303h1.m95784a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return -1;
                    }
                    if (this.f91640m.m92661a(arrayList, z10)) {
                        this.f91632e.mo87284a();
                        c17875l2.m87311c(new C17875l2.a() { // from class: r.a3
                            @Override // p590r.C17875l2.a
                            /* JADX INFO: renamed from: a */
                            public final void mo87076a(CameraCaptureSession cameraCaptureSession, int i10, boolean z11) {
                                C17808b3.m87083m(this.f91620a, cameraCaptureSession, i10, z11);
                            }
                        });
                    }
                    if (this.f91641n.m92666b(arrayList, z10)) {
                        c17875l2.m87309a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                    }
                    return this.f91632e.mo87291j(arrayList, c17875l2);
                } catch (CameraAccessException e10) {
                    C20303h1.m95786c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m87104x() {
        this.f91642o.m92654e().mo245e(new Runnable() { // from class: r.z2
            @Override // java.lang.Runnable
            public final void run() {
                C17808b3.m87080j(this.f92177a);
            }
        }, C12936a.m69824a());
    }

    /* JADX INFO: renamed from: y */
    public int m87105y(C1398n2 c1398n2) {
        synchronized (this.f91628a) {
            try {
                if (c1398n2 == null) {
                    C20303h1.m95784a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return -1;
                }
                if (this.f91636i != c.OPENED) {
                    C20303h1.m95784a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return -1;
                }
                C1412r0 c1412r0M7441k = c1398n2.m7441k();
                if (c1412r0M7441k.m7522i().isEmpty()) {
                    C20303h1.m95784a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.f91632e.mo87284a();
                    } catch (CameraAccessException e10) {
                        C20303h1.m95786c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    C20303h1.m95784a("CaptureSession", "Issuing request for session.");
                    CaptureRequest captureRequestM87169e = C17828e2.m87169e(c1412r0M7441k, this.f91632e.mo87289g(), this.f91634g, true, this.f91644q);
                    if (captureRequestM87169e == null) {
                        C20303h1.m95784a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    return this.f91632e.mo87290h(captureRequestM87169e, this.f91642o.m92653d(m87099p(c1412r0M7441k.m7516c(), new CameraCaptureSession.CaptureCallback[0])));
                } catch (CameraAccessException e11) {
                    C20303h1.m95786c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
                throw th;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceFutureC16850n<Void> m87106z(List<Surface> list, C1398n2 c1398n2, CameraDevice cameraDevice) {
        synchronized (this.f91628a) {
            try {
                int iOrdinal = this.f91636i.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        this.f91634g.clear();
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            this.f91634g.put(this.f91635h.get(i10), list.get(i10));
                        }
                        this.f91636i = c.OPENING;
                        C20303h1.m95784a("CaptureSession", "Opening capture session.");
                        InterfaceC17858i4.c cVarM87475w = C17925t4.m87475w(this.f91630c, new C17925t4.a(c1398n2.m7442l()));
                        C17527a c17527a = new C17527a(c1398n2.m7436f());
                        C1412r0.a aVarM7529k = C1412r0.a.m7529k(c1398n2.m7441k());
                        Map map = new HashMap();
                        if (this.f91645r && Build.VERSION.SDK_INT >= 35) {
                            map = m87086r(m87087v(c1398n2.m7438h()), this.f91634g);
                        }
                        ArrayList arrayList = new ArrayList();
                        String strM85550c0 = c17527a.m85550c0(null);
                        for (C1398n2.f fVar : c1398n2.m7438h()) {
                            C18557k c18557kM87101t = (!this.f91645r || Build.VERSION.SDK_INT < 35) ? null : (C18557k) map.get(fVar);
                            if (c18557kM87101t == null) {
                                c18557kM87101t = m87101t(fVar, this.f91634g, strM85550c0);
                                if (this.f91639l.containsKey(fVar.mo7316f())) {
                                    c18557kM87101t.m89952h(this.f91639l.get(fVar.mo7316f()).longValue());
                                }
                            }
                            arrayList.add(c18557kM87101t);
                        }
                        C18563q c18563qMo87297n = this.f91631d.mo87297n(c1398n2.m7443m(), m87102u(arrayList), cVarM87475w);
                        if (c1398n2.m7446p() == 5 && c1398n2.m7437g() != null) {
                            c18563qMo87297n.m89972f(C18556j.m89941b(c1398n2.m7437g()));
                        }
                        try {
                            CaptureRequest captureRequestM87170f = C17828e2.m87170f(aVarM7529k.m7537h(), cameraDevice, this.f91644q);
                            if (captureRequestM87170f != null) {
                                c18563qMo87297n.m89973g(captureRequestM87170f);
                            }
                            return this.f91631d.mo87296m(cameraDevice, c18563qMo87297n, this.f91635h);
                        } catch (CameraAccessException e10) {
                            return C13238n.m71007n(e10);
                        }
                    }
                    if (iOrdinal != 4) {
                        return C13238n.m71007n(new CancellationException("openCaptureSession() not execute in state: " + this.f91636i));
                    }
                }
                return C13238n.m71007n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f91636i));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C17808b3(C18553g c18553g, boolean z10) {
        this(c18553g, new C1374h2(Collections.EMPTY_LIST), z10);
    }

    public C17808b3(C18553g c18553g, C1374h2 c1374h2) {
        this(c18553g, c1374h2, false);
    }

    public C17808b3(C18553g c18553g) {
        this(c18553g, false);
    }
}
