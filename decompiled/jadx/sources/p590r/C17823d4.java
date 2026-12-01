package p590r;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.core.ImageCapture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p022b0.AbstractC1341a2;
import p022b0.AbstractC1346b2;
import p022b0.AbstractC1391m;
import p022b0.AbstractC1440y0;
import p022b0.C1345b1;
import p022b0.C1398n2;
import p022b0.C1399o;
import p022b0.C1410q2;
import p022b0.C1412r0;
import p022b0.InterfaceC1406p2;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1431w;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p293e0.InterfaceC13227c;
import p483n.InterfaceC16370a;
import p502o0.C16627f;
import p518og.InterfaceFutureC16850n;
import p564q.C17527a;
import p628t.C18553g;
import p630t1.C18595i;
import p644u.C18916c;
import p715x.C19816j;
import p742y.C20303h1;
import p742y.C20318l0;
import p742y.C20332p1;

/* JADX INFO: renamed from: r.d4 */
/* JADX INFO: loaded from: classes.dex */
public final class C17823d4 implements InterfaceC17815c3 {

    /* JADX INFO: renamed from: p */
    public static List<AbstractC1440y0> f91691p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public static int f91692q = 0;

    /* JADX INFO: renamed from: a */
    public final InterfaceC1406p2 f91693a;

    /* JADX INFO: renamed from: b */
    public final C17927u0 f91694b;

    /* JADX INFO: renamed from: c */
    public final Executor f91695c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f91696d;

    /* JADX INFO: renamed from: e */
    public final C17808b3 f91697e;

    /* JADX INFO: renamed from: g */
    public C1398n2 f91699g;

    /* JADX INFO: renamed from: h */
    public C17856i2 f91700h;

    /* JADX INFO: renamed from: i */
    public C1398n2 f91701i;

    /* JADX INFO: renamed from: j */
    public c f91702j;

    /* JADX INFO: renamed from: l */
    public final d f91704l;

    /* JADX INFO: renamed from: o */
    public int f91707o;

    /* JADX INFO: renamed from: f */
    public List<AbstractC1440y0> f91698f = new ArrayList();

    /* JADX INFO: renamed from: k */
    public volatile List<C1412r0> f91703k = null;

    /* JADX INFO: renamed from: m */
    public C19816j f91705m = new C19816j.a().m94461d();

    /* JADX INFO: renamed from: n */
    public C19816j f91706n = new C19816j.a().m94461d();

