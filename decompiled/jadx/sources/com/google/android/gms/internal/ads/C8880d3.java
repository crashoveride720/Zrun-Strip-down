package com.google.android.gms.internal.ads;

import android.content.Context;
import com.zijun.baidu.location.BaiduLocationProvider;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.d3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8880d3 {

    /* JADX INFO: renamed from: a */
    public final Context f45688a;

    /* JADX INFO: renamed from: b */
    public final C9364q3 f45689b;

    /* JADX INFO: renamed from: c */
    public kc0 f45690c;

    /* JADX INFO: renamed from: d */
    public boolean f45691d;

    /* JADX INFO: renamed from: f */
    public boolean f45693f;

    /* JADX INFO: renamed from: g */
    public long f45694g = BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;

    /* JADX INFO: renamed from: h */
    public final C9401r3 f45695h = new C9401r3(1.0f);

    /* JADX INFO: renamed from: e */
    public zp1 f45692e = zp1.f61197a;

    public C8880d3(Context context, C9364q3 c9364q3) {
        this.f45688a = context.getApplicationContext();
        this.f45689b = c9364q3;
    }

    /* JADX INFO: renamed from: a */
    public final C8880d3 m48021a(boolean z10) {
        this.f45691d = true;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C8880d3 m48022b(zp1 zp1Var) {
        this.f45692e = zp1Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C8880d3 m48023c(long j10) {
        this.f45694g = j10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final C9214m3 m48024d() {
        g64.m49637h(!this.f45693f);
        if (this.f45690c == null) {
            this.f45690c = new C9139k3(false);
        }
        C9214m3 c9214m3 = new C9214m3(this, null);
        this.f45693f = true;
        return c9214m3;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context m48025e() {
        return this.f45688a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9364q3 m48026f() {
        return this.f45689b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ kc0 m48027g() {
        return this.f45690c;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean m48028h() {
        return this.f45691d;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ zp1 m48029i() {
        return this.f45692e;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long m48030j() {
        return this.f45694g;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C9401r3 m48031k() {
        return this.f45695h;
    }
}
