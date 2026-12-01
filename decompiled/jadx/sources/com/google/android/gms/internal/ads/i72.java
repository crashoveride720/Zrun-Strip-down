package com.google.android.gms.internal.ads;

import android.content.Context;
import p370he.C14268f0;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class i72 implements ai1, sn1, gg1, lf1 {

    /* JADX INFO: renamed from: a */
    public final Context f49773a;

    /* JADX INFO: renamed from: b */
    public final j22 f49774b;

    public i72(Context context, j22 j22Var) {
        this.f49773a = context;
        this.f49774b = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43696U5)).booleanValue()) {
            m50629c(this.f49773a);
        }
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43645R5)).booleanValue()) {
            m50629c(this.f49773a);
        }
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: a */
    public final void mo50627a(C14268f0 c14268f0) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43662S5)).booleanValue()) {
            m50629c(this.f49773a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m50628b(Context context) {
        C19070s.m92452r().m46828c(context, this.f49774b);
    }

    /* JADX INFO: renamed from: c */
    public final void m50629c(final Context context) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43611P5)).booleanValue()) {
            kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.h72
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49125a.m50628b(context);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43679T5)).booleanValue()) {
            m50629c(this.f49773a);
        }
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: s */
    public final void mo50630s(String str) {
    }
}