    /* JADX INFO: renamed from: r.d4$a */
    public class a implements InterfaceC13227c<Void> {
        public a() {
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            C20303h1.m95787d("ProcessingCaptureSession", "open session failed ", th2);
            C17823d4.this.close();
            C17823d4.this.mo87093e(false);
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: renamed from: r.d4$c */
    public enum c {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    /* JADX INFO: renamed from: r.d4$d */
    public static class d implements InterfaceC1406p2.a {
        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: a */
        public void mo7505a(int i10) {
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: b */
        public void mo7506b(int i10) {
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: c */
        public void mo7507c(int i10, long j10) {
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: d */
        public void mo7508d(int i10) {
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: e */
        public void mo7509e(long j10, int i10, InterfaceC1431w interfaceC1431w) {
        }

        @Override // p022b0.InterfaceC1406p2.a
        public void onCaptureSequenceAborted(int i10) {
        }
    }

    public C17823d4(InterfaceC1406p2 interfaceC1406p2, C17927u0 c17927u0, C18553g c18553g, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f91707o = 0;
        this.f91697e = new C17808b3(c18553g, C18916c.m91908b(CaptureSessionShouldUseMrirQuirk.class) != null);
        this.f91693a = interfaceC1406p2;
        this.f91694b = c17927u0;
        this.f91695c = executor;
        this.f91696d = scheduledExecutorService;
        this.f91702j = c.UNINITIALIZED;
        this.f91704l = new d();
        int i10 = f91692q;
        f91692q = i10 + 1;
        this.f91707o = i10;
        C20303h1.m95784a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f91707o + ")");
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Void m87135j(C17823d4 c17823d4, Void r10) {
        c17823d4.m87150y(c17823d4.f91697e);
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m87137l(C17823d4 c17823d4, AbstractC1440y0 abstractC1440y0) {
        C1345b1.m7189c(c17823d4.f91698f);
        if (abstractC1440y0 != null) {
            abstractC1440y0.m7632e();
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ InterfaceFutureC16850n m87138m(final C17823d4 c17823d4, C1398n2 c1398n2, CameraDevice cameraDevice, InterfaceC17858i4.a aVar, List list) {
        AbstractC1341a2 abstractC1341a2M7179a;
        C20303h1.m95784a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + c17823d4.f91707o + ")");
        if (c17823d4.f91702j == c.DE_INITIALIZED) {
            return C13238n.m71007n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final AbstractC1440y0 abstractC1440y0Mo7316f = null;
        if (list.contains(null)) {
            return C13238n.m71007n(new AbstractC1440y0.a("Surface closed", c1398n2.m7445o().get(list.indexOf(null))));
        }
        AbstractC1341a2 abstractC1341a2M7179a2 = null;
        AbstractC1341a2 abstractC1341a2M7179a3 = null;
        AbstractC1341a2 abstractC1341a2M7179a4 = null;
        for (int i10 = 0; i10 < c1398n2.m7445o().size(); i10++) {
            AbstractC1440y0 abstractC1440y0 = c1398n2.m7445o().get(i10);
            if (m87145t(abstractC1440y0) || m87146u(abstractC1440y0)) {
                abstractC1341a2M7179a2 = AbstractC1341a2.m7179a(abstractC1440y0.m7637j().get(), abstractC1440y0.m7635h(), abstractC1440y0.m7636i());
            } else if (m87144s(abstractC1440y0)) {
                abstractC1341a2M7179a3 = AbstractC1341a2.m7179a(abstractC1440y0.m7637j().get(), abstractC1440y0.m7635h(), abstractC1440y0.m7636i());
            } else if (m87143r(abstractC1440y0)) {
                abstractC1341a2M7179a4 = AbstractC1341a2.m7179a(abstractC1440y0.m7637j().get(), abstractC1440y0.m7635h(), abstractC1440y0.m7636i());
            }
        }
        if (c1398n2.m7439i() != null) {
            abstractC1440y0Mo7316f = c1398n2.m7439i().mo7316f();
            abstractC1341a2M7179a = AbstractC1341a2.m7179a(abstractC1440y0Mo7316f.m7637j().get(), abstractC1440y0Mo7316f.m7635h(), abstractC1440y0Mo7316f.m7636i());
        } else {
            abstractC1341a2M7179a = null;
        }
        c17823d4.f91702j = c.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(c17823d4.f91698f);
            if (abstractC1440y0Mo7316f != null) {
                arrayList.add(abstractC1440y0Mo7316f);
            }
            C1345b1.m7190d(arrayList);
            C20303h1.m95795l("ProcessingCaptureSession", "== initSession (id=" + c17823d4.f91707o + ")");
            try {
                C1398n2 c1398n2M7500g = c17823d4.f91693a.m7500g(c17823d4.f91694b, AbstractC1346b2.m7193a(abstractC1341a2M7179a2, abstractC1341a2M7179a3, abstractC1341a2M7179a4, abstractC1341a2M7179a));
                c17823d4.f91701i = c1398n2M7500g;
                c1398n2M7500g.m7445o().get(0).m7638k().mo245e(new Runnable() { // from class: r.b4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C17823d4.m87137l(this.f91658a, abstractC1440y0Mo7316f);
                    }
                }, C12936a.m69824a());
                for (final AbstractC1440y0 abstractC1440y1 : c17823d4.f91701i.m7445o()) {
                    f91691p.add(abstractC1440y1);
                    abstractC1440y1.m7638k().mo245e(new Runnable() { // from class: r.c4
                        @Override // java.lang.Runnable
                        public final void run() {
                            C17823d4.f91691p.remove(abstractC1440y1);
                        }
                    }, c17823d4.f91695c);
                }
                C1398n2.h hVar = new C1398n2.h();
                hVar.m7478b(c1398n2);
                hVar.m7480d();
                hVar.m7478b(c17823d4.f91701i);
                C18595i.m90002b(hVar.m7482f(), "Cannot transform the SessionConfig");
                InterfaceFutureC16850n<Void> interfaceFutureC16850nMo87097i = c17823d4.f91697e.mo87097i(hVar.m7479c(), (CameraDevice) C18595i.m90007g(cameraDevice), aVar);
                C13238n.m71003j(interfaceFutureC16850nMo87097i, c17823d4.new a(), c17823d4.f91695c);
                return interfaceFutureC16850nMo87097i;
            } catch (Throwable th2) {
                C20303h1.m95787d("ProcessingCaptureSession", "initSession failed", th2);
                C1345b1.m7189c(c17823d4.f91698f);
                if (abstractC1440y0Mo7316f != null) {
                    abstractC1440y0Mo7316f.m7632e();
                }
                throw th2;
            }
        } catch (AbstractC1440y0.a e10) {
            return C13238n.m71007n(e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m87139n(C17823d4 c17823d4) {
        C20303h1.m95784a("ProcessingCaptureSession", "== deInitSession (id=" + c17823d4.f91707o + ")");
        c17823d4.f91693a.m7497d();
    }

    /* JADX INFO: renamed from: o */
    public static void m87140o(List<C1412r0> list) {
        for (C1412r0 c1412r0 : list) {
            Iterator<AbstractC1391m> it = c1412r0.m7516c().iterator();
            while (it.hasNext()) {
                it.next().mo7404a(c1412r0.m7519f());
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static List<C1410q2> m87141p(List<AbstractC1440y0> list) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1440y0 abstractC1440y0 : list) {
            C18595i.m90002b(abstractC1440y0 instanceof C1410q2, "Surface must be SessionProcessorSurface");
            arrayList.add((C1410q2) abstractC1440y0);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m87142q(C1412r0 c1412r0) {
        for (AbstractC1440y0 abstractC1440y0 : c1412r0.m7522i()) {
            if (m87145t(abstractC1440y0) || m87146u(abstractC1440y0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m87143r(AbstractC1440y0 abstractC1440y0) {
        return Objects.equals(abstractC1440y0.m7634g(), C20318l0.class);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m87144s(AbstractC1440y0 abstractC1440y0) {
        return Objects.equals(abstractC1440y0.m7634g(), ImageCapture.class);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m87145t(AbstractC1440y0 abstractC1440y0) {
        return Objects.equals(abstractC1440y0.m7634g(), C20332p1.class);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m87146u(AbstractC1440y0 abstractC1440y0) {
        return Objects.equals(abstractC1440y0.m7634g(), C16627f.class);
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: a */
    public void mo87089a(C1398n2 c1398n2) {
        C20303h1.m95784a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f91707o + ")");
        this.f91699g = c1398n2;
        if (c1398n2 == null) {
            return;
        }
        C17856i2 c17856i2 = this.f91700h;
        if (c17856i2 != null) {
            c17856i2.m87272k(c1398n2);
        }
        if (this.f91702j == c.ON_CAPTURE_SESSION_STARTED) {
            C19816j c19816jM94461d = C19816j.a.m94460e(c1398n2.m7436f()).m94461d();
            this.f91705m = c19816jM94461d;
            m87151z(c19816jM94461d, this.f91706n);
            boolean zM87142q = m87142q(c1398n2.m7441k());
            InterfaceC1406p2 interfaceC1406p2 = this.f91693a;
            if (zM87142q) {
                interfaceC1406p2.m7503j(c1398n2.m7441k().m7523j(), this.f91704l);
            } else {
                interfaceC1406p2.m7494a();
            }
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: b */
    public void mo87090b(List<C1412r0> list) {
        if (list.isEmpty()) {
            return;
        }
        C20303h1.m95784a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f91707o + ") + state =" + this.f91702j);
        int iOrdinal = this.f91702j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (this.f91703k == null) {
                this.f91703k = list;
                return;
            } else {
                m87140o(list);
                C20303h1.m95784a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
                return;
            }
        }
        if (iOrdinal == 2) {
            for (C1412r0 c1412r0 : list) {
                if (m87147v(c1412r0.m7524k())) {
                    m87148w(c1412r0);
                } else {
                    m87149x(c1412r0);
                }
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            C20303h1.m95784a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f91702j);
            m87140o(list);
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: c */
    public boolean mo87091c() {
        return this.f91697e.mo87091c();
    }

    @Override // p590r.InterfaceC17815c3
    public void close() {
        C20303h1.m95784a("ProcessingCaptureSession", "close (id=" + this.f91707o + ") state=" + this.f91702j);
        if (this.f91702j == c.ON_CAPTURE_SESSION_STARTED) {
            C20303h1.m95784a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f91707o + ")");
            this.f91693a.m7495b();
            C17856i2 c17856i2 = this.f91700h;
            if (c17856i2 != null) {
                c17856i2.m87268g();
            }
            this.f91702j = c.ON_CAPTURE_SESSION_ENDED;
        }
        this.f91697e.close();
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: d */
    public void mo87092d() {
        C20303h1.m95784a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f91707o + ")");
        if (this.f91703k != null) {
            for (C1412r0 c1412r0 : this.f91703k) {
                Iterator<AbstractC1391m> it = c1412r0.m7516c().iterator();
                while (it.hasNext()) {
                    it.next().mo7404a(c1412r0.m7519f());
                }
            }
            this.f91703k = null;
        }
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: e */
    public InterfaceFutureC16850n<Void> mo87093e(boolean z10) {
        C20303h1.m95784a("ProcessingCaptureSession", "release (id=" + this.f91707o + ") mProcessorState=" + this.f91702j);
        InterfaceFutureC16850n<Void> interfaceFutureC16850nMo87093e = this.f91697e.mo87093e(z10);
        int iOrdinal = this.f91702j.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            interfaceFutureC16850nMo87093e.mo245e(new Runnable() { // from class: r.y3
                @Override // java.lang.Runnable
                public final void run() {
                    C17823d4.m87139n(this.f92166a);
                }
            }, C12936a.m69824a());
        }
        this.f91702j = c.DE_INITIALIZED;
        return interfaceFutureC16850nMo87093e;
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: f */
    public List<C1412r0> mo87094f() {
        return this.f91703k != null ? this.f91703k : Collections.EMPTY_LIST;
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: g */
    public C1398n2 mo87095g() {
        return this.f91699g;
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: h */
    public void mo87096h(Map<AbstractC1440y0, Long> map) {
    }

    @Override // p590r.InterfaceC17815c3
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<Void> mo87097i(final C1398n2 c1398n2, final CameraDevice cameraDevice, final InterfaceC17858i4.a aVar) {
        C18595i.m90002b(this.f91702j == c.UNINITIALIZED, "Invalid state state:" + this.f91702j);
        C18595i.m90002b(c1398n2.m7445o().isEmpty() ^ true, "SessionConfig contains no surfaces");
        C20303h1.m95784a("ProcessingCaptureSession", "open (id=" + this.f91707o + ")");
        List<AbstractC1440y0> listM7445o = c1398n2.m7445o();
        this.f91698f = listM7445o;
        return C13228d.m70989a(C1345b1.m7191e(listM7445o, false, 5000L, this.f91695c, this.f91696d)).m70993f(new InterfaceC13225a() { // from class: r.z3
            @Override // p293e0.InterfaceC13225a
            public final InterfaceFutureC16850n apply(Object obj) {
                return C17823d4.m87138m(this.f92178a, c1398n2, cameraDevice, aVar, (List) obj);
            }
        }, this.f91695c).m70992d(new InterfaceC16370a() { // from class: r.a4
            @Override // p483n.InterfaceC16370a
            public final Object apply(Object obj) {
                return C17823d4.m87135j(this.f91621a, (Void) obj);
            }
        }, this.f91695c);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m87147v(int i10) {
        return i10 == 2 || i10 == 4;
    }

    /* JADX INFO: renamed from: w */
    public void m87148w(C1412r0 c1412r0) {
        C19816j.a aVarM94460e = C19816j.a.m94460e(c1412r0.m7520g());
        InterfaceC1420t0 interfaceC1420t0M7520g = c1412r0.m7520g();
        InterfaceC1420t0.a<Integer> aVar = C1412r0.f6487i;
        if (interfaceC1420t0M7520g.mo7350e(aVar)) {
            aVarM94460e.m94462f(CaptureRequest.JPEG_ORIENTATION, (Integer) c1412r0.m7520g().mo7351f(aVar));
        }
        InterfaceC1420t0 interfaceC1420t0M7520g2 = c1412r0.m7520g();
        InterfaceC1420t0.a<Integer> aVar2 = C1412r0.f6488j;
        if (interfaceC1420t0M7520g2.mo7350e(aVar2)) {
            aVarM94460e.m94462f(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) c1412r0.m7520g().mo7351f(aVar2)).byteValue()));
        }
        C19816j c19816jM94461d = aVarM94460e.m94461d();
        this.f91706n = c19816jM94461d;
        m87151z(this.f91705m, c19816jM94461d);
        this.f91693a.m7496c(c1412r0.m7526m(), c1412r0.m7523j(), new b(c1412r0.m7519f(), c1412r0.m7516c(), null));
    }

    /* JADX INFO: renamed from: x */
    public void m87149x(C1412r0 c1412r0) {
        C20303h1.m95784a("ProcessingCaptureSession", "issueTriggerRequest");
        C19816j c19816jM94461d = C19816j.a.m94460e(c1412r0.m7520g()).m94461d();
        Iterator<InterfaceC1420t0.a<?>> it = c19816jM94461d.mo7347a().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key key = (CaptureRequest.Key) it.next().mo7243d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                this.f91693a.m7504k(c19816jM94461d, c1412r0.m7523j(), new b(c1412r0.m7519f(), c1412r0.m7516c(), null));
                return;
            }
        }
        m87140o(Arrays.asList(c1412r0));
    }

    /* JADX INFO: renamed from: y */
    public void m87150y(C17808b3 c17808b3) {
        if (this.f91702j != c.SESSION_INITIALIZED) {
            return;
        }
        this.f91700h = new C17856i2(c17808b3, m87141p(this.f91701i.m7445o()));
        C20303h1.m95784a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f91707o + ")");
        this.f91693a.m7501h(this.f91700h);
        this.f91702j = c.ON_CAPTURE_SESSION_STARTED;
        C1398n2 c1398n2 = this.f91699g;
        if (c1398n2 != null) {
            mo87089a(c1398n2);
        }
        if (this.f91703k != null) {
            mo87090b(this.f91703k);
            this.f91703k = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m87151z(C19816j c19816j, C19816j c19816j2) {
        C17527a.a aVar = new C17527a.a();
        aVar.m85555d(c19816j);
        aVar.m85555d(c19816j2);
        this.f91693a.m7499f(aVar.m85554c());
    }

    /* JADX INFO: renamed from: r.d4$b */
    public static class b implements InterfaceC1406p2.a {

        /* JADX INFO: renamed from: a */
        public List<AbstractC1391m> f91709a;

        /* JADX INFO: renamed from: b */
        public final int f91710b;

        /* JADX INFO: renamed from: c */
        public InterfaceC1431w f91711c;

        public b(int i10, List<AbstractC1391m> list) {
            this.f91711c = null;
            this.f91710b = i10;
            this.f91709a = list;
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: a */
        public void mo7505a(int i10) {
            InterfaceC1431w aVar = this.f91711c;
            if (aVar == null) {
                aVar = new InterfaceC1431w.a();
            }
            Iterator<AbstractC1391m> it = this.f91709a.iterator();
            while (it.hasNext()) {
                it.next().mo3109b(this.f91710b, aVar);
            }
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: b */
        public void mo7506b(int i10) {
            Iterator<AbstractC1391m> it = this.f91709a.iterator();
            while (it.hasNext()) {
                it.next().mo7405c(this.f91710b, new C1399o(C1399o.a.ERROR));
            }
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: c */
        public void mo7507c(int i10, long j10) {
            Iterator<AbstractC1391m> it = this.f91709a.iterator();
            while (it.hasNext()) {
                it.next().mo189e(this.f91710b);
            }
        }

        @Override // p022b0.InterfaceC1406p2.a
        /* JADX INFO: renamed from: e */
        public void mo7509e(long j10, int i10, InterfaceC1431w interfaceC1431w) {
            this.f91711c = interfaceC1431w;
        }

        @Override // p022b0.InterfaceC1406p2.a
        public void onCaptureProcessProgressed(int i10) {
            Iterator<AbstractC1391m> it = this.f91709a.iterator();
            while (it.hasNext()) {
                it.next().mo188d(this.f91710b, i10);
            }
        }

        public /* synthetic */ b(int i10, List list, a aVar) {
            this(i10, list);
        }
    }
}
