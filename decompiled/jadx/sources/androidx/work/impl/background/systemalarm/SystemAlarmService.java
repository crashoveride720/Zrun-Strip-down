package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.ServiceC1057u;
import p387i6.C14505n;
import p748y5.AbstractC20542j;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends ServiceC1057u implements C1294d.c {

    /* JADX INFO: renamed from: d */
    public static final String f6052d = AbstractC20542j.m96938f("SystemAlarmService");

    /* JADX INFO: renamed from: b */
    public C1294d f6053b;

    /* JADX INFO: renamed from: c */
    public boolean f6054c;

    @Override // androidx.work.impl.background.systemalarm.C1294d.c
    /* JADX INFO: renamed from: b */
    public void mo6873b() {
        this.f6054c = true;
        AbstractC20542j.m96936c().mo96939a(f6052d, "All commands completed in dispatcher", new Throwable[0]);
        C14505n.m75848a();
        stopSelf();
    }

    /* JADX INFO: renamed from: e */
    public final void m6874e() {
        C1294d c1294d = new C1294d(this);
        this.f6053b = c1294d;
        c1294d.m6905m(this);
    }

    @Override // androidx.lifecycle.ServiceC1057u, android.app.Service
    public void onCreate() {
        super.onCreate();
        m6874e();
        this.f6054c = false;
    }

    @Override // androidx.lifecycle.ServiceC1057u, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f6054c = true;
        this.f6053b.m6902j();
    }

    @Override // androidx.lifecycle.ServiceC1057u, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f6054c) {
            AbstractC20542j.m96936c().mo96941d(f6052d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f6053b.m6902j();
            m6874e();
            this.f6054c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f6053b.m6894a(intent, i11);
        return 3;
    }
}
