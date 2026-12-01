package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p370he.C14272g1;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class dw2 implements ww2 {

    /* JADX INFO: renamed from: j */
    public static final ew2 f46238j = new ew2(new JSONArray().toString(), new Bundle(), "");

    /* JADX INFO: renamed from: a */
    public final tf4 f46239a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f46240b;

    /* JADX INFO: renamed from: c */
    public final ol2 f46241c;

    /* JADX INFO: renamed from: d */
    public final Context f46242d;

    /* JADX INFO: renamed from: e */
    public final t53 f46243e;

    /* JADX INFO: renamed from: f */
    public final jl2 f46244f;

    /* JADX INFO: renamed from: g */
    public final xz1 f46245g;

    /* JADX INFO: renamed from: h */
    public final z42 f46246h;

    /* JADX INFO: renamed from: i */
    public final String f46247i;

    public dw2(tf4 tf4Var, ScheduledExecutorService scheduledExecutorService, String str, ol2 ol2Var, Context context, t53 t53Var, jl2 jl2Var, xz1 xz1Var, z42 z42Var) {
        this.f46239a = tf4Var;
        this.f46240b = scheduledExecutorService;
        this.f46247i = str;
        this.f46241c = ol2Var;
        this.f46242d = context;
        this.f46243e = t53Var;
        this.f46244f = jl2Var;
        this.f46245g = xz1Var;
        this.f46246h = z42Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC16850n m48406a() {
        final String str;
        dw2 dw2Var;
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43533Kc)).booleanValue();
        t53 t53Var = this.f46243e;
        String lowerCase = zBooleanValue ? t53Var.f56830g.toLowerCase(Locale.ROOT) : t53Var.f56830g;
        final Bundle bundleM58510b = ((Boolean) C19327a0.m93451c().m58502d(b40.f44190w2)).booleanValue() ? this.f46246h.m58510b() : new Bundle();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44121s5)).booleanValue()) {
            int iM55216k = C19070s.m92446l().m57519t().mo98911L0().m55216k();
            str = iM55216k != 1 ? iM55216k != 2 ? "EMPTY" : "INVALID" : "VALID";
        } else {
            str = "";
        }
        final ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = this.f46243e.f56846w;
        if (jSONArray != null) {
            HashMap map = new HashMap();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rtb_adapters");
                    String string = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? "" : jSONArrayOptJSONArray.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        Bundle bundle = new Bundle();
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                bundle.putString(next, jSONObjectOptJSONObject.optString(next, ""));
                            }
                        }
                        map.put(string, new sl2(string, true, true, false, bundle));
                    }
                } catch (JSONException e10) {
                    C19070s.m92446l().m57511l(new JSONException("Malformed RTB adapter config."), "RecursiveRtbAdapterMap.parseAdapters");
                    C21183m1.m98903l("Malformed RTB adapter config.", e10);
                }
            }
            m48409d(arrayList, map);
            dw2Var = this;
        } else {
            boolean zBooleanValue2 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43438F2)).booleanValue();
            ol2 ol2Var = this.f46241c;
            if (zBooleanValue2) {
                dw2Var = this;
                m48409d(arrayList, ol2Var.m53918d(dw2Var.f46247i, lowerCase));
            } else {
                for (Map.Entry entry : ol2Var.m53917c(this.f46247i, lowerCase).entrySet()) {
                    String str2 = (String) entry.getKey();
                    arrayList.add(m48411f(str2, (List) entry.getValue(), m48410e(str2), true, true));
                }
                dw2Var = this;
                m48409d(arrayList, ol2Var.m53916b());
            }
        }
        return jf4.m51333p(arrayList).m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.wv2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                ew2 ew2Var = dw2.f46238j;
                JSONArray jSONArray2 = new JSONArray();
                for (InterfaceFutureC16850n interfaceFutureC16850n : arrayList) {
                    if (((JSONObject) interfaceFutureC16850n.get()) != null) {
                        jSONArray2.put(interfaceFutureC16850n.get());
                    }
                }
                String str3 = str;
                Bundle bundle2 = bundleM58510b;
                if (jSONArray2.length() != 0) {
                    return new ew2(jSONArray2.toString(), bundle2, str3);
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44121s5)).booleanValue()) {
                    return new ew2(new JSONArray().toString(), bundle2, str3);
                }
                return null;
            }
        }, dw2Var.f46239a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC16850n m48407b(String str, final List list, final Bundle bundle, boolean z10, boolean z11) throws RemoteException {
        final ji0 ji0Var;
        ji0 ji0VarM58022b;
        final qq0 qq0Var = new qq0();
        if (z11) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44208x2)).booleanValue()) {
                try {
                    ji0VarM58022b = this.f46245g.m58022b(str);
                } catch (RemoteException e10) {
                    C21183m1.m98903l("Couldn't create RTB adapter : ", e10);
                    ji0Var = null;
                }
            } else {
                jl2 jl2Var = this.f46244f;
                jl2Var.m51390a(str);
                ji0VarM58022b = jl2Var.m51391b(str);
            }
            ji0Var = ji0VarM58022b;
        } else {
            ji0VarM58022b = this.f46245g.m58022b(str);
            ji0Var = ji0VarM58022b;
        }
        if (ji0Var == null) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44028n2)).booleanValue()) {
                throw null;
            }
            rl2.m55146a6(str, qq0Var);
            return qq0Var;
        }
        final rl2 rl2Var = new rl2(str, ji0Var, qq0Var, C19070s.m92449o().mo89627a());
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44118s2)).booleanValue()) {
            this.f46240b.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.cw2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    rl2Var.m55149p();
                }
            }, ((Long) C19327a0.m93451c().m58502d(b40.f43992l2)).longValue(), TimeUnit.MILLISECONDS);
        }
        if (!z10) {
            rl2Var.m55148k();
            return qq0Var;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44244z2)).booleanValue()) {
            this.f46239a.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zv2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f61312a.m48408c(ji0Var, bundle, list, rl2Var, qq0Var);
                }
            });
            return qq0Var;
        }
        m48412g(ji0Var, bundle, list, rl2Var);
        return qq0Var;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m48408c(ji0 ji0Var, Bundle bundle, List list, rl2 rl2Var, qq0 qq0Var) {
        try {
            m48412g(ji0Var, bundle, list, rl2Var);
        } catch (RemoteException e10) {
            qq0Var.m54792d(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m48409d(List list, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            sl2 sl2Var = (sl2) ((Map.Entry) it.next()).getValue();
            String str = sl2Var.f56497a;
            list.add(m48411f(str, Collections.singletonList(sl2Var.f56501e), m48410e(str), sl2Var.f56498b, sl2Var.f56499c));
        }
    }

    /* JADX INFO: renamed from: e */
    public final Bundle m48410e(String str) {
        Bundle bundle = this.f46243e.f56827d.zzm;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final ze4 m48411f(final String str, final List list, final Bundle bundle, final boolean z10, final boolean z11) {
        oe4 oe4Var = new oe4() { // from class: com.google.android.gms.internal.ads.xv2
            @Override // com.google.android.gms.internal.ads.oe4
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceFutureC16850n mo46656k() {
                return this.f59910a.m48407b(str, list, bundle, z10, z11);
            }
        };
        tf4 tf4Var = this.f46239a;
        ze4 ze4VarM58686C = ze4.m58686C(jf4.m51323f(oe4Var, tf4Var));
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44118s2)).booleanValue()) {
            ze4VarM58686C = (ze4) jf4.m51326i(ze4VarM58686C, ((Long) C19327a0.m93451c().m58502d(b40.f43992l2)).longValue(), TimeUnit.MILLISECONDS, this.f46240b);
        }
        return (ze4) jf4.m51324g(ze4VarM58686C, Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.yv2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th2 = (Throwable) obj;
                ew2 ew2Var = dw2.f46238j;
                String str2 = str;
                int i10 = C21183m1.f102850b;
                C0195o.m904c("Error calling adapter: ".concat(String.valueOf(str2)));
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43898ff)).booleanValue()) {
                    C19070s.m92446l().m57512m(th2, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                    return null;
                }
                C19070s.m92446l().m57511l(th2, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                return null;
            }
        }, tf4Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m48412g(ji0 ji0Var, Bundle bundle, List list, rl2 rl2Var) throws RemoteException {
        ji0Var.mo50352I1(BinderC19072b.m92462n1(this.f46242d), this.f46247i, bundle, (Bundle) list.get(0), this.f46243e.f56829f, rl2Var);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        t53 t53Var = this.f46243e;
        if (t53Var.f56842s) {
            if (!Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f44226y2)).split(SystemInfoUtil.COMMA)).contains(C14272g1.m74997b(C14272g1.m74998c(t53Var.f56827d)))) {
                return jf4.m51318a(f46238j);
            }
        }
        return jf4.m51323f(new oe4() { // from class: com.google.android.gms.internal.ads.aw2
            @Override // com.google.android.gms.internal.ads.oe4
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceFutureC16850n mo46656k() {
                return this.f43083a.m48406a();
            }
        }, this.f46239a);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 32;
    }
}
