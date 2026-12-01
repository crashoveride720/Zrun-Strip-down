package vg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: vg.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C19509h {

    /* JADX INFO: renamed from: a */
    public final Context f97964a;

    /* JADX INFO: renamed from: e */
    public Runnable f97968e;

    /* JADX INFO: renamed from: f */
    public boolean f97969f;

    /* JADX INFO: renamed from: c */
    public boolean f97966c = false;

    /* JADX INFO: renamed from: b */
    public final BroadcastReceiver f97965b = new b();

    /* JADX INFO: renamed from: d */
    public Handler f97967d = new Handler();

    /* JADX INFO: renamed from: vg.h$b */
    public final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                final boolean z10 = intent.getIntExtra("plugged", -1) <= 0;
                C19509h.this.f97967d.post(new Runnable() { // from class: vg.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C19509h.this.m93702f(z10);
                    }
                });
            }
        }
    }

    public C19509h(Context context, Runnable runnable) {
        this.f97964a = context;
        this.f97968e = runnable;
    }

    /* JADX INFO: renamed from: c */
    public void m93699c() {
        m93701e();
        if (this.f97969f) {
            this.f97967d.postDelayed(this.f97968e, 300000L);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m93700d() {
        m93701e();
        m93705i();
    }

    /* JADX INFO: renamed from: e */
    public final void m93701e() {
        this.f97967d.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: f */
    public final void m93702f(boolean z10) {
        this.f97969f = z10;
        if (this.f97966c) {
            m93699c();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m93703g() {
        if (this.f97966c) {
            return;
        }
        this.f97964a.registerReceiver(this.f97965b, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.f97966c = true;
    }

    /* JADX INFO: renamed from: h */
    public void m93704h() {
        m93703g();
        m93699c();
    }

    /* JADX INFO: renamed from: i */
    public final void m93705i() {
        if (this.f97966c) {
            this.f97964a.unregisterReceiver(this.f97965b);
            this.f97966c = false;
        }
    }
}
