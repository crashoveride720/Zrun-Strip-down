package p590r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import p022b0.AbstractC1391m;
import p022b0.AbstractC1440y0;
import p022b0.C1398n2;
import p022b0.C1399o;
import p022b0.C1410q2;
import p022b0.C1412r0;
import p022b0.C1434w2;
import p022b0.InterfaceC1382j2;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.i2 */
/* JADX INFO: loaded from: classes.dex */
public class C17856i2 implements InterfaceC1382j2 {

    /* JADX INFO: renamed from: b */
    public C17808b3 f91814b;

    /* JADX INFO: renamed from: c */
    public List<C1410q2> f91815c;

    /* JADX INFO: renamed from: e */
    public volatile C1398n2 f91817e;

    /* JADX INFO: renamed from: a */
    public final Object f91813a = new Object();

    /* JADX INFO: renamed from: d */
    public volatile boolean f91816d = false;

    /* JADX INFO: renamed from: r.i2$a */
    public class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1382j2.a f91818a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC1382j2.b f91819b;

        /* JADX INFO: renamed from: c */
        public final boolean f91820c;

        public a(InterfaceC1382j2.b bVar, InterfaceC1382j2.a aVar, boolean z10) {
            this.f91818a = aVar;
            this.f91819b = bVar;
            this.f91820c = z10;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
            this.f91818a.onCaptureBufferLost(this.f91819b, j10, C17856i2.this.m87269h(surface));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.f91818a.onCaptureCompleted(this.f91819b, new C17846h(totalCaptureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            this.f91818a.onCaptureFailed(this.f91819b, new C17839g(C1399o.a.ERROR, captureFailure));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            this.f91818a.onCaptureProgressed(this.f91819b, new C17846h(captureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            if (this.f91820c) {
                this.f91818a.onCaptureSequenceAborted(i10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            if (this.f91820c) {
                this.f91818a.onCaptureSequenceCompleted(i10, j10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            this.f91818a.onCaptureStarted(this.f91819b, j11, j10);
        }
    }

    public C17856i2(C17808b3 c17808b3, List<C1410q2> list) {
        C18595i.m90002b(c17808b3.f91636i == C17808b3.c.OPENED, "CaptureSession state must be OPENED. Current state:" + c17808b3.f91636i);
        this.f91814b = c17808b3;
        this.f91815c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // p022b0.InterfaceC1382j2
    /* JADX INFO: renamed from: a */
    public void mo7371a() {
        C17808b3 c17808b3;
        synchronized (this.f91813a) {
            try {
                if (!this.f91816d && (c17808b3 = this.f91814b) != null) {
                    c17808b3.m87088A();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1382j2
    /* JADX INFO: renamed from: b */
    public void mo7372b() {
        C17808b3 c17808b3;
        synchronized (this.f91813a) {
            try {
                if (!this.f91816d && (c17808b3 = this.f91814b) != null) {
                    c17808b3.m87098n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1382j2
    /* JADX INFO: renamed from: c */
    public int mo7373c(List<InterfaceC1382j2.b> list, InterfaceC1382j2.a aVar) {
        synchronized (this.f91813a) {
            try {
                if (!this.f91816d && m87267f(list) && this.f91814b != null) {
                    ArrayList arrayList = new ArrayList();
                    boolean z10 = true;
                    for (InterfaceC1382j2.b bVar : list) {
                        C1412r0.a aVar2 = new C1412r0.a();
                        aVar2.m7548u(bVar.getTemplateId());
                        aVar2.m7545r(bVar.getParameters());
                        aVar2.m7532c(C17923t2.m87473f(new a(bVar, aVar, z10)));
                        Iterator<Integer> it = bVar.getTargetOutputConfigIds().iterator();
                        while (it.hasNext()) {
                            aVar2.m7535f(m87270i(it.next().intValue()));
                        }
                        arrayList.add(aVar2.m7537h());
                        z10 = false;
                    }
                    return this.f91814b.m87103w(arrayList);
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1382j2
    /* JADX INFO: renamed from: d */
    public int mo7374d(InterfaceC1382j2.b bVar, InterfaceC1382j2.a aVar) {
        return mo7373c(Arrays.asList(bVar), aVar);
    }

    @Override // p022b0.InterfaceC1382j2
    /* JADX INFO: renamed from: e */
    public int mo7375e(InterfaceC1382j2.b bVar, InterfaceC1382j2.a aVar) {
        synchronized (this.f91813a) {
            try {
                if (!this.f91816d && m87271j(bVar) && this.f91814b != null) {
                    C1398n2.b bVar2 = new C1398n2.b();
                    bVar2.m7470x(bVar.getTemplateId());
                    bVar2.m7466t(bVar.getParameters());
                    bVar2.m7452e(C17923t2.m87473f(new a(bVar, aVar, true)));
                    if (this.f91817e != null) {
                        Iterator<AbstractC1391m> it = this.f91817e.m7440j().iterator();
                        while (it.hasNext()) {
                            bVar2.m7452e(it.next());
                        }
                        C1434w2 c1434w2M7523j = this.f91817e.m7441k().m7523j();
                        for (String str : c1434w2M7523j.m7621e()) {
                            bVar2.m7461n(str, c1434w2M7523j.m7620d(str));
                        }
                    }
                    Iterator<Integer> it2 = bVar.getTargetOutputConfigIds().iterator();
                    while (it2.hasNext()) {
                        bVar2.m7459l(m87270i(it2.next().intValue()));
                    }
                    return this.f91814b.m87105y(bVar2.m7462o());
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m87267f(List<InterfaceC1382j2.b> list) {
        Iterator<InterfaceC1382j2.b> it = list.iterator();
        while (it.hasNext()) {
            if (!m87271j(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m87268g() {
        synchronized (this.f91813a) {
            this.f91816d = true;
            this.f91814b = null;
            this.f91817e = null;
            this.f91815c = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public int m87269h(Surface surface) {
        synchronized (this.f91813a) {
            try {
                List<C1410q2> list = this.f91815c;
                if (list == null) {
                    return -1;
                }
                for (C1410q2 c1410q2 : list) {
                    try {
                        if (c1410q2.m7637j().get() == surface) {
                            return c1410q2.m7512q();
                        }
                        continue;
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC1440y0 m87270i(int i10) {
        synchronized (this.f91813a) {
            try {
                List<C1410q2> list = this.f91815c;
                if (list == null) {
                    return null;
                }
                for (C1410q2 c1410q2 : list) {
                    if (c1410q2.m7512q() == i10) {
                        return c1410q2;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m87271j(InterfaceC1382j2.b bVar) {
        if (bVar.getTargetOutputConfigIds().isEmpty()) {
            C20303h1.m95786c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: empty targetOutputConfigIds");
            return false;
        }
        for (Integer num : bVar.getTargetOutputConfigIds()) {
            if (m87270i(num.intValue()) == null) {
                C20303h1.m95786c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: targetOutputConfigId(" + num + ") is not a valid id");
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public void m87272k(C1398n2 c1398n2) {
        synchronized (this.f91813a) {
            this.f91817e = c1398n2;
        }
    }
}
