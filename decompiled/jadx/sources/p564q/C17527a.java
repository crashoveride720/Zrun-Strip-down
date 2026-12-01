package p564q;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1421t1;
import p715x.C19816j;
import p742y.InterfaceC20290e0;

/* JADX INFO: renamed from: q.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17527a extends C19816j {

    /* JADX INFO: renamed from: J */
    public static final InterfaceC1420t0.a<Integer> f89332J = InterfaceC1420t0.a.m7581a("camera2.captureRequest.templateType", Integer.TYPE);

    /* JADX INFO: renamed from: K */
    public static final InterfaceC1420t0.a<Long> f89333K = InterfaceC1420t0.a.m7581a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: L */
    public static final InterfaceC1420t0.a<CameraDevice.StateCallback> f89334L = InterfaceC1420t0.a.m7581a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    /* JADX INFO: renamed from: M */
    public static final InterfaceC1420t0.a<CameraCaptureSession.StateCallback> f89335M = InterfaceC1420t0.a.m7581a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    /* JADX INFO: renamed from: N */
    public static final InterfaceC1420t0.a<CameraCaptureSession.CaptureCallback> f89336N = InterfaceC1420t0.a.m7581a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);

    /* JADX INFO: renamed from: O */
    public static final InterfaceC1420t0.a<Object> f89337O = InterfaceC1420t0.a.m7581a("camera2.captureRequest.tag", Object.class);

    /* JADX INFO: renamed from: P */
    public static final InterfaceC1420t0.a<String> f89338P = InterfaceC1420t0.a.m7581a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: q.a$a */
    public static final class a implements InterfaceC20290e0<C17527a> {

        /* JADX INFO: renamed from: a */
        public final C1425u1 f89339a = C1425u1.m7593b0();

        @Override // p742y.InterfaceC20290e0
        /* JADX INFO: renamed from: a */
        public InterfaceC1421t1 mo3049a() {
            return this.f89339a;
        }

        /* JADX INFO: renamed from: c */
        public C17527a m85554c() {
            return new C17527a(C1445z1.m7646a0(this.f89339a));
        }

        /* JADX INFO: renamed from: d */
        public a m85555d(InterfaceC1420t0 interfaceC1420t0) {
            m85556e(interfaceC1420t0, InterfaceC1420t0.c.OPTIONAL);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m85556e(InterfaceC1420t0 interfaceC1420t0, InterfaceC1420t0.c cVar) {
            for (InterfaceC1420t0.a<?> aVar : interfaceC1420t0.mo7347a()) {
                this.f89339a.mo7585R(aVar, cVar, interfaceC1420t0.mo7351f(aVar));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public <ValueT> a m85557f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f89339a.mo7586v(C17527a.m85546Y(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public <ValueT> a m85558g(CaptureRequest.Key<ValueT> key, ValueT valuet, InterfaceC1420t0.c cVar) {
            this.f89339a.mo7585R(C17527a.m85546Y(key), cVar, valuet);
            return this;
        }
    }

    public C17527a(InterfaceC1420t0 interfaceC1420t0) {
        super(interfaceC1420t0);
    }

    /* JADX INFO: renamed from: Y */
    public static InterfaceC1420t0.a<Object> m85546Y(CaptureRequest.Key<?> key) {
        return InterfaceC1420t0.a.m7582b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    /* JADX INFO: renamed from: Z */
    public C19816j m85547Z() {
        return C19816j.a.m94460e(mo7186q()).m94461d();
    }

    /* JADX INFO: renamed from: a0 */
    public int m85548a0(int i10) {
        return ((Integer) mo7186q().mo7353h(f89332J, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: b0 */
    public CameraDevice.StateCallback m85549b0(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) mo7186q().mo7353h(f89334L, stateCallback);
    }

    /* JADX INFO: renamed from: c0 */
    public String m85550c0(String str) {
        return (String) mo7186q().mo7353h(f89338P, str);
    }

    /* JADX INFO: renamed from: d0 */
    public CameraCaptureSession.CaptureCallback m85551d0(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) mo7186q().mo7353h(f89336N, captureCallback);
    }

    /* JADX INFO: renamed from: e0 */
    public CameraCaptureSession.StateCallback m85552e0(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) mo7186q().mo7353h(f89335M, stateCallback);
    }

    /* JADX INFO: renamed from: f0 */
    public long m85553f0(long j10) {
        return ((Long) mo7186q().mo7353h(f89333K, Long.valueOf(j10))).longValue();
    }
}
