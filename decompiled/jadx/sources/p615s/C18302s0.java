package p615s;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p490n6.C16412h0;
import p630t1.C18595i;

/* JADX INFO: renamed from: s.s0 */
/* JADX INFO: loaded from: classes.dex */
public class C18302s0 implements C18294o0.b {

    /* JADX INFO: renamed from: a */
    public final CameraManager f93498a;

    /* JADX INFO: renamed from: b */
    public final Object f93499b;

    /* JADX INFO: renamed from: s.s0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Map<CameraManager.AvailabilityCallback, C18294o0.a> f93500a = new HashMap();

        /* JADX INFO: renamed from: b */
        public final Handler f93501b;

        public a(Handler handler) {
            this.f93501b = handler;
        }
    }

    public C18302s0(Context context, Object obj) {
        this.f93498a = (CameraManager) context.getSystemService(PixelReadParams.DEFAULT_FILTER_ID);
        this.f93499b = obj;
    }

    /* JADX INFO: renamed from: h */
    public static C18302s0 m88880h(Context context, Handler handler) {
        return new C18302s0(context, new a(handler));
    }

    @Override // p615s.C18294o0.b
    /* JADX INFO: renamed from: a */
    public void mo88870a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        C18294o0.a aVar;
        if (executor == null) {
            C16412h0.m82600a("executor was null");
            return;
        }
        a aVar2 = (a) this.f93499b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f93500a) {
                try {
                    aVar = aVar2.f93500a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new C18294o0.a(executor, availabilityCallback);
                        aVar2.f93500a.put(availabilityCallback, aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            aVar = null;
        }
        this.f93498a.registerAvailabilityCallback(aVar, aVar2.f93501b);
    }

    @Override // p615s.C18294o0.b
    /* JADX INFO: renamed from: b */
    public CameraCharacteristics mo88871b(String str) throws C18277g {
        try {
            return this.f93498a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }

    @Override // p615s.C18294o0.b
    /* JADX INFO: renamed from: c */
    public Set<Set<String>> mo88872c() throws C18277g {
        return Collections.EMPTY_SET;
    }

    @Override // p615s.C18294o0.b
    /* JADX INFO: renamed from: d */
    public void mo88873d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C18277g {
        C18595i.m90007g(executor);
        C18595i.m90007g(stateCallback);
        try {
            this.f93498a.openCamera(str, new C18270c0.b(executor, stateCallback), ((a) this.f93499b).f93501b);
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }

    @Override // p615s.C18294o0.b
    /* JADX INFO: renamed from: e */
    public String[] mo88874e() throws C18277g {
        try {
            return this.f93498a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }

    @Override // p615s.C18294o0.b
    /* JADX INFO: renamed from: f */
    public void mo88875f(CameraManager.AvailabilityCallback availabilityCallback) {
        C18294o0.a aVarRemove;
        if (availabilityCallback != null) {
            a aVar = (a) this.f93499b;
            synchronized (aVar.f93500a) {
                aVarRemove = aVar.f93500a.remove(availabilityCallback);
            }
        } else {
            aVarRemove = null;
        }
        if (aVarRemove != null) {
            aVarRemove.m88868d();
        }
        this.f93498a.unregisterAvailabilityCallback(aVarRemove);
    }
}
