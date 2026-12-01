package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class sq2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f56548a;

    /* JADX INFO: renamed from: b */
    public final Context f56549b;

    public sq2(tf4 tf4Var, Context context) {
        this.f56548a = tf4Var;
        this.f56549b = context;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m55800c(Intent intent) {
        if (intent == null) {
            return false;
        }
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ tq2 m55801a() {
        double intExtra;
        boolean zIsCharging;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43687Td)).booleanValue()) {
            BatteryManager batteryManager = (BatteryManager) this.f56549b.getSystemService("batterymanager");
            intExtra = batteryManager != null ? ((double) batteryManager.getIntProperty(4)) / 100.0d : -1.0d;
            zIsCharging = batteryManager != null ? batteryManager.isCharging() : m55800c(m55802b());
        } else {
            Intent intentM55802b = m55802b();
            boolean zM55800c = m55800c(intentM55802b);
            intExtra = intentM55802b != null ? ((double) intentM55802b.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1)) / ((double) intentM55802b.getIntExtra("scale", -1)) : -1.0d;
            zIsCharging = zM55800c;
        }
        return new tq2(intExtra, zIsCharging);
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: b */
    public final Intent m55802b() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        return (!((Boolean) C19327a0.m93451c().m58502d(b40.f43618Pc)).booleanValue() || Build.VERSION.SDK_INT < 33) ? this.f56549b.registerReceiver(null, intentFilter) : this.f56549b.registerReceiver(null, intentFilter, 4);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f56548a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.pq2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f54605a.m55801a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 14;
    }
}
