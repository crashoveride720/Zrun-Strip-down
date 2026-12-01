package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p657ud.C19070s;
import p680vd.C19327a0;
import p695w5.C19665f;
import p695w5.C19666g;

/* JADX INFO: loaded from: classes4.dex */
public final class iy0 {

    /* JADX INFO: renamed from: a */
    public String f50132a;

    /* JADX INFO: renamed from: b */
    public sc5 f50133b;

    /* JADX INFO: renamed from: c */
    public ng5 f50134c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f50135d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f50136e = new AtomicBoolean(false);

    public iy0(ux0 ux0Var, ScheduledExecutorService scheduledExecutorService) {
        this.f50135d = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m50971a() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44144ta)).booleanValue() && !this.f50136e.getAndSet(true)) {
            m50975e();
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m50972b() {
        ng5 ng5Var = this.f50134c;
        if (ng5Var != null) {
            return Base64.encodeToString(ng5Var.m51687e(), 10);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final String m50973c() {
        return this.f50132a;
    }

    /* JADX INFO: renamed from: d */
    public final sc5 m50974d() {
        return this.f50133b;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final void m50975e() {
        try {
            String strM94091g = C19666g.m94096a("GET_VARIATIONS_HEADER") ? C19665f.m94091g() : null;
            if (strM94091g != null && !strM94091g.isEmpty()) {
                this.f50132a = strM94091g;
                byte[] bArrDecode = Base64.decode(strM94091g, 10);
                this.f50133b = sc5.m55618f0(bArrDecode, t85.m56048c());
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44198wa)).booleanValue()) {
                    this.f50134c = ng5.m53470f0(bArrDecode, t85.m56048c());
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44162ua)).booleanValue()) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44144ta)).booleanValue()) {
                        this.f50135d.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.hy0
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f49534a.m50975e();
                            }
                        }, ((Integer) C19327a0.m93451c().m58502d(b40.f44180va)).intValue(), TimeUnit.MINUTES);
                    }
                }
            }
        } catch (ca5 e10) {
            e = e10;
            C19070s.m92446l().m57512m(e, "ChromeVariations");
        } catch (IllegalArgumentException e11) {
            e = e11;
            C19070s.m92446l().m57512m(e, "ChromeVariations");
        }
    }
}
