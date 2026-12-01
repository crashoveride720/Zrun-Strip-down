package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import java.util.concurrent.Future;
import p657ud.C19070s;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9246mz {

    /* JADX INFO: renamed from: a */
    public C8874cz f52930a;

    /* JADX INFO: renamed from: b */
    public boolean f52931b;

    /* JADX INFO: renamed from: c */
    public final Context f52932c;

    /* JADX INFO: renamed from: d */
    public final Object f52933d = new Object();

    public C9246mz(Context context) {
        this.f52932c = context;
    }

    /* JADX INFO: renamed from: a */
    public final Future m53198a(zzbic zzbicVar) {
        C9024gz c9024gz = new C9024gz(this);
        C9171kz c9171kz = new C9171kz(this, zzbicVar, c9024gz);
        C9209lz c9209lz = new C9209lz(this, c9024gz);
        synchronized (this.f52933d) {
            C8874cz c8874cz = new C8874cz(this.f52932c, C19070s.m92457w().m98966a(), c9171kz, c9209lz);
            this.f52930a = c8874cz;
            c8874cz.m45729l();
        }
        return c9024gz;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m53199b() {
        synchronized (this.f52933d) {
            try {
                C8874cz c8874cz = this.f52930a;
                if (c8874cz == null) {
                    return;
                }
                c8874cz.disconnect();
                this.f52930a = null;
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8874cz m53200c() {
        return this.f52930a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m53201d() {
        return this.f52931b;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m53202e(boolean z10) {
        this.f52931b = true;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object m53203f() {
        return this.f52933d;
    }
}
