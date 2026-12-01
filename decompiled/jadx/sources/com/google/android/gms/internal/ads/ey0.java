package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.umeng.ccg.C11902a;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ey0 {

    /* JADX INFO: renamed from: a */
    public final ux0 f47217a;

    /* JADX INFO: renamed from: b */
    public final j22 f47218b;

    public ey0(ux0 ux0Var, j22 j22Var) {
        this.f47217a = ux0Var;
        this.f47218b = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m48961a(final Context context, final VersionInfoParcel versionInfoParcel) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43757Xf)).booleanValue()) {
            Executor threadPoolExecutor = kq0.f51517a;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43791Zf)).booleanValue()) {
                dy0 dy0Var = new dy0(((Integer) C19327a0.m93451c().m58502d(b40.f43827bg)).intValue(), null);
                int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43809ag)).intValue();
                threadPoolExecutor = new ThreadPoolExecutor(iIntValue, iIntValue, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), dy0Var);
            }
            threadPoolExecutor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.by0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44795a.m48962b(context, versionInfoParcel);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m48962b(Context context, VersionInfoParcel versionInfoParcel) {
        long jMo89627a = C19070s.m92449o().mo89627a();
        C19070s.m92441g().m98852P(context, versionInfoParcel.afmaVersion);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43774Yf)).booleanValue()) {
            long jMo89627a2 = C19070s.m92449o().mo89627a() - jMo89627a;
            i22 i22VarM51083a = this.f47218b.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "webview_startup_l");
            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo89627a2).length());
            sb2.append(jMo89627a2);
            i22VarM51083a.m50570c("webview_startup_l", sb2.toString());
            i22VarM51083a.m50571d();
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43881eg)).booleanValue()) {
            kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ay0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f43102a.m48963c();
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m48963c() {
        this.f47217a.m56796b(new zx0(this, C19070s.m92449o().mo89627a()));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ j22 m48964d() {
        return this.f47218b;
    }
}
