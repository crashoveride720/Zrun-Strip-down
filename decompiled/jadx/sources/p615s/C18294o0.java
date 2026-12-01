package p615s;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p038c0.C2078l;

/* JADX INFO: renamed from: s.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18294o0 {

    /* JADX INFO: renamed from: a */
    public final b f93483a;

    /* JADX INFO: renamed from: b */
    public final Map<String, C18268b0> f93484b = new ArrayMap(4);

    /* JADX INFO: renamed from: s.o0$a */
    public static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a */
        public final Executor f93485a;

        /* JADX INFO: renamed from: b */
        public final CameraManager.AvailabilityCallback f93486b;

        /* JADX INFO: renamed from: c */
        public final Object f93487c = new Object();

        /* JADX INFO: renamed from: d */
        public boolean f93488d = false;

        public a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f93485a = executor;
            this.f93486b = availabilityCallback;
        }

        /* JADX INFO: renamed from: d */
        public void m88868d() {
            synchronized (this.f93487c) {
                this.f93488d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f93487c) {
                try {
                    if (!this.f93488d) {
                        this.f93485a.execute(new Runnable() { // from class: s.m0
                            @Override // java.lang.Runnable
                            public final void run() {
                                C18275f.m88826a(this.f93472a.f93486b);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.f93487c) {
                try {
                    if (!this.f93488d) {
                        this.f93485a.execute(new Runnable() { // from class: s.l0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f93466a.f93486b.onCameraAvailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.f93487c) {
                try {
                    if (!this.f93488d) {
                        this.f93485a.execute(new Runnable() { // from class: s.n0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f93478a.f93486b.onCameraUnavailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: s.o0$b */
    public interface b {
        /* JADX INFO: renamed from: g */
        static b m88869g(Context context, Handler handler) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return new C18300r0(context);
            }
            if (i10 >= 29) {
                return new C18298q0(context);
            }
            return i10 >= 28 ? C18296p0.m88876i(context) : C18302s0.m88880h(context, handler);
        }

        /* JADX INFO: renamed from: a */
        void mo88870a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        /* JADX INFO: renamed from: b */
        CameraCharacteristics mo88871b(String str) throws C18277g;

        /* JADX INFO: renamed from: c */
        Set<Set<String>> mo88872c() throws C18277g;

        /* JADX INFO: renamed from: d */
        void mo88873d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C18277g;

        /* JADX INFO: renamed from: e */
        String[] mo88874e() throws C18277g;

        /* JADX INFO: renamed from: f */
        void mo88875f(CameraManager.AvailabilityCallback availabilityCallback);
    }

    public C18294o0(b bVar) {
        this.f93483a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public static C18294o0 m88857a(Context context) {
        return m88858b(context, C2078l.m8926a());
    }

    /* JADX INFO: renamed from: b */
    public static C18294o0 m88858b(Context context, Handler handler) {
        return new C18294o0(b.m88869g(context, handler));
    }

    /* JADX INFO: renamed from: c */
    public C18268b0 m88859c(String str) throws C18277g {
        C18268b0 c18268b0M88810e;
        synchronized (this.f93484b) {
            c18268b0M88810e = this.f93484b.get(str);
            if (c18268b0M88810e == null) {
                try {
                    c18268b0M88810e = C18268b0.m88810e(this.f93483a.mo88871b(str), str);
                    this.f93484b.put(str, c18268b0M88810e);
                } catch (AssertionError e10) {
                    throw new C18277g(10002, e10.getMessage(), e10);
                }
            }
        }
        return c18268b0M88810e;
    }

    /* JADX INFO: renamed from: d */
    public String[] m88860d() throws C18277g {
        return this.f93483a.mo88874e();
    }

    /* JADX INFO: renamed from: e */
    public Set<Set<String>> m88861e() throws C18277g {
        return this.f93483a.mo88872c();
    }

    /* JADX INFO: renamed from: f */
    public void m88862f(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C18277g {
        this.f93483a.mo88873d(str, executor, stateCallback);
    }

    /* JADX INFO: renamed from: g */
    public void m88863g(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f93483a.mo88870a(executor, availabilityCallback);
    }

    /* JADX INFO: renamed from: h */
    public void m88864h(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f93483a.mo88875f(availabilityCallback);
    }
}
