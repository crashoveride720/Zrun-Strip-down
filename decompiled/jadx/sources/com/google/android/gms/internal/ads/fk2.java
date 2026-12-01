package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class fk2 {

    /* JADX INFO: renamed from: f */
    public static fk2 f47633f;

    /* JADX INFO: renamed from: a */
    public final Executor f47634a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f47635b;

    /* JADX INFO: renamed from: c */
    public final Object f47636c;

    /* JADX INFO: renamed from: d */
    public int f47637d;

    /* JADX INFO: renamed from: e */
    public boolean f47638e;

    public fk2(final Context context) {
        Executor executorM55700a = si1.m55700a();
        this.f47634a = executorM55700a;
        this.f47635b = new CopyOnWriteArrayList();
        this.f47636c = new Object();
        this.f47637d = 0;
        executorM55700a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ch2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new ej2(this.f45324a, null), intentFilter);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static synchronized fk2 m49326a(Context context) {
        try {
            if (f47633f == null) {
                f47633f = new fk2(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f47633f;
    }

    /* JADX INFO: renamed from: b */
    public final void m49327b(zd2 zd2Var, Executor executor) {
        boolean z10;
        m49332g();
        bg2 bg2Var = new bg2(this, zd2Var, executor);
        synchronized (this.f47636c) {
            this.f47635b.add(bg2Var);
            z10 = this.f47638e;
        }
        if (z10) {
            bg2Var.m46959b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m49328c() {
        int i10;
        synchronized (this.f47636c) {
            i10 = this.f47637d;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m49329d(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    i10 = 1;
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i10 = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i10 = 4;
                                break;
                            case 13:
                                i10 = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i10 = 6;
                                break;
                            case 18:
                                i10 = 2;
                                break;
                            case 20:
                                if (Build.VERSION.SDK_INT >= 29) {
                                    i10 = 9;
                                }
                                break;
                        }
                    } else if (type == 1) {
                        i10 = 2;
                    } else if (type == 4 || type == 5) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i10 = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i10 = 4;
                                break;
                            case 13:
                                i10 = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i10 = 6;
                                break;
                            case 18:
                                i10 = 2;
                                break;
                            case 20:
                                if (Build.VERSION.SDK_INT >= 29) {
                                    i10 = 9;
                                }
                                break;
                        }
                    } else if (type != 6) {
                        i10 = type != 9 ? 8 : 7;
                    } else {
                        i10 = 5;
                    }
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT < 31 || i10 != 5) {
            m49330e(i10);
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                throw null;
            }
            yc2 yc2Var = new yc2(this);
            telephonyManager.registerTelephonyCallback(this.f47634a, yc2Var);
            telephonyManager.unregisterTelephonyCallback(yc2Var);
        } catch (RuntimeException unused2) {
            m49330e(5);
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Executor m49331f() {
        return this.f47634a;
    }

    /* JADX INFO: renamed from: g */
    public final void m49332g() {
        CopyOnWriteArrayList<bg2> copyOnWriteArrayList = this.f47635b;
        for (bg2 bg2Var : copyOnWriteArrayList) {
            if (bg2Var.m46958a()) {
                copyOnWriteArrayList.remove(bg2Var);
            }
        }
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void m49330e(int i10) {
        m49332g();
        synchronized (this.f47636c) {
            try {
                if (this.f47638e && this.f47637d == i10) {
                    return;
                }
                this.f47638e = true;
                this.f47637d = i10;
                Iterator it = this.f47635b.iterator();
                while (it.hasNext()) {
                    ((bg2) it.next()).m46959b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
