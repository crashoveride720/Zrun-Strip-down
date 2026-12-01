package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.C8743b;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p782ze.HandlerC21239p;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.z0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8721z0 extends AbstractC8678f {

    /* JADX INFO: renamed from: g */
    public final HashMap f42375g = new HashMap();

    /* JADX INFO: renamed from: h */
    public final Context f42376h;

    /* JADX INFO: renamed from: i */
    public volatile Handler f42377i;

    /* JADX INFO: renamed from: j */
    public final C8719y0 f42378j;

    /* JADX INFO: renamed from: k */
    public final C8743b f42379k;

    /* JADX INFO: renamed from: l */
    public final long f42380l;

    /* JADX INFO: renamed from: m */
    public final long f42381m;

    /* JADX INFO: renamed from: n */
    public volatile Executor f42382n;

    public C8721z0(Context context, Looper looper, Executor executor) {
        C8719y0 c8719y0 = new C8719y0(this, null);
        this.f42378j = c8719y0;
        this.f42376h = context.getApplicationContext();
        this.f42377i = new HandlerC21239p(looper, c8719y0);
        this.f42379k = C8743b.m45853b();
        this.f42380l = 5000L;
        this.f42381m = 300000L;
        this.f42382n = executor;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8678f
    /* JADX INFO: renamed from: c */
    public final ConnectionResult mo45772c(C8715w0 c8715w0, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResultM45843j;
        C8690k.m45798j(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f42375g;
        synchronized (map) {
            try {
                ServiceConnectionC8717x0 serviceConnectionC8717x0 = (ServiceConnectionC8717x0) map.get(c8715w0);
                if (executor == null) {
                    executor = this.f42382n;
                }
                if (serviceConnectionC8717x0 == null) {
                    serviceConnectionC8717x0 = new ServiceConnectionC8717x0(this, c8715w0);
                    serviceConnectionC8717x0.m45835b(serviceConnection, serviceConnection, str);
                    connectionResultM45843j = serviceConnectionC8717x0.m45843j(str, executor);
                    map.put(c8715w0, serviceConnectionC8717x0);
                } else {
                    this.f42377i.removeMessages(0, c8715w0);
                    if (serviceConnectionC8717x0.m45839f(serviceConnection)) {
                        String string = c8715w0.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    serviceConnectionC8717x0.m45835b(serviceConnection, serviceConnection, str);
                    int iM45838e = serviceConnectionC8717x0.m45838e();
                    if (iM45838e == 1) {
                        serviceConnection.onServiceConnected(serviceConnectionC8717x0.m45842i(), serviceConnectionC8717x0.m45841h());
                    } else if (iM45838e == 2) {
                        connectionResultM45843j = serviceConnectionC8717x0.m45843j(str, executor);
                    }
                    connectionResultM45843j = null;
                }
                if (serviceConnectionC8717x0.m45837d()) {
                    return ConnectionResult.RESULT_SUCCESS;
                }
                if (connectionResultM45843j == null) {
                    connectionResultM45843j = new ConnectionResult(-1);
                }
                return connectionResultM45843j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8678f
    /* JADX INFO: renamed from: e */
    public final void mo45774e(C8715w0 c8715w0, ServiceConnection serviceConnection, String str) {
        C8690k.m45798j(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f42375g;
        synchronized (map) {
            try {
                ServiceConnectionC8717x0 serviceConnectionC8717x0 = (ServiceConnectionC8717x0) map.get(c8715w0);
                if (serviceConnectionC8717x0 == null) {
                    String string = c8715w0.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!serviceConnectionC8717x0.m45839f(serviceConnection)) {
                    String string2 = c8715w0.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                serviceConnectionC8717x0.m45836c(serviceConnection, str);
                if (serviceConnectionC8717x0.m45840g()) {
                    this.f42377i.sendMessageDelayed(this.f42377i.obtainMessage(0, c8715w0), this.f42380l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ HashMap m45844f() {
        return this.f42375g;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Context m45845g() {
        return this.f42376h;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Handler m45846h() {
        return this.f42377i;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C8743b m45847i() {
        return this.f42379k;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long m45848j() {
        return this.f42381m;
    }
}
