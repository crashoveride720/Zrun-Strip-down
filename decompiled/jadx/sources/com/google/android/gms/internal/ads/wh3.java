package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class wh3 {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    public static final wh3 f59090d = new wh3();

    /* JADX INFO: renamed from: a */
    public WeakReference f59091a;

    /* JADX INFO: renamed from: b */
    public boolean f59092b = false;

    /* JADX INFO: renamed from: c */
    public boolean f59093c = false;

    /* JADX INFO: renamed from: a */
    public static wh3 m57405a() {
        return f59090d;
    }

    /* JADX INFO: renamed from: b */
    public final void m57406b(Context context) {
        if (context == null) {
            return;
        }
        this.f59091a = new WeakReference(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new vh3(this), intentFilter);
    }

    /* JADX INFO: renamed from: c */
    public final void m57407c() {
        KeyguardManager keyguardManager;
        Context context = (Context) this.f59091a.get();
        if (context == null || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null) {
            return;
        }
        boolean zIsDeviceLocked = keyguardManager.isDeviceLocked();
        m57408d(this.f59092b, zIsDeviceLocked);
        this.f59093c = zIsDeviceLocked;
    }

    /* JADX INFO: renamed from: d */
    public final void m57408d(boolean z10, boolean z11) {
        if ((z11 || z10) == (this.f59093c || this.f59092b)) {
            return;
        }
        Iterator it = lh3.m52285a().m52289e().iterator();
        while (it.hasNext()) {
            ((dg3) it.next()).m48208g().m49275g(z11 || z10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m57409e(boolean z10) {
        this.f59092b = z10;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean m57410f() {
        return this.f59093c;
    }
}
