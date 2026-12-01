package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import sd.C18458a;

/* JADX INFO: loaded from: classes4.dex */
public final class wx2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f59411a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f59412b;

    /* JADX INFO: renamed from: c */
    public final Executor f59413c;

    /* JADX INFO: renamed from: d */
    public final int f59414d;

    /* JADX INFO: renamed from: e */
    public final boolean f59415e;

    /* JADX INFO: renamed from: f */
    public final boolean f59416f;

    /* JADX INFO: renamed from: g */
    public final op0 f59417g;

    public wx2(op0 op0Var, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i10, boolean z10, boolean z11) {
        this.f59417g = op0Var;
        this.f59411a = context;
        this.f59412b = scheduledExecutorService;
        this.f59413c = executor;
        this.f59414d = i10;
        this.f59415e = z10;
        this.f59416f = z11;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ xx2 m57629a(C18458a.a aVar) {
        no3 no3Var = new no3();
        if (this.f59415e) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44048o4)).booleanValue()) {
                Context context = this.f59411a;
                so3 so3VarM55756i = so3.m55756i(context);
                Objects.requireNonNull(aVar);
                String strM89611a = aVar.m89611a();
                Objects.requireNonNull(strM89611a);
                no3Var = so3VarM55756i.m55758k(strM89611a, context.getPackageName(), ((Long) C19327a0.m93451c().m58502d(b40.f44138t4)).longValue(), this.f59416f);
            }
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44030n4)).booleanValue()) {
                try {
                    Context context2 = this.f59411a;
                    so3 so3VarM55756i2 = so3.m55756i(context2);
                    Objects.requireNonNull(aVar);
                    String strM89611a2 = aVar.m89611a();
                    Objects.requireNonNull(strM89611a2);
                    no3Var = so3VarM55756i2.m55758k(strM89611a2, context2.getPackageName(), ((Long) C19327a0.m93451c().m58502d(b40.f44138t4)).longValue(), this.f59416f);
                } catch (IOException | IllegalArgumentException e10) {
                    C19070s.m92446l().m57511l(e10, "AdIdInfoSignalSource.getPaidV1");
                    no3Var = new no3();
                }
            }
        }
        return new xx2(aVar, null, no3Var);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xx2 m57630b(Throwable th2) {
        C19466x.m93622a();
        ContentResolver contentResolver = this.f59411a.getContentResolver();
        return new xx2(null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new no3());
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        ze4 ze4VarM58686C = ze4.m58686C(this.f59417g.m53970a(this.f59411a, this.f59414d));
        x54 x54Var = new x54() { // from class: com.google.android.gms.internal.ads.vx2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f58800a.m57629a((C18458a.a) obj);
            }
        };
        Executor executor = this.f59413c;
        return (ze4) jf4.m51324g((ze4) jf4.m51326i((ze4) jf4.m51328k(ze4VarM58686C, x54Var, executor), ((Long) C19327a0.m93451c().m58502d(b40.f43607P1)).longValue(), TimeUnit.MILLISECONDS, this.f59412b), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.ux2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f58229a.m57630b((Throwable) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 40;
    }
}
