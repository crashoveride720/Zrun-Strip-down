package p615s;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;
import p628t.C18563q;

/* JADX INFO: renamed from: s.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18270c0 {

    /* JADX INFO: renamed from: a */
    public final a f93425a;

    /* JADX INFO: renamed from: s.c0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo88819a(C18563q c18563q) throws C18277g;
    }

    /* JADX INFO: renamed from: s.c0$b */
    public static final class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a */
        public final CameraDevice.StateCallback f93426a;

        /* JADX INFO: renamed from: b */
        public final Executor f93427b;

        public b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.f93427b = executor;
            this.f93426a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(final CameraDevice cameraDevice) {
            this.f93427b.execute(new Runnable() { // from class: s.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93428a.f93426a.onClosed(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(final CameraDevice cameraDevice) {
            this.f93427b.execute(new Runnable() { // from class: s.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93433a.f93426a.onDisconnected(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(final CameraDevice cameraDevice, final int i10) {
            this.f93427b.execute(new Runnable() { // from class: s.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93430a.f93426a.onError(cameraDevice, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            this.f93427b.execute(new Runnable() { // from class: s.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93439a.f93426a.onOpened(cameraDevice);
                }
            });
        }
    }

    public C18270c0(CameraDevice cameraDevice, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f93425a = new C18284j0(cameraDevice);
        } else {
            this.f93425a = C18282i0.m88853e(cameraDevice, handler);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C18270c0 m88817b(CameraDevice cameraDevice, Handler handler) {
        return new C18270c0(cameraDevice, handler);
    }

    /* JADX INFO: renamed from: a */
    public void m88818a(C18563q c18563q) throws C18277g {
        this.f93425a.mo88819a(c18563q);
    }
}
