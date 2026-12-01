package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class s24 extends BroadcastReceiver implements t14, qr3 {

    /* JADX INFO: renamed from: a */
    public final Context f56181a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f56182b;

    /* JADX INFO: renamed from: c */
    public boolean f56183c = true;

    public s24(Context context, ExecutorService executorService) {
        this.f56181a = context;
        this.f56182b = executorService;
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: a */
    public final void mo49039a(Map map) {
        map.put("up", Boolean.valueOf(m55422d()));
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: b */
    public final void mo49040b(Map map) {
        map.put("up", Boolean.valueOf(m55422d()));
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: c */
    public final void mo49041c(Map map, Context context, View view) {
        map.put("up", Boolean.valueOf(m55422d()));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m55422d() {
        return this.f56183c;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Void m55423e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.f56181a.registerReceiver(this, intentFilter);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m55424f(boolean z10) {
        this.f56183c = z10;
    }

    @Override // com.google.android.gms.internal.ads.qr3
    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46564k() {
        return jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.r24
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.f55318a.m55423e();
                return null;
            }
        }, this.f56182b);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            m55424f(true);
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            m55424f(false);
        }
    }
}
