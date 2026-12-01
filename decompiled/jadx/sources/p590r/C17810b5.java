package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import java.util.concurrent.Executor;
import p318f0.AbstractC13461g;
import p564q.C17527a;
import p615s.C18268b0;
import p742y.C20303h1;
import p742y.InterfaceC20320l2;

/* JADX INFO: renamed from: r.b5 */
/* JADX INFO: loaded from: classes.dex */
public final class C17810b5 {

    /* JADX INFO: renamed from: a */
    public final C17932v f91660a;

    /* JADX INFO: renamed from: b */
    public final Executor f91661b;

    /* JADX INFO: renamed from: c */
    public final C17817c5 f91662c;

    /* JADX INFO: renamed from: d */
    public final C1014a0<InterfaceC20320l2> f91663d;

    /* JADX INFO: renamed from: e */
    public final b f91664e;

    /* JADX INFO: renamed from: f */
    public boolean f91665f = false;

    /* JADX INFO: renamed from: g */
    public C17932v.c f91666g = new a();

    /* JADX INFO: renamed from: r.b5$a */
    public class a implements C17932v.c {
        public a() {
        }

        @Override // p590r.C17932v.c
        /* JADX INFO: renamed from: a */
        public boolean mo87055a(TotalCaptureResult totalCaptureResult) {
            C17810b5.this.f91664e.mo87120a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: renamed from: r.b5$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo87120a(TotalCaptureResult totalCaptureResult);

        /* JADX INFO: renamed from: b */
        void mo87121b(C17527a.a aVar);

        /* JADX INFO: renamed from: c */
        float mo87122c();

        /* JADX INFO: renamed from: d */
        void mo87123d();

        /* JADX INFO: renamed from: e */
        float mo87124e();
    }

    public C17810b5(C17932v c17932v, C18268b0 c18268b0, Executor executor) {
        this.f91660a = c17932v;
        this.f91661b = executor;
        b bVarM87113b = m87113b(c18268b0);
        this.f91664e = bVarM87113b;
        C17817c5 c17817c5 = new C17817c5(bVarM87113b.mo87124e(), bVarM87113b.mo87122c());
        this.f91662c = c17817c5;
        c17817c5.m87126f(1.0f);
        this.f91663d = new C1014a0<>(AbstractC13461g.m72061e(c17817c5));
        c17932v.m87528u(this.f91666g);
    }

    /* JADX INFO: renamed from: b */
    public static b m87113b(C18268b0 c18268b0) {
        return m87115e(c18268b0) ? new C17811c(c18268b0) : new C17843g3(c18268b0);
    }

    /* JADX INFO: renamed from: c */
    public static Range<Float> m87114c(C18268b0 c18268b0) {
        try {
            return (Range) c18268b0.m88811a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            C20303h1.m95796m("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m87115e(C18268b0 c18268b0) {
        return Build.VERSION.SDK_INT >= 30 && m87114c(c18268b0) != null;
    }

    /* JADX INFO: renamed from: a */
    public void m87116a(C17527a.a aVar) {
        this.f91664e.mo87121b(aVar);
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1063x<InterfaceC20320l2> m87117d() {
        return this.f91663d;
    }

    /* JADX INFO: renamed from: f */
    public void m87118f(boolean z10) {
        InterfaceC20320l2 interfaceC20320l2M72061e;
        if (this.f91665f == z10) {
            return;
        }
        this.f91665f = z10;
        if (z10) {
            return;
        }
        synchronized (this.f91662c) {
            this.f91662c.m87126f(1.0f);
            interfaceC20320l2M72061e = AbstractC13461g.m72061e(this.f91662c);
        }
        m87119g(interfaceC20320l2M72061e);
        this.f91664e.mo87123d();
        this.f91660a.m87526a0();
    }

    /* JADX INFO: renamed from: g */
    public final void m87119g(InterfaceC20320l2 interfaceC20320l2) {
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        C1014a0<InterfaceC20320l2> c1014a0 = this.f91663d;
        if (looperMyLooper == mainLooper) {
            c1014a0.setValue(interfaceC20320l2);
        } else {
            c1014a0.postValue(interfaceC20320l2);
        }
    }
}
