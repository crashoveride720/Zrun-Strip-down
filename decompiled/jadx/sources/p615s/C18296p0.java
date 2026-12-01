package p615s;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: s.p0 */
/* JADX INFO: loaded from: classes.dex */
public class C18296p0 extends C18302s0 {
    public C18296p0(Context context) {
        super(context, null);
    }

    /* JADX INFO: renamed from: i */
    public static C18296p0 m88876i(Context context) {
        return new C18296p0(context);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m88877k(Throwable th2) {
        StackTraceElement[] stackTrace;
        if (!th2.getClass().equals(RuntimeException.class) || (stackTrace = th2.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    @Override // p615s.C18302s0, p615s.C18294o0.b
    /* JADX INFO: renamed from: a */
    public void mo88870a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f93498a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // p615s.C18302s0, p615s.C18294o0.b
    /* JADX INFO: renamed from: b */
    public CameraCharacteristics mo88871b(String str) throws C18277g {
        try {
            return super.mo88871b(str);
        } catch (RuntimeException e10) {
            if (m88878j(e10)) {
                m88879l(e10);
            }
            throw e10;
        }
    }

    @Override // p615s.C18302s0, p615s.C18294o0.b
    /* JADX INFO: renamed from: d */
    public void mo88873d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C18277g {
        try {
            this.f93498a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        } catch (IllegalArgumentException e11) {
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            if (m88878j(e13)) {
                m88879l(e13);
            }
            throw e13;
        }
    }

    @Override // p615s.C18302s0, p615s.C18294o0.b
    /* JADX INFO: renamed from: f */
    public void mo88875f(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f93498a.unregisterAvailabilityCallback(availabilityCallback);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m88878j(Throwable th2) {
        return Build.VERSION.SDK_INT == 28 && m88877k(th2);
    }

    /* JADX INFO: renamed from: l */
    public final void m88879l(Throwable th2) throws C18277g {
        throw new C18277g(10001, th2);
    }
}
