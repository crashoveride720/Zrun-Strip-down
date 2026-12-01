package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.app.AppOpsManager$OnOpActiveChangedListener;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wt */
/* JADX INFO: loaded from: classes4.dex */
public final class C9614wt {

    /* JADX INFO: renamed from: g */
    public static final String[] f59306g = {"android:establish_vpn_service", "android:establish_vpn_manager"};

    /* JADX INFO: renamed from: a */
    public long f59307a = 0;

    /* JADX INFO: renamed from: b */
    public long f59308b = 0;

    /* JADX INFO: renamed from: c */
    public long f59309c = -1;

    /* JADX INFO: renamed from: d */
    public boolean f59310d = false;

    /* JADX INFO: renamed from: e */
    public AppOpsManager$OnOpActiveChangedListener f59311e;

    /* JADX INFO: renamed from: f */
    public AppOpsManager f59312f;

    public C9614wt(Context context, Executor executor, String[] strArr) {
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        this.f59311e = new C9502tt(this);
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            this.f59312f = appOpsManager;
            appOpsManager.startWatchingActive(strArr, executor, this.f59311e);
        } catch (IllegalArgumentException | NoSuchMethodError unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C9614wt m57583a(Context context, Executor executor) {
        return new C9614wt(context, executor, f59306g);
    }

    /* JADX INFO: renamed from: b */
    public final void m57584b() {
        if (this.f59310d) {
            this.f59308b = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m57585c() {
        if (this.f59310d) {
            return this.f59308b - this.f59307a;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: d */
    public final long m57586d() {
        long j10 = this.f59309c;
        this.f59309c = -1L;
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m57587e(long j10) {
        this.f59307a = j10;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m57588f() {
        return this.f59308b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m57589g(long j10) {
        this.f59309c = j10;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m57590h(boolean z10) {
        this.f59310d = z10;
    }
}
