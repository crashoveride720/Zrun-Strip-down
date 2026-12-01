package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ServiceC1057u;
import p748y5.AbstractC20542j;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends ServiceC1057u implements C1298a.b {

    /* JADX INFO: renamed from: f */
    public static final String f6094f = AbstractC20542j.m96938f("SystemFgService");

    /* JADX INFO: renamed from: g */
    public static SystemForegroundService f6095g = null;

    /* JADX INFO: renamed from: b */
    public Handler f6096b;

    /* JADX INFO: renamed from: c */
    public boolean f6097c;

    /* JADX INFO: renamed from: d */
    public C1298a f6098d;

    /* JADX INFO: renamed from: e */
    public NotificationManager f6099e;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$a */
    public class RunnableC1295a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f6100a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Notification f6101b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f6102c;

        public RunnableC1295a(int i10, Notification notification, int i11) {
            this.f6100a = i10;
            this.f6101b = notification;
            this.f6102c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = Build.VERSION.SDK_INT;
            SystemForegroundService systemForegroundService = SystemForegroundService.this;
            if (i10 >= 29) {
                systemForegroundService.startForeground(this.f6100a, this.f6101b, this.f6102c);
            } else {
                systemForegroundService.startForeground(this.f6100a, this.f6101b);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$b */
    public class RunnableC1296b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f6104a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Notification f6105b;

        public RunnableC1296b(int i10, Notification notification) {
            this.f6104a = i10;
            this.f6105b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f6099e.notify(this.f6104a, this.f6105b);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$c */
    public class RunnableC1297c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f6107a;

        public RunnableC1297c(int i10) {
            this.f6107a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f6099e.cancel(this.f6107a);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m6907e() {
        this.f6096b = new Handler(Looper.getMainLooper());
        this.f6099e = (NotificationManager) getApplicationContext().getSystemService("notification");
        C1298a c1298a = new C1298a(getApplicationContext());
        this.f6098d = c1298a;
        c1298a.m6920m(this);
    }

    @Override // androidx.work.impl.foreground.C1298a.b
    /* JADX INFO: renamed from: a */
    public void mo6908a(int i10, Notification notification) {
        this.f6096b.post(new RunnableC1296b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.C1298a.b
    /* JADX INFO: renamed from: c */
    public void mo6909c(int i10, int i11, Notification notification) {
        this.f6096b.post(new RunnableC1295a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.C1298a.b
    /* JADX INFO: renamed from: d */
    public void mo6910d(int i10) {
        this.f6096b.post(new RunnableC1297c(i10));
    }

    @Override // androidx.lifecycle.ServiceC1057u, android.app.Service
    public void onCreate() {
        super.onCreate();
        f6095g = this;
        m6907e();
    }

    @Override // androidx.lifecycle.ServiceC1057u, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f6098d.m6918k();
    }

    @Override // androidx.lifecycle.ServiceC1057u, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f6097c) {
            AbstractC20542j.m96936c().mo96941d(f6094f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f6098d.m6918k();
            m6907e();
            this.f6097c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f6098d.m6919l(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.C1298a.b
    public void stop() {
        this.f6097c = true;
        AbstractC20542j.m96936c().mo96939a(f6094f, "All commands completed.", new Throwable[0]);
        stopForeground(true);
        f6095g = null;
        stopSelf();
    }
}
