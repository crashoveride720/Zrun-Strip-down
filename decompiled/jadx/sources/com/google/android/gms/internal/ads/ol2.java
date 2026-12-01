package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ol2 {

    /* JADX INFO: renamed from: a */
    public final Map f53935a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Map f53936b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map f53937c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map f53938d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final Map f53939e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final Executor f53940f;

    /* JADX INFO: renamed from: g */
    public JSONObject f53941g;

    public ol2(Executor executor) {
        this.f53940f = executor;
    }

    /* JADX INFO: renamed from: p */
    public static final Bundle m53914p(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public final void m53915a() {
        C19070s.m92446l().m57519t().mo98905A(new Runnable() { // from class: com.google.android.gms.internal.ads.nl2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f53389a.m53920f();
            }
        });
        this.f53940f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ll2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f52065a.m53921g();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Map m53916b() {
        if (TextUtils.isEmpty(C19070s.m92446l().m57519t().mo98911L0().m55209d())) {
            return p94.m54186a();
        }
        return p94.m54188c(this.f53936b);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Map m53917c(String str, String str2) {
        Map map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(C19070s.m92446l().m57519t().mo98911L0().m55209d()) && (map = (Map) this.f53937c.get(str)) != null) {
                List<ql2> list = (List) map.get(str2);
                if (list == null) {
                    String strM48459a = e02.m48459a(this.f53941g, str2, str);
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43533Kc)).booleanValue()) {
                        strM48459a = strM48459a.toLowerCase(Locale.ROOT);
                    }
                    list = (List) map.get(strM48459a);
                }
                if (list != null) {
                    HashMap map2 = new HashMap();
                    for (ql2 ql2Var : list) {
                        String str3 = ql2Var.f55042a;
                        if (!map2.containsKey(str3)) {
                            map2.put(str3, new ArrayList());
                        }
                        ((List) map2.get(str3)).add(ql2Var.f55043b);
                    }
                    return p94.m54188c(map2);
                }
            }
            return p94.m54186a();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Map m53918d(String str, String str2) {
        HashMap map;
        try {
            Map mapM53917c = m53917c(str, str2);
            p94 p94VarM53929o = m53929o(str2);
            map = new HashMap();
            for (Map.Entry entry : mapM53917c.entrySet()) {
                String str3 = (String) entry.getKey();
                if (p94VarM53929o.containsKey(str3)) {
                    sl2 sl2Var = (sl2) p94VarM53929o.get(str3);
                    List list = (List) entry.getValue();
                    map.put(str3, new sl2(str3, sl2Var.f56498b, sl2Var.f56499c, sl2Var.f56500d, (list == null || list.isEmpty()) ? new Bundle() : (Bundle) list.get(0)));
                }
            }
            cc4 it = p94VarM53929o.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                String str4 = (String) entry2.getKey();
                if (!map.containsKey(str4) && ((sl2) entry2.getValue()).f56500d) {
                    map.put(str4, (sl2) entry2.getValue());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m53919e(String str) {
        if (!TextUtils.isEmpty(str)) {
            Map map = this.f53935a;
            if (!map.containsKey(str)) {
                map.put(str, new ql2(str, "", new Bundle()));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m53920f() {
        this.f53940f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ml2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f52670a.m53922h();
            }
        });
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final synchronized void m53922h() {
        this.f53936b.clear();
        this.f53935a.clear();
        this.f53939e.clear();
        this.f53938d.clear();
        m53926l();
        m53924j();
        m53925k();
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m53924j() {
        JSONObject jSONObjectM55212g;
        if (!((Boolean) k60.f51185g.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43421E2)).booleanValue() && (jSONObjectM55212g = C19070s.m92446l().m57519t().mo98911L0().m55212g()) != null) {
                try {
                    JSONArray jSONArray = jSONObjectM55212g.getJSONArray("signal_adapters");
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        Bundle bundleM53914p = m53914p(jSONObject.optJSONObject("data"));
                        String strOptString = jSONObject.optString("adapter_class_name");
                        boolean zOptBoolean = jSONObject.optBoolean("render", false);
                        boolean zOptBoolean2 = jSONObject.optBoolean("collect_signals", false);
                        if (!TextUtils.isEmpty(strOptString)) {
                            this.f53936b.put(strOptString, new sl2(strOptString, zOptBoolean2, zOptBoolean, true, bundleM53914p));
                        }
                    }
                } catch (JSONException e10) {
                    C21183m1.m98903l("Malformed config loading JSON.", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m53925k() {
        JSONObject jSONObjectM55212g;
        try {
            if (!((Boolean) k60.f51180b.m53280e()).booleanValue()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43438F2)).booleanValue() && (jSONObjectM55212g = C19070s.m92446l().m57519t().mo98911L0().m55212g()) != null) {
                    try {
                        JSONArray jSONArray = jSONObjectM55212g.getJSONArray("adapter_settings");
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            String strOptString = jSONObject.optString("adapter_class_name");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("permission_set");
                            if (!TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null) {
                                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                                    boolean zOptBoolean = jSONObject2.optBoolean("enable_rendering", false);
                                    boolean zOptBoolean2 = jSONObject2.optBoolean("collect_secure_signals", false);
                                    boolean zOptBoolean3 = jSONObject2.optBoolean("collect_secure_signals_on_full_app", false);
                                    String strOptString2 = jSONObject2.optString("platform");
                                    sl2 sl2Var = new sl2(strOptString, zOptBoolean2, zOptBoolean, zOptBoolean3, new Bundle());
                                    if (strOptString2.equals("ADMOB")) {
                                        this.f53938d.put(strOptString, sl2Var);
                                    } else if (strOptString2.equals("AD_MANAGER")) {
                                        this.f53939e.put(strOptString, sl2Var);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e10) {
                        C21183m1.m98903l("Malformed config loading JSON.", e10);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m53926l() {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectM55212g = C19070s.m92446l().m57519t().mo98911L0().m55212g();
            if (jSONObjectM55212g != null) {
                try {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectM55212g.optJSONArray("ad_unit_id_settings");
                    this.f53941g = jSONObjectM55212g.optJSONObject("ad_unit_patterns");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray2.length(); i10++) {
                            JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i10);
                            String lowerCase = ((Boolean) C19327a0.m93451c().m58502d(b40.f43533Kc)).booleanValue() ? jSONObject.optString("ad_unit_id", "").toLowerCase(Locale.ROOT) : jSONObject.optString("ad_unit_id", "");
                            String strOptString = jSONObject.optString("format", "");
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mediation_config");
                            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ad_networks")) != null) {
                                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                                    arrayList.addAll(m53927m(jSONArrayOptJSONArray.getJSONObject(i11), strOptString));
                                }
                            }
                            m53928n(strOptString, lowerCase, arrayList);
                        }
                    }
                } catch (JSONException e10) {
                    C21183m1.m98903l("Malformed config loading JSON.", e10);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public final synchronized List m53927m(JSONObject jSONObject, String str) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            if (jSONObject != null) {
                Bundle bundleM53914p = m53914p(jSONObject.optJSONObject("data"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rtb_adapters");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i10, "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList2.add(strOptString);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        String str2 = (String) arrayList2.get(i11);
                        m53919e(str2);
                        if (((ql2) this.f53935a.get(str2)) != null) {
                            arrayList.add(new ql2(str2, str, bundleM53914p));
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m53928n(String str, String str2, List list) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            Map map = this.f53937c;
            Map map2 = (Map) map.get(str);
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put(str, map2);
            List arrayList = (List) map2.get(str2);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.addAll(list);
            map2.put(str2, arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public final synchronized p94 m53929o(String str) {
        HashMap map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(C19070s.m92446l().m57519t().mo98911L0().m55209d())) {
                boolean zMatches = Pattern.matches((String) C19327a0.m93451c().m58502d(b40.f44102r4), str);
                boolean zMatches2 = Pattern.matches((String) C19327a0.m93451c().m58502d(b40.f44120s4), str);
                if (zMatches) {
                    map = new HashMap(this.f53939e);
                } else if (zMatches2) {
                    map = new HashMap(this.f53938d);
                }
                return p94.m54188c(map);
            }
            return p94.m54186a();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
