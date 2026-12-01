package org.repackage.p542a.p543a.p544a.p545a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import org.repackage.p542a.p543a.p544a.InterfaceC17363a;

/* JADX INFO: renamed from: org.repackage.a.a.a.a.b */
/* JADX INFO: loaded from: classes6.dex */
public class ServiceConnectionC17365b implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17366c f88608a;

    public ServiceConnectionC17365b(C17366c c17366c) {
        this.f88608a = c17366c;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f88608a.f88609a = InterfaceC17363a.a.m84816a(iBinder);
        synchronized (this.f88608a.f88612d) {
            this.f88608a.f88612d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f88608a.f88609a = null;
    }
}
