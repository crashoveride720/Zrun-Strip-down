package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d54 {

    /* JADX INFO: renamed from: a */
    public final z64 f45737a;

    /* JADX INFO: renamed from: b */
    public final Context f45738b;

    /* JADX INFO: renamed from: c */
    public final e54 f45739c;

    /* JADX INFO: renamed from: f */
    public boolean f45742f;

    /* JADX INFO: renamed from: g */
    public final Intent f45743g;

    /* JADX INFO: renamed from: i */
    public ServiceConnection f45745i;

    /* JADX INFO: renamed from: j */
    public IInterface f45746j;

    /* JADX INFO: renamed from: e */
    public final List f45741e = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final String f45740d = "OverlayDisplayService";

    /* JADX INFO: renamed from: h */
    public final IBinder.DeathRecipient f45744h = new IBinder.DeathRecipient() { // from class: com.google.android.gms.internal.ads.y44
        @Override // android.os.IBinder.DeathRecipient
        public final /* synthetic */ void binderDied() {
            this.f60095a.m48083d();
        }
    };

    public d54(Context context, e54 e54Var, String str, Intent intent, u44 u44Var) {
        this.f45738b = context;
        this.f45739c = e54Var;
        final String str2 = "OverlayDisplayService";
        this.f45743g = intent;
        this.f45737a = c74.m47670a(new z64(str2) { // from class: com.google.android.gms.internal.ads.c54
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                HandlerThread handlerThread = new HandlerThread("OverlayDisplayService", 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m48080a(final Runnable runnable) {
        m48087h(new Runnable() { // from class: com.google.android.gms.internal.ads.z44
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f60793a.m48084e(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m48081b() {
        m48087h(new Runnable() { // from class: com.google.android.gms.internal.ads.a54
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f42589a.m48085f();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final IInterface m48082c() {
        return this.f45746j;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m48083d() {
        this.f45739c.m48558a("%s : Binder has died.", this.f45740d);
        List list = this.f45741e;
        synchronized (list) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m48084e(Runnable runnable) {
        if (this.f45746j != null || this.f45742f) {
            if (!this.f45742f) {
                runnable.run();
                return;
            }
            this.f45739c.m48558a("Waiting to bind to the service.", new Object[0]);
            List list = this.f45741e;
            synchronized (list) {
                list.add(runnable);
            }
            return;
        }
        this.f45739c.m48558a("Initiate binding to the service.", new Object[0]);
        List list2 = this.f45741e;
        synchronized (list2) {
            list2.add(runnable);
        }
        x44 x44Var = new x44(this, null);
        this.f45745i = x44Var;
        this.f45742f = true;
        if (this.f45738b.bindService(this.f45743g, x44Var, 65)) {
            return;
        }
        this.f45739c.m48558a("Failed to bind to the service.", new Object[0]);
        this.f45742f = false;
        List list3 = this.f45741e;
        synchronized (list3) {
            list3.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m48085f() {
        if (this.f45746j != null) {
            this.f45739c.m48558a("Unbind from service.", new Object[0]);
            Context context = this.f45738b;
            ServiceConnection serviceConnection = this.f45745i;
            serviceConnection.getClass();
            context.unbindService(serviceConnection);
            this.f45742f = false;
            this.f45746j = null;
            this.f45745i = null;
            List list = this.f45741e;
            synchronized (list) {
                list.clear();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m48086g(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e10) {
            this.f45739c.m48560c("error caused by ", e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ e54 m48088i() {
        return this.f45739c;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List m48089j() {
        return this.f45741e;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m48090k(boolean z10) {
        this.f45742f = false;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ IBinder.DeathRecipient m48091l() {
        return this.f45744h;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ IInterface m48092m() {
        return this.f45746j;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m48093n(IInterface iInterface) {
        this.f45746j = iInterface;
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void m48087h(final Runnable runnable) {
        ((Handler) this.f45737a.mo46013k()).post(new Runnable() { // from class: com.google.android.gms.internal.ads.b54
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f44289a.m48086g(runnable);
            }
        });
    }
}
