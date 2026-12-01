package com.google.android.gms.common.stats;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.InterfaceC8665a1;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p641te.C18881c;
import se.C18476o;

/* JADX INFO: renamed from: com.google.android.gms.common.stats.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8743b {

    /* JADX INFO: renamed from: b */
    public static final Object f42388b = new Object();

    /* JADX INFO: renamed from: c */
    public static volatile C8743b f42389c;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f42390a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public static C8743b m45853b() {
        if (f42389c == null) {
            synchronized (f42388b) {
                try {
                    if (f42389c == null) {
                        f42389c = new C8743b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C8743b c8743b = f42389c;
        C8690k.m45797i(c8743b);
        return c8743b;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m45854f(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof InterfaceC8665a1);
    }

    /* JADX INFO: renamed from: g */
    public static void m45855g(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m45856h(Context context, Intent intent, ServiceConnection serviceConnection, int i10, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!C18476o.m89660e() || executor == null) ? context.bindService(intent, serviceConnection, i10) : context.bindService(intent, i10, executor, serviceConnection);
    }

    /* JADX INFO: renamed from: a */
    public boolean m45857a(Context context, Intent intent, ServiceConnection serviceConnection, int i10) {
        return m45860e(context, context.getClass().getName(), intent, serviceConnection, i10, true, null);
    }

    /* JADX INFO: renamed from: c */
    public void m45858c(Context context, ServiceConnection serviceConnection) {
        if (m45854f(serviceConnection)) {
            ConcurrentHashMap concurrentHashMap = this.f42390a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    m45855g(context, (ServiceConnection) concurrentHashMap.get(serviceConnection));
                    return;
                } finally {
                    this.f42390a.remove(serviceConnection);
                }
            }
        }
        m45855g(context, serviceConnection);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m45859d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i10, Executor executor) {
        return m45860e(context, str, intent, serviceConnection, 4225, true, executor);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m45860e(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i10, boolean z10, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C18881c.m91789a(context).m91784c(packageName, 0).flags & BmLocated.ALIGN_BOTTOM) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!m45854f(serviceConnection)) {
            return m45856h(context, intent, serviceConnection, i10, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.f42390a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean zM45856h = m45856h(context, intent, serviceConnection, i10, executor);
            if (zM45856h) {
                return zM45856h;
            }
            this.f42390a.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th2) {
            this.f42390a.remove(serviceConnection, serviceConnection);
            throw th2;
        }
    }
}
