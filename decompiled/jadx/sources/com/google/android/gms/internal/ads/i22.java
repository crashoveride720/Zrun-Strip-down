package com.google.android.gms.internal.ads;

import ae.EnumC0200t;
import android.text.TextUtils;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class i22 {

    /* JADX INFO: renamed from: a */
    public final Map f49725a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ j22 f49726b;

    public i22(j22 j22Var) {
        Objects.requireNonNull(j22Var);
        this.f49726b = j22Var;
        this.f49725a = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final i22 m50568a(c53 c53Var) {
        m50570c("gqi", c53Var.f45117b);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final i22 m50569b(z43 z43Var) {
        m50570c("aai", z43Var.f60785w);
        m50570c("request_id", z43Var.f60768n0);
        m50570c("ad_format", z43.m58511a(z43Var.f60743b));
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final i22 m50570c(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f49725a.put(str, str2);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final void m50571d() {
        this.f49726b.m51086d().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.h22
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f49069a.m50575h();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final EnumC0200t m50572e() {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44060og)).booleanValue()) {
            m50571d();
            return EnumC0200t.SUCCESS;
        }
        j22 j22Var = this.f49726b;
        return j22Var.m51085c().m55952e(this.f49725a);
    }

    /* JADX INFO: renamed from: f */
    public final void m50573f() {
        this.f49726b.m51086d().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.g22
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48094a.m50576i();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final String m50574g() {
        return this.f49726b.m51085c().m55950c(this.f49725a);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m50575h() {
        this.f49726b.m51085c().m55949b(this.f49725a);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m50576i() {
        this.f49726b.m51085c().m55953f(this.f49725a);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ i22 m50577j() {
        this.f49725a.putAll(this.f49726b.m51087e());
        return this;
    }
}
