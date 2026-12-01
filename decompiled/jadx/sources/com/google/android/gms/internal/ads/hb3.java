package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p370he.C14272g1;
import p515od.EnumC16748c;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class hb3 implements Runnable {

    /* JADX INFO: renamed from: b */
    public final kb3 f49197b;

    /* JADX INFO: renamed from: c */
    public String f49198c;

    /* JADX INFO: renamed from: e */
    public String f49200e;

    /* JADX INFO: renamed from: f */
    public k53 f49201f;

    /* JADX INFO: renamed from: g */
    public zze f49202g;

    /* JADX INFO: renamed from: h */
    public Future f49203h;

    /* JADX INFO: renamed from: a */
    public final List f49196a = new ArrayList();

    /* JADX INFO: renamed from: i */
    public int f49204i = 2;

    /* JADX INFO: renamed from: d */
    public mb3 f49199d = mb3.SCAR_REQUEST_TYPE_UNSPECIFIED;

    public hb3(kb3 kb3Var) {
        this.f49197b = kb3Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized hb3 m50289a(xa3 xa3Var) {
        try {
            if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
                List list = this.f49196a;
                xa3Var.zzc();
                list.add(xa3Var);
                Future future = this.f49203h;
                if (future != null) {
                    future.cancel(false);
                }
                this.f49203h = kq0.f51520d.schedule(this, ((Integer) C19327a0.m93451c().m58502d(b40.f44072pa)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized hb3 m50290b(ArrayList arrayList) {
        try {
            if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
                if (arrayList.contains("banner") || arrayList.contains(EnumC16748c.BANNER.name())) {
                    this.f49204i = 3;
                } else if (arrayList.contains("interstitial") || arrayList.contains(EnumC16748c.INTERSTITIAL.name())) {
                    this.f49204i = 4;
                } else if (arrayList.contains("native") || arrayList.contains(EnumC16748c.NATIVE.name())) {
                    this.f49204i = 8;
                } else if (arrayList.contains("rewarded") || arrayList.contains(EnumC16748c.REWARDED.name())) {
                    this.f49204i = 5;
                } else if (arrayList.contains("app_open_ad")) {
                    this.f49204i = 7;
                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains(EnumC16748c.REWARDED_INTERSTITIAL.name())) {
                    this.f49204i = 6;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized hb3 m50291c(String str) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue() && gb3.m49672a(str)) {
            this.f49198c = str;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized hb3 m50292d(Bundle bundle) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            this.f49199d = C14272g1.m74999d(bundle);
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized hb3 m50293e(k53 k53Var) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            this.f49201f = k53Var;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized hb3 m50294f(zze zzeVar) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            this.f49202g = zzeVar;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized hb3 m50295g(String str) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            this.f49200e = str;
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m50296h() {
        try {
            if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
                Future future = this.f49203h;
                if (future != null) {
                    future.cancel(false);
                }
                List<xa3> list = this.f49196a;
                for (xa3 xa3Var : list) {
                    int i10 = this.f49204i;
                    if (i10 != 2) {
                        xa3Var.mo48173h(i10);
                    }
                    if (!TextUtils.isEmpty(this.f49198c)) {
                        xa3Var.mo48176s(this.f49198c);
                    }
                    if (!TextUtils.isEmpty(this.f49200e) && !xa3Var.mo48165K0()) {
                        xa3Var.mo48164K(this.f49200e);
                    }
                    k53 k53Var = this.f49201f;
                    if (k53Var != null) {
                        xa3Var.mo48172g(k53Var);
                    } else {
                        zze zzeVar = this.f49202g;
                        if (zzeVar != null) {
                            xa3Var.mo48170c(zzeVar);
                        }
                    }
                    xa3Var.mo48171e(this.f49199d);
                    this.f49197b.m51761b(xa3Var.mo48167M0());
                }
                list.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized hb3 m50297i(int i10) {
        if (((Boolean) x50.f59552c.m53280e()).booleanValue()) {
            this.f49204i = i10;
        }
        return this;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        m50296h();
    }
}
