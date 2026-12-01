package com.google.android.gms.internal.ads;

import ae.C0195o;
import ae.C0201u;
import ae.EnumC0200t;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import ie.C14615c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p680vd.C19327a0;
import p781zd.C21145d;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public class t22 {

    /* JADX INFO: renamed from: a */
    public final Map f56754a;

    /* JADX INFO: renamed from: b */
    public final Context f56755b;

    /* JADX INFO: renamed from: c */
    public final Executor f56756c;

    /* JADX INFO: renamed from: d */
    public final C0201u f56757d;

    /* JADX INFO: renamed from: e */
    public final boolean f56758e;

    /* JADX INFO: renamed from: f */
    public final C14615c f56759f;

    /* JADX INFO: renamed from: g */
    public final boolean f56760g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f56761h;

    /* JADX INFO: renamed from: i */
    public final AtomicReference f56762i;

    public t22(Executor executor, C0201u c0201u, C14615c c14615c, Context context) {
        this.f56754a = new HashMap();
        this.f56761h = new AtomicBoolean();
        this.f56762i = new AtomicReference(new Bundle());
        this.f56756c = executor;
        this.f56757d = c0201u;
        this.f56758e = ((Boolean) C19327a0.m93451c().m58502d(b40.f43625Q2)).booleanValue();
        this.f56759f = c14615c;
        this.f56760g = ((Boolean) C19327a0.m93451c().m58502d(b40.f43927h8)).booleanValue();
        this.f56755b = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m55948a(Map map) {
        if (map == null || map.isEmpty()) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Empty or null paramMap.");
            return;
        }
        if (!this.f56761h.getAndSet(true)) {
            final String str = (String) C19327a0.m93451c().m58502d(b40.f44056oc);
            this.f56762i.set(C21145d.m98795c(this.f56755b, str, new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.ads.r22
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                    this.f55313a.m55954g(str, sharedPreferences, str2);
                }
            }));
        }
        Bundle bundle = (Bundle) this.f56762i.get();
        for (String str2 : bundle.keySet()) {
            map.put(str2, String.valueOf(bundle.get(str2)));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m55949b(Map map) {
        if (map.isEmpty()) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Empty paramMap.");
            return;
        }
        m55948a(map);
        final String strM76128a = this.f56759f.m76128a(map);
        C21183m1.m98902k(strM76128a);
        boolean z10 = Boolean.parseBoolean((String) map.get("scar"));
        if (this.f56758e) {
            if (!z10 || this.f56760g) {
                this.f56756c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.s22
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f56179a.f56757d.m919b(strM76128a, null);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m55950c(Map map) {
        return this.f56759f.m76128a(map);
    }

    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap m55951d() {
        return new ConcurrentHashMap(this.f56754a);
    }

    /* JADX INFO: renamed from: e */
    public final EnumC0200t m55952e(Map map) {
        if (map.isEmpty()) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Empty paramMap.");
            return EnumC0200t.SUCCESS;
        }
        String strM76128a = this.f56759f.m76128a(map);
        C21183m1.m98902k(strM76128a);
        return this.f56757d.m919b(strM76128a, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m55953f(Map map) {
        if (map.isEmpty()) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Empty paramMap.");
            return;
        }
        m55948a(map);
        final String strM76128a = this.f56759f.m76128a(map);
        C21183m1.m98902k(strM76128a);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44023mf)).booleanValue() || this.f56758e) {
            this.f56756c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.q22
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f54762a.f56757d.m919b(strM76128a, null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m55954g(String str, SharedPreferences sharedPreferences, String str2) {
        this.f56762i.set(C21145d.m98794b(this.f56755b, str));
    }
}
