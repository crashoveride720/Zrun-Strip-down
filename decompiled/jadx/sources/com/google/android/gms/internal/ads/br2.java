package com.google.android.gms.internal.ads;

import com.baidu.nplatform.comapi.MapItem;
import com.umeng.ccg.C11902a;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class br2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f44656a = new AtomicReference();

    /* JADX INFO: renamed from: b */
    public final AtomicReference f44657b = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: c */
    public final InterfaceC18466e f44658c;

    /* JADX INFO: renamed from: d */
    public final Executor f44659d;

    /* JADX INFO: renamed from: e */
    public final ww2 f44660e;

    /* JADX INFO: renamed from: f */
    public final long f44661f;

    /* JADX INFO: renamed from: g */
    public final j22 f44662g;

    public br2(ww2 ww2Var, long j10, InterfaceC18466e interfaceC18466e, Executor executor, j22 j22Var) {
        this.f44658c = interfaceC18466e;
        this.f44660e = ww2Var;
        this.f44661f = j10;
        this.f44659d = executor;
        this.f44662g = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m47226a() {
        this.f44659d.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zq2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f61234a.m47227b();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m47227b() {
        this.f44656a.set(new yq2(this.f44660e.mo46735k(), this.f44661f, this.f44658c));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        yq2 yq2Var;
        yq2 yq2Var2;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43483Hd)).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43466Gd)).booleanValue() && !((Boolean) this.f44657b.getAndSet(Boolean.TRUE)).booleanValue()) {
                ScheduledExecutorService scheduledExecutorService = kq0.f51520d;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.ar2
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f42937a.m47226a();
                    }
                };
                long j10 = this.f44661f;
                scheduledExecutorService.scheduleWithFixedDelay(runnable, j10, j10, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    AtomicReference atomicReference = this.f44656a;
                    yq2Var = (yq2) atomicReference.get();
                    if (yq2Var == null) {
                        yq2 yq2Var3 = new yq2(this.f44660e.mo46735k(), this.f44661f, this.f44658c);
                        atomicReference.set(yq2Var3);
                        return yq2Var3.f60460a;
                    }
                    if (!((Boolean) this.f44657b.get()).booleanValue() && yq2Var.m58346a()) {
                        InterfaceFutureC16850n interfaceFutureC16850n = yq2Var.f60460a;
                        ww2 ww2Var = this.f44660e;
                        yq2Var2 = new yq2(ww2Var.mo46735k(), this.f44661f, this.f44658c);
                        this.f44656a.set(yq2Var2);
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43500Id)).booleanValue()) {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43517Jd)).booleanValue()) {
                                i22 i22VarM51083a = this.f44662g.m51083a();
                                i22VarM51083a.m50570c(C11902a.f67838w, "scs");
                                i22VarM51083a.m50570c(MapItem.KEY_ITEM_SID, String.valueOf(ww2Var.mo46736p()));
                                i22VarM51083a.m50571d();
                            }
                            return interfaceFutureC16850n;
                        }
                        yq2Var = yq2Var2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            AtomicReference atomicReference2 = this.f44656a;
            yq2Var = (yq2) atomicReference2.get();
            if (yq2Var == null || yq2Var.m58346a()) {
                ww2 ww2Var2 = this.f44660e;
                yq2Var2 = new yq2(ww2Var2.mo46735k(), this.f44661f, this.f44658c);
                atomicReference2.set(yq2Var2);
                yq2Var = yq2Var2;
            }
        }
        return yq2Var.f60460a;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return this.f44660e.mo46736p();
    }
}
