package p547p0;

import android.hardware.camera2.CaptureRequest;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1378i2;
import p022b0.InterfaceC1420t0;

/* JADX INFO: renamed from: p0.d */
/* JADX INFO: loaded from: classes.dex */
public class C17378d implements InterfaceC1378i2 {

    /* JADX INFO: renamed from: I */
    public InterfaceC1420t0 f88763I;

    /* JADX INFO: renamed from: p0.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C1425u1 f88764a = C1425u1.m7593b0();

        /* JADX INFO: renamed from: a */
        public C17378d m84974a() {
            return new C17378d(C1445z1.m7646a0(this.f88764a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public <ValueT> b m84975b(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f88764a.mo7586v(C17378d.m84973Y(key), valuet);
            return this;
        }
    }

    public C17378d(InterfaceC1420t0 interfaceC1420t0) {
        this.f88763I = interfaceC1420t0;
    }

    /* JADX INFO: renamed from: Y */
    public static InterfaceC1420t0.a<Object> m84973Y(CaptureRequest.Key<?> key) {
        return InterfaceC1420t0.a.m7582b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Override // p022b0.InterfaceC1378i2
    /* JADX INFO: renamed from: q */
    public InterfaceC1420t0 mo7186q() {
        return this.f88763I;
    }
}
