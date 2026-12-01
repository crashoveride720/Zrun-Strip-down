package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.view.View;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class w24 implements t14, qr3 {

    /* JADX INFO: renamed from: h */
    public static final String[] f58885h = {"android:establish_vpn_service", "android:establish_vpn_manager"};

    /* JADX INFO: renamed from: a */
    public final Context f58886a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f58887b;

    /* JADX INFO: renamed from: c */
    public final String[] f58888c;

    /* JADX INFO: renamed from: d */
    public long f58889d = 0;

    /* JADX INFO: renamed from: e */
    public long f58890e = 0;

    /* JADX INFO: renamed from: f */
    public long f58891f = -1;

    /* JADX INFO: renamed from: g */
    public boolean f58892g = false;

    public w24(Context context, vo3 vo3Var, ExecutorService executorService, String[] strArr) {
        this.f58886a = context;
        this.f58887b = executorService;
        this.f58888c = strArr;
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: a */
    public final void mo49039a(Map map) {
        m57236d();
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: b */
    public final void mo49040b(Map map) {
        long j10;
        long j11;
        m57236d();
        synchronized (this) {
            try {
                j10 = this.f58892g ? this.f58890e - this.f58889d : -1L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        map.put("vs", Long.valueOf(j10));
        synchronized (this) {
            j11 = this.f58891f;
            this.f58891f = -1L;
        }
        map.put("vf", Long.valueOf(j11));
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: c */
    public final void mo49041c(Map map, Context context, View view) {
        m57236d();
    }

    /* JADX INFO: renamed from: d */
    public final void m57236d() {
        synchronized (this) {
            try {
                if (this.f58892g) {
                    this.f58890e = System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m57237e() {
        u24 u24Var = new u24(this);
        try {
            Object systemService = this.f58886a.getSystemService("appops");
            if (systemService == null) {
                throw null;
            }
            ((AppOpsManager) systemService).startWatchingActive(this.f58888c, this.f58887b, u24Var);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m57238f(long j10) {
        this.f58889d = j10;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long m57239g() {
        return this.f58890e;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m57240h(long j10) {
        this.f58891f = j10;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m57241i(boolean z10) {
        this.f58892g = z10;
    }

    @Override // com.google.android.gms.internal.ads.qr3
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46564k() {
        return Build.VERSION.SDK_INT < 30 ? jf4.m51319b() : jf4.m51322e(new Runnable() { // from class: com.google.android.gms.internal.ads.v24
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f58306a.m57237e();
            }
        }, this.f58887b);
    }
}
