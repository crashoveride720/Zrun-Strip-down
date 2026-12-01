package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.C8743b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import se.C18485x;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.x0 */
/* JADX INFO: loaded from: classes3.dex */
public final class ServiceConnectionC8717x0 implements ServiceConnection, InterfaceC8665a1 {

    /* JADX INFO: renamed from: a */
    public final Map f42365a;

    /* JADX INFO: renamed from: b */
    public int f42366b;

    /* JADX INFO: renamed from: c */
    public boolean f42367c;

    /* JADX INFO: renamed from: d */
    public IBinder f42368d;

    /* JADX INFO: renamed from: e */
    public final C8715w0 f42369e;

    /* JADX INFO: renamed from: f */
    public ComponentName f42370f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C8721z0 f42371g;

    public ServiceConnectionC8717x0(C8721z0 c8721z0, C8715w0 c8715w0) {
        Objects.requireNonNull(c8721z0);
        this.f42371g = c8721z0;
        this.f42369e = c8715w0;
        this.f42365a = new HashMap();
        this.f42366b = 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m45834a(String str) {
        C8715w0 c8715w0 = this.f42369e;
        C8721z0 c8721z0 = this.f42371g;
        c8721z0.m45846h().removeMessages(1, c8715w0);
        c8721z0.m45847i().m45858c(c8721z0.m45845g(), this);
        this.f42367c = false;
        this.f42366b = 2;
    }

    /* JADX INFO: renamed from: b */
    public final void m45835b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f42365a.put(serviceConnection, serviceConnection2);
    }

    /* JADX INFO: renamed from: c */
    public final void m45836c(ServiceConnection serviceConnection, String str) {
        this.f42365a.remove(serviceConnection);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m45837d() {
        return this.f42367c;
    }

    /* JADX INFO: renamed from: e */
    public final int m45838e() {
        return this.f42366b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m45839f(ServiceConnection serviceConnection) {
        return this.f42365a.containsKey(serviceConnection);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m45840g() {
        return this.f42365a.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public final IBinder m45841h() {
        return this.f42368d;
    }

    /* JADX INFO: renamed from: i */
    public final ComponentName m45842i() {
        return this.f42370f;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ConnectionResult m45843j(String str, Executor executor) throws Throwable {
        try {
            Intent intentM45802a = C8691k0.m45802a(this.f42371g.m45845g(), this.f42369e);
            this.f42366b = 3;
            StrictMode.VmPolicy vmPolicyM89671a = C18485x.m89671a();
            try {
                C8721z0 c8721z0 = this.f42371g;
                C8743b c8743bM45847i = c8721z0.m45847i();
                Context contextM45845g = c8721z0.m45845g();
                C8715w0 c8715w0 = this.f42369e;
                try {
                    boolean zM45859d = c8743bM45847i.m45859d(contextM45845g, str, intentM45802a, this, 4225, executor);
                    this.f42367c = zM45859d;
                    if (zM45859d) {
                        c8721z0.m45846h().sendMessageDelayed(c8721z0.m45846h().obtainMessage(1, c8715w0), c8721z0.m45848j());
                        ConnectionResult connectionResult = ConnectionResult.RESULT_SUCCESS;
                        StrictMode.setVmPolicy(vmPolicyM89671a);
                        return connectionResult;
                    }
                    this.f42366b = 2;
                    try {
                        c8721z0.m45847i().m45858c(c8721z0.m45845g(), this);
                    } catch (IllegalArgumentException unused) {
                    }
                    ConnectionResult connectionResult2 = new ConnectionResult(16);
                    StrictMode.setVmPolicy(vmPolicyM89671a);
                    return connectionResult2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    StrictMode.setVmPolicy(vmPolicyM89671a);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (C8687i0 e10) {
            return e10.f42331a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C8721z0 c8721z0 = this.f42371g;
        synchronized (c8721z0.m45844f()) {
            try {
                c8721z0.m45846h().removeMessages(1, this.f42369e);
                this.f42368d = iBinder;
                this.f42370f = componentName;
                Iterator it = this.f42365a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f42366b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C8721z0 c8721z0 = this.f42371g;
        synchronized (c8721z0.m45844f()) {
            try {
                c8721z0.m45846h().removeMessages(1, this.f42369e);
                this.f42368d = null;
                this.f42370f = componentName;
                Iterator it = this.f42365a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f42366b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
