package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class x42 {

    /* JADX INFO: renamed from: f */
    public final Context f59528f;

    /* JADX INFO: renamed from: g */
    public final WeakReference f59529g;

    /* JADX INFO: renamed from: h */
    public final xz1 f59530h;

    /* JADX INFO: renamed from: i */
    public final Executor f59531i;

    /* JADX INFO: renamed from: j */
    public final Executor f59532j;

    /* JADX INFO: renamed from: k */
    public final ScheduledExecutorService f59533k;

    /* JADX INFO: renamed from: l */
    public final v22 f59534l;

    /* JADX INFO: renamed from: m */
    public final VersionInfoParcel f59535m;

    /* JADX INFO: renamed from: o */
    public final em1 f59537o;

    /* JADX INFO: renamed from: p */
    public final kb3 f59538p;

    /* JADX INFO: renamed from: a */
    public boolean f59523a = false;

    /* JADX INFO: renamed from: b */
    public boolean f59524b = false;

    /* JADX INFO: renamed from: c */
    public boolean f59525c = false;

    /* JADX INFO: renamed from: e */
    public final qq0 f59527e = new qq0();

    /* JADX INFO: renamed from: n */
    public final Map f59536n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: q */
    public boolean f59539q = true;

    /* JADX INFO: renamed from: d */
    public final long f59526d = C19070s.m92449o().mo89627a();

    public x42(Executor executor, Context context, WeakReference weakReference, Executor executor2, xz1 xz1Var, ScheduledExecutorService scheduledExecutorService, v22 v22Var, VersionInfoParcel versionInfoParcel, em1 em1Var, kb3 kb3Var) {
        this.f59530h = xz1Var;
        this.f59528f = context;
        this.f59529g = weakReference;
        this.f59531i = executor2;
        this.f59533k = scheduledExecutorService;
        this.f59532j = executor;
        this.f59534l = v22Var;
        this.f59535m = versionInfoParcel;
        this.f59537o = em1Var;
        this.f59538p = kb3Var;
        m57711m("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m57699a() {
        this.f59539q = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m57700b(final ed0 ed0Var) {
        this.f59527e.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.w42
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    ed0Var.mo46918A4(this.f58900a.m57702d());
                } catch (RemoteException e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("", e10);
                }
            }
        }, this.f59532j);
    }

    /* JADX INFO: renamed from: c */
    public final void m57701c() {
        if (!((Boolean) k60.f51179a.m53280e()).booleanValue()) {
            if (this.f59535m.clientJarVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f43455G2)).intValue() && this.f59539q) {
                if (this.f59523a) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.f59523a) {
                            return;
                        }
                        this.f59534l.m56827e();
                        this.f59537o.mo48772i();
                        qq0 qq0Var = this.f59527e;
                        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.o42
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f53662a.m57704f();
                            }
                        };
                        Executor executor = this.f59531i;
                        qq0Var.mo245e(runnable, executor);
                        this.f59523a = true;
                        InterfaceFutureC16850n interfaceFutureC16850nM57719u = m57719u();
                        this.f59533k.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.r42
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f55349a.m57706h();
                            }
                        }, ((Long) C19327a0.m93451c().m58502d(b40.f43489I2)).longValue(), TimeUnit.SECONDS);
                        jf4.m51336s(interfaceFutureC16850nM57719u, new m42(this), executor);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        if (this.f59523a) {
            return;
        }
        m57711m("com.google.android.gms.ads.MobileAds", true, "", 0);
        this.f59527e.m54791c(Boolean.FALSE);
        this.f59523a = true;
        this.f59524b = true;
    }

    /* JADX INFO: renamed from: d */
    public final List m57702d() {
        ArrayList arrayList = new ArrayList();
        Map map = this.f59536n;
        for (String str : map.keySet()) {
            zzbst zzbstVar = (zzbst) map.get(str);
            arrayList.add(new zzbst(str, zzbstVar.zzb, zzbstVar.zzc, zzbstVar.zzd));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m57703e() {
        return this.f59524b;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m57704f() {
        this.f59534l.m56828f();
        this.f59537o.mo48768G0();
        this.f59524b = true;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m57705g(final qq0 qq0Var) {
        this.f59531i.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.v42
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                String strM55209d = C19070s.m92446l().m57519t().mo98911L0().m55209d();
                boolean zIsEmpty = TextUtils.isEmpty(strM55209d);
                qq0 qq0Var2 = qq0Var;
                if (zIsEmpty) {
                    qq0Var2.m54792d(new Exception());
                } else {
                    qq0Var2.m54791c(strM55209d);
                }
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m57706h() {
        synchronized (this) {
            try {
                if (this.f59525c) {
                    return;
                }
                m57711m("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (C19070s.m92449o().mo89627a() - this.f59526d));
                this.f59534l.m56825c("com.google.android.gms.ads.MobileAds", "timeout");
                this.f59537o.mo48770a("com.google.android.gms.ads.MobileAds", "timeout");
                this.f59527e.m54792d(new Exception());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m57707i(Object obj, qq0 qq0Var, String str, long j10, xa3 xa3Var) {
        synchronized (obj) {
            try {
                if (!qq0Var.isDone()) {
                    m57711m(str, false, "Timeout.", (int) (C19070s.m92449o().mo89627a() - j10));
                    this.f59534l.m56825c(str, "timeout");
                    this.f59537o.mo48770a(str, "timeout");
                    kb3 kb3Var = this.f59538p;
                    xa3Var.mo48166L("Timeout");
                    xa3Var.mo48168a(false);
                    kb3Var.m51761b(xa3Var.mo48167M0());
                    qq0Var.m54791c(Boolean.FALSE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object m57708j(xa3 xa3Var) {
        this.f59527e.m54791c(Boolean.TRUE);
        xa3Var.mo48168a(true);
        this.f59538p.m51761b(xa3Var.mo48167M0());
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m57709k(String str, ad0 ad0Var, s63 s63Var, List list) {
        try {
            try {
                if (Objects.equals(str, "com.google.ads.mediation.admob.AdMobAdapter")) {
                    ad0Var.mo46196i();
                    return;
                }
                Context context = (Context) this.f59529g.get();
                if (context == null) {
                    context = this.f59528f;
                }
                s63Var.m55526a(context, ad0Var, list);
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("", e10);
            }
        } catch (RemoteException e11) {
            throw new e74(e11);
        } catch (a63 unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 74);
            sb2.append("Failed to initialize adapter. ");
            sb2.append(str);
            sb2.append(" does not implement the initialize() method.");
            ad0Var.mo46197n(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m57710l(String str) {
        final x42 x42Var = this;
        Context context = x42Var.f59528f;
        int i10 = 5;
        final xa3 xa3VarM57782f = xa3.m57782f(context, 5);
        xa3VarM57782f.mo48174k();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                final String next = itKeys.next();
                final xa3 xa3VarM57782f2 = xa3.m57782f(context, i10);
                xa3VarM57782f2.mo48174k();
                xa3VarM57782f2.mo48164K(next);
                final Object obj = new Object();
                final qq0 qq0Var = new qq0();
                InterfaceFutureC16850n interfaceFutureC16850nM51326i = jf4.m51326i(qq0Var, ((Long) C19327a0.m93451c().m58502d(b40.f43472H2)).longValue(), TimeUnit.SECONDS, x42Var.f59533k);
                x42Var.f59534l.m56823a(next);
                x42Var.f59537o.mo48771h(next);
                final long jMo89627a = C19070s.m92449o().mo89627a();
                interfaceFutureC16850nM51326i.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.s42
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f56202a.m57707i(obj, qq0Var, next, jMo89627a, xa3VarM57782f2);
                    }
                }, x42Var.f59531i);
                arrayList.add(interfaceFutureC16850nM51326i);
                try {
                    try {
                        final n42 n42Var = new n42(this, obj, next, jMo89627a, xa3VarM57782f2, qq0Var);
                        x42Var = this;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        final ArrayList arrayList2 = new ArrayList();
                        if (jSONObjectOptJSONObject != null) {
                            try {
                                JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                                int i11 = 0;
                                while (i11 < jSONArray.length()) {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                                    String strOptString = jSONObject2.optString("format", "");
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                                    Bundle bundle = new Bundle();
                                    if (jSONObjectOptJSONObject2 != null) {
                                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                        while (itKeys2.hasNext()) {
                                            String next2 = itKeys2.next();
                                            bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                            jSONArray = jSONArray;
                                        }
                                    }
                                    JSONArray jSONArray2 = jSONArray;
                                    arrayList2.add(new zzbtd(strOptString, bundle));
                                    i11++;
                                    jSONArray = jSONArray2;
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        x42Var.m57711m(next, false, "", 0);
                        try {
                            final s63 s63VarM58021a = x42Var.f59530h.m58021a(next, new JSONObject());
                            x42Var.f59532j.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.u42
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.f57767a.m57709k(next, n42Var, s63VarM58021a, arrayList2);
                                }
                            });
                        } catch (a63 e10) {
                            try {
                                String string = "Failed to create Adapter.";
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43862df)).booleanValue()) {
                                    String message = e10.getMessage();
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 26);
                                    sb2.append("Failed to create Adapter.");
                                    sb2.append(" ");
                                    sb2.append(message);
                                    string = sb2.toString();
                                }
                                n42Var.mo46197n(string);
                            } catch (RemoteException e11) {
                                int i12 = C21183m1.f102850b;
                                C0195o.m905d("", e11);
                            }
                        }
                        i10 = 5;
                    } catch (JSONException e12) {
                        e = e12;
                        x42Var = this;
                        C21183m1.m98903l("Malformed CLD response", e);
                        x42Var.f59537o.mo48769S("MalformedJson");
                        x42Var.f59534l.m56826d("MalformedJson");
                        x42Var.f59527e.m54792d(e);
                        C19070s.m92446l().m57511l(e, "AdapterInitializer.updateAdapterStatus");
                        kb3 kb3Var = x42Var.f59538p;
                        xa3VarM57782f.mo48169b(e);
                        xa3VarM57782f.mo48168a(false);
                        kb3Var.m51761b(xa3VarM57782f.mo48167M0());
                    }
                } catch (JSONException e13) {
                    e = e13;
                    x42Var = this;
                }
            }
            jf4.m51331n(arrayList).m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.t42
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    this.f56786a.m57708j(xa3VarM57782f);
                    return null;
                }
            }, x42Var.f59531i);
        } catch (JSONException e14) {
            e = e14;
            C21183m1.m98903l("Malformed CLD response", e);
            x42Var.f59537o.mo48769S("MalformedJson");
            x42Var.f59534l.m56826d("MalformedJson");
            x42Var.f59527e.m54792d(e);
            C19070s.m92446l().m57511l(e, "AdapterInitializer.updateAdapterStatus");
            kb3 kb3Var2 = x42Var.f59538p;
            xa3VarM57782f.mo48169b(e);
            xa3VarM57782f.mo48168a(false);
            kb3Var2.m51761b(xa3VarM57782f.mo48167M0());
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m57712n(boolean z10) {
        this.f59525c = true;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long m57713o() {
        return this.f59526d;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ qq0 m57714p() {
        return this.f59527e;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Executor m57715q() {
        return this.f59531i;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ v22 m57716r() {
        return this.f59534l;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ em1 m57717s() {
        return this.f59537o;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ kb3 m57718t() {
        return this.f59538p;
    }

    /* JADX INFO: renamed from: u */
    public final synchronized InterfaceFutureC16850n m57719u() {
        String strM55209d = C19070s.m92446l().m57519t().mo98911L0().m55209d();
        if (!TextUtils.isEmpty(strM55209d)) {
            return jf4.m51318a(strM55209d);
        }
        final qq0 qq0Var = new qq0();
        C19070s.m92446l().m57519t().mo98905A(new Runnable() { // from class: com.google.android.gms.internal.ads.q42
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f54799a.m57705g(qq0Var);
            }
        });
        return qq0Var;
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final void m57711m(String str, boolean z10, String str2, int i10) {
        this.f59536n.put(str, new zzbst(str, z10, i10, str2));
    }
}
