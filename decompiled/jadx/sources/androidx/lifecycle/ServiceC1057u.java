package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: renamed from: androidx.lifecycle.u */
/* JADX INFO: loaded from: classes.dex */
public class ServiceC1057u extends Service implements LifecycleOwner {

    /* JADX INFO: renamed from: a */
    public final C1056t0 f4590a = new C1056t0(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f4590a.m5354a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getClass();
        this.f4590a.m5355b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f4590a.m5356c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f4590a.m5357d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i10) {
        this.f4590a.m5358e();
        super.onStart(intent, i10);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
