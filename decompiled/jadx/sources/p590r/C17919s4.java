package p590r;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p022b0.AbstractC1440y0;
import p022b0.C1374h2;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p518og.InterfaceFutureC16850n;
import p628t.C18563q;
import p668v.C19152h;
import p668v.C19153i;
import p668v.C19163s;
import p668v.C19165u;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.s4 */
/* JADX INFO: loaded from: classes.dex */
public class C17919s4 extends C17895o4 {

    /* JADX INFO: renamed from: o */
    public final ScheduledExecutorService f92057o;

    /* JADX INFO: renamed from: p */
    public final Object f92058p;

    /* JADX INFO: renamed from: q */
    public List<AbstractC1440y0> f92059q;

    /* JADX INFO: renamed from: r */
    public InterfaceFutureC16850n<List<Void>> f92060r;

    /* JADX INFO: renamed from: s */
    public final C19153i f92061s;

    /* JADX INFO: renamed from: t */
    public final C19152h f92062t;

    /* JADX INFO: renamed from: u */
    public final C19163s f92063u;

    /* JADX INFO: renamed from: v */
    public final C19165u f92064v;

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f92065w;

    public C17919s4(C1374h2 c1374h2, C1374h2 c1374h3, C17836f3 c17836f3, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c17836f3, executor, scheduledExecutorService, handler);
        this.f92058p = new Object();
        this.f92065w = new AtomicBoolean(false);
        this.f92061s = new C19153i(c1374h2, c1374h3);
        this.f92063u = new C19163s(c1374h2.m7333a(CaptureSessionStuckQuirk.class) || c1374h2.m7333a(IncorrectCaptureStateQuirk.class));
        this.f92062t = new C19152h(c1374h3);
        this.f92064v = new C19165u(c1374h3);
        this.f92057o = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ InterfaceFutureC16850n m87469G(C17919s4 c17919s4, CameraDevice cameraDevice, C18563q c18563q, List list, List list2) {
        if (c17919s4.f92064v.m92660a()) {
            c17919s4.m87471I();
        }
        c17919s4.m87472J("start openCaptureSession");
        return super.mo87296m(cameraDevice, c18563q, list);
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m87470H(C17919s4 c17919s4) {
        c17919s4.m87472J("Session call super.close()");
        super.close();
    }

    /* JADX INFO: renamed from: I */
    public final void m87471I() {
        Iterator<InterfaceC17858i4> it = this.f91982b.m87180d().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    /* JADX INFO: renamed from: J */
    public void m87472J(String str) {
        C20303h1.m95784a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4
    public void close() {
        if (!this.f92065w.compareAndSet(false, true)) {
            m87472J("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f92064v.m92660a()) {
            try {
                m87472J("Call abortCaptures() before closing session.");
                mo87285b();
            } catch (Exception e10) {
                m87472J("Exception when calling abortCaptures()" + e10);
            }
        }
        m87472J("Session call close()");
        this.f92063u.m92654e().mo245e(new Runnable() { // from class: r.q4
            @Override // java.lang.Runnable
            public final void run() {
                C17919s4.m87470H(this.f92013a);
            }
        }, mo87294c());
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: e */
    public void mo87287e() {
        super.mo87287e();
        this.f92063u.m92656g();
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: f */
    public void mo87288f(int i10) {
        super.mo87288f(i10);
        if (i10 == 5) {
            synchronized (this.f92058p) {
                try {
                    if (m87417D() && this.f92059q != null) {
                        m87472J("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<AbstractC1440y0> it = this.f92059q.iterator();
                        while (it.hasNext()) {
                            it.next().mo7631d();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: h */
    public int mo87290h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.mo87290h(captureRequest, this.f92063u.m92653d(captureCallback));
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4.a
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<List<Surface>> mo87295i(List<AbstractC1440y0> list, long j10) {
        InterfaceFutureC16850n<List<Surface>> interfaceFutureC16850nMo87295i;
        synchronized (this.f92058p) {
            this.f92059q = list;
            interfaceFutureC16850nMo87295i = super.mo87295i(list, j10);
        }
        return interfaceFutureC16850nMo87295i;
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: j */
    public int mo87291j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.mo87291j(list, this.f92063u.m92653d(captureCallback));
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: l */
    public InterfaceFutureC16850n<Void> mo87293l() {
        return C13238n.m71011r(1500L, this.f92057o, this.f92063u.m92654e());
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4.a
    /* JADX INFO: renamed from: m */
    public InterfaceFutureC16850n<Void> mo87296m(final CameraDevice cameraDevice, final C18563q c18563q, final List<AbstractC1440y0> list) {
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM71012s;
        synchronized (this.f92058p) {
            try {
                List<InterfaceC17858i4> listM87180d = this.f91982b.m87180d();
                ArrayList arrayList = new ArrayList();
                Iterator<InterfaceC17858i4> it = listM87180d.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().mo87293l());
                }
                InterfaceFutureC16850n<List<Void>> interfaceFutureC16850nM71016w = C13238n.m71016w(arrayList);
                this.f92060r = interfaceFutureC16850nM71016w;
                interfaceFutureC16850nM71012s = C13238n.m71012s(C13228d.m70989a(interfaceFutureC16850nM71016w).m70993f(new InterfaceC13225a() { // from class: r.r4
                    @Override // p293e0.InterfaceC13225a
                    public final InterfaceFutureC16850n apply(Object obj) {
                        return C17919s4.m87469G(this.f92046a, cameraDevice, c18563q, list, (List) obj);
                    }
                }, mo87294c()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceFutureC16850nM71012s;
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: q */
    public void mo87301q(InterfaceC17858i4 interfaceC17858i4) {
        synchronized (this.f92058p) {
            this.f92061s.m92638a(this.f92059q);
        }
        m87472J("onClosed()");
        super.mo87301q(interfaceC17858i4);
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: s */
    public void mo87110s(InterfaceC17858i4 interfaceC17858i4) {
        m87472J("Session onConfigured()");
        this.f92062t.m92636c(interfaceC17858i4, this.f91982b.m87181e(), this.f91982b.m87180d(), new C19152h.a() { // from class: r.p4
            @Override // p668v.C19152h.a
            /* JADX INFO: renamed from: a */
            public final void mo87422a(InterfaceC17858i4 interfaceC17858i5) {
                super/*r.o4*/.mo87110s(interfaceC17858i5);
            }
        });
    }

    @Override // p590r.C17895o4, p590r.InterfaceC17858i4.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f92058p) {
            try {
                if (m87417D()) {
                    this.f92061s.m92638a(this.f92059q);
                } else {
                    InterfaceFutureC16850n<List<Void>> interfaceFutureC16850n = this.f92060r;
                    if (interfaceFutureC16850n != null) {
                        interfaceFutureC16850n.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zStop;
    }
}
