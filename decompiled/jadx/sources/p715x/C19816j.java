package p715x;

import android.hardware.camera2.CaptureRequest;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1378i2;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1421t1;
import p564q.C17527a;
import p742y.InterfaceC20290e0;

/* JADX INFO: renamed from: x.j */
/* JADX INFO: loaded from: classes.dex */
public class C19816j implements InterfaceC1378i2 {

    /* JADX INFO: renamed from: I */
    public final InterfaceC1420t0 f98612I;

    /* JADX INFO: renamed from: x.j$a */
    public static final class a implements InterfaceC20290e0<C19816j> {

        /* JADX INFO: renamed from: a */
        public final C1425u1 f98613a = C1425u1.m7593b0();

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ boolean m94459c(a aVar, InterfaceC1420t0 interfaceC1420t0, InterfaceC1420t0.a aVar2) {
            aVar.mo3049a().mo7585R(aVar2, interfaceC1420t0.mo7349d(aVar2), interfaceC1420t0.mo7351f(aVar2));
            return true;
        }

        /* JADX INFO: renamed from: e */
        public static a m94460e(final InterfaceC1420t0 interfaceC1420t0) {
            final a aVar = new a();
            interfaceC1420t0.mo7348b("camera2.captureRequest.option.", new InterfaceC1420t0.b() { // from class: x.i
                @Override // p022b0.InterfaceC1420t0.b
                /* JADX INFO: renamed from: a */
                public final boolean mo7583a(InterfaceC1420t0.a aVar2) {
                    return C19816j.a.m94459c(this.f98610a, interfaceC1420t0, aVar2);
                }
            });
            return aVar;
        }

        @Override // p742y.InterfaceC20290e0
        /* JADX INFO: renamed from: a */
        public InterfaceC1421t1 mo3049a() {
            return this.f98613a;
        }

        /* JADX INFO: renamed from: d */
        public C19816j m94461d() {
            return new C19816j(C1445z1.m7646a0(this.f98613a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public <ValueT> a m94462f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f98613a.mo7586v(C17527a.m85546Y(key), valuet);
            return this;
        }
    }

    public C19816j(InterfaceC1420t0 interfaceC1420t0) {
        this.f98612I = interfaceC1420t0;
    }

    @Override // p022b0.InterfaceC1378i2
    /* JADX INFO: renamed from: q */
    public InterfaceC1420t0 mo7186q() {
        return this.f98612I;
    }
}
