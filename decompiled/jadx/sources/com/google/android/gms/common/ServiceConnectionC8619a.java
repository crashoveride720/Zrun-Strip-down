package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.internal.C8690k;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.common.a */
/* JADX INFO: loaded from: classes3.dex */
public class ServiceConnectionC8619a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public boolean f42194a = false;

    /* JADX INFO: renamed from: b */
    public final BlockingQueue f42195b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: a */
    public IBinder m45589a(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C8690k.m45796h("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f42194a) {
            C18248r0.m88772a("Cannot call get on this connection more than once");
            return null;
        }
        this.f42194a = true;
        IBinder iBinder = (IBinder) this.f42195b.poll(j10, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f42195b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
