package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.p0 */
/* JADX INFO: loaded from: classes3.dex */
public final class ServiceConnectionC8701p0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f42347a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8669c f42348b;

    public ServiceConnectionC8701p0(AbstractC8669c abstractC8669c, int i10) {
        Objects.requireNonNull(abstractC8669c);
        this.f42348b = abstractC8669c;
        this.f42347a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC8669c abstractC8669c = this.f42348b;
        if (iBinder == null) {
            abstractC8669c.m45710T(16);
            return;
        }
        synchronized (abstractC8669c.m45712V()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC8669c.m45713W((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC8686i)) ? new C8682g0(iBinder) : (InterfaceC8686i) iInterfaceQueryLocalInterface);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f42348b.m45706P(0, null, this.f42347a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC8669c abstractC8669c = this.f42348b;
        synchronized (abstractC8669c.m45712V()) {
            abstractC8669c.m45713W(null);
        }
        AbstractC8669c abstractC8669c2 = this.f42348b;
        int i10 = this.f42347a;
        Handler handler = abstractC8669c2.f42283l;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
