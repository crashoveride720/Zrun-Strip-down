package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import com.umeng.ccg.C11902a;
import java.util.concurrent.atomic.AtomicBoolean;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class fq0 {

    /* JADX INFO: renamed from: a */
    public tf4 f47683a;

    /* JADX INFO: renamed from: b */
    public j22 f47684b;

    /* JADX INFO: renamed from: c */
    public Context f47685c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f47686d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f47687e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public long f47688f = -1;

    /* JADX INFO: renamed from: g */
    public long f47689g = -1;

    /* JADX INFO: renamed from: a */
    public final void m49414a(tf4 tf4Var, j22 j22Var, Context context) {
        if (this.f47686d.getAndSet(true)) {
            return;
        }
        this.f47683a = tf4Var;
        this.f47684b = j22Var;
        this.f47688f = ((Long) C19327a0.m93451c().m58502d(b40.f43655Rf)).longValue();
        this.f47689g = ((Long) C19327a0.m93451c().m58502d(b40.f43672Sf)).longValue();
        this.f47685c = context;
    }

    /* JADX INFO: renamed from: b */
    public final void m49415b() {
        tf4 tf4Var;
        if (!this.f47686d.get() || this.f47688f < 0 || this.f47689g < 0 || !this.f47687e.compareAndSet(false, true) || (tf4Var = this.f47683a) == null) {
            return;
        }
        tf4Var.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.dq0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f46103a.m49416c();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m49416c() {
        j22 j22Var;
        ActivityManager.MemoryInfo memoryInfoM859p;
        while (this.f47687e.get()) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.cq0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    atomicBoolean.getAndSet(true);
                }
            });
            try {
                Thread.sleep(this.f47688f);
                if (!atomicBoolean.get()) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43689Tf)).booleanValue() && (j22Var = this.f47684b) != null) {
                        i22 i22VarM51083a = j22Var.m51083a();
                        i22VarM51083a.m50570c(C11902a.f67838w, "panr");
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44186vg)).booleanValue() && (memoryInfoM859p = C0186f.m859p(this.f47685c)) != null) {
                            i22VarM51083a.m50570c("mem_avl", String.valueOf(memoryInfoM859p.availMem));
                            i22VarM51083a.m50570c("mem_tt", String.valueOf(memoryInfoM859p.totalMem));
                            i22VarM51083a.m50570c("low_m", true != memoryInfoM859p.lowMemory ? "0" : "1");
                        }
                        i22VarM51083a.m50573f();
                    }
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43706Uf)).booleanValue()) {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        eq0 eq0Var = new eq0("Potential ANR detected");
                        eq0Var.setStackTrace(stackTrace);
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43723Vf)).booleanValue()) {
                            al0.m46325e(this.f47685c).mo46330a(eq0Var, "AnrWatchdog", ((Integer) C19327a0.m93451c().m58502d(b40.f43740Wf)).intValue() / 100.0f);
                        } else {
                            C19070s.m92446l().m57511l(eq0Var, "AnrWatchdog");
                        }
                    }
                }
                do {
                    try {
                        Thread.sleep(this.f47689g);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                } while (!atomicBoolean.get());
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
