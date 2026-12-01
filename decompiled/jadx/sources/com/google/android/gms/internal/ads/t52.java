package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.os.Build;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19379i2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class t52 implements w62, d52 {

    /* JADX INFO: renamed from: a */
    public final e62 f56800a;

    /* JADX INFO: renamed from: b */
    public final x62 f56801b;

    /* JADX INFO: renamed from: c */
    public final e52 f56802c;

    /* JADX INFO: renamed from: d */
    public final n52 f56803d;

    /* JADX INFO: renamed from: e */
    public final c52 f56804e;

    /* JADX INFO: renamed from: f */
    public final q62 f56805f;

    /* JADX INFO: renamed from: g */
    public final a62 f56806g;

    /* JADX INFO: renamed from: h */
    public final a62 f56807h;

    /* JADX INFO: renamed from: i */
    public final String f56808i;

    /* JADX INFO: renamed from: j */
    public final Context f56809j;

    /* JADX INFO: renamed from: k */
    public final String f56810k;

    /* JADX INFO: renamed from: p */
    public JSONObject f56815p;

    /* JADX INFO: renamed from: s */
    public boolean f56818s;

    /* JADX INFO: renamed from: t */
    public int f56819t;

    /* JADX INFO: renamed from: u */
    public boolean f56820u;

    /* JADX INFO: renamed from: l */
    public final Map f56811l = new HashMap();

    /* JADX INFO: renamed from: m */
    public final Map f56812m = new HashMap();

    /* JADX INFO: renamed from: n */
    public final Map f56813n = new HashMap();

    /* JADX INFO: renamed from: o */
    public String f56814o = "{}";

    /* JADX INFO: renamed from: q */
    public long f56816q = Long.MAX_VALUE;

    /* JADX INFO: renamed from: r */
    public o52 f56817r = o52.NONE;

    /* JADX INFO: renamed from: v */
    public s52 f56821v = s52.UNKNOWN;

    /* JADX INFO: renamed from: w */
    public long f56822w = 0;

    /* JADX INFO: renamed from: x */
    public String f56823x = "";

    public t52(e62 e62Var, x62 x62Var, e52 e52Var, Context context, VersionInfoParcel versionInfoParcel, n52 n52Var, q62 q62Var, a62 a62Var, a62 a62Var2, String str) {
        this.f56800a = e62Var;
        this.f56801b = x62Var;
        this.f56802c = e52Var;
        this.f56804e = new c52(context);
        this.f56808i = versionInfoParcel.afmaVersion;
        this.f56810k = str;
        this.f56803d = n52Var;
        this.f56805f = q62Var;
        this.f56806g = a62Var;
        this.f56807h = a62Var2;
        this.f56809j = context;
        C19070s.m92453s().m99012a(this);
    }

    /* JADX INFO: renamed from: A */
    public final void m55989A() {
        C19070s.m92446l().m57519t().mo98933k(m55998i());
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m55990a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m56010u(jSONObject.optBoolean("isTestMode", false), false);
            m56011v((o52) Enum.valueOf(o52.class, jSONObject.optString("gesture", "NONE")), false);
            this.f56814o = jSONObject.optString("networkExtras", "{}");
            this.f56816q = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m55991b() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue() && C19070s.m92446l().m57519t().mo98925d()) {
                m56013x();
                return;
            }
            String strMo98907C = C19070s.m92446l().m57519t().mo98907C();
            if (TextUtils.isEmpty(strMo98907C)) {
                return;
            }
            try {
                if (new JSONObject(strMo98907C).optBoolean("isTestMode", false)) {
                    m56013x();
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0010  */
    /* JADX INFO: renamed from: c */
    public final void m55992c(boolean z10) {
        if (this.f56820u) {
            if (z10) {
                if (!this.f56818s) {
                    m56014y();
                    return;
                }
            }
        } else if (z10) {
            m56013x();
            if (!this.f56818s) {
                m56014y();
                return;
            }
        }
        if (m56009t()) {
            return;
        }
        m56015z();
    }

    /* JADX INFO: renamed from: d */
    public final void m55993d(boolean z10) {
        if (!this.f56820u && z10) {
            m56013x();
        }
        m56010u(z10, true);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m55994e() {
        return this.f56818s;
    }

    /* JADX INFO: renamed from: f */
    public final void m55995f(o52 o52Var) {
        m56011v(o52Var, true);
    }

    /* JADX INFO: renamed from: g */
    public final o52 m55996g() {
        return this.f56817r;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized String m55997h() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && m56009t()) {
            if (this.f56816q < C19070s.m92449o().mo89628b() / 1000) {
                this.f56814o = "{}";
                this.f56816q = Long.MAX_VALUE;
                return "";
            }
            if (!this.f56814o.equals("{}")) {
                return this.f56814o;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: i */
    public final synchronized String m55998i() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("isTestMode", this.f56818s);
            jSONObject.put("gesture", this.f56817r);
            if (this.f56816q > C19070s.m92449o().mo89628b() / 1000) {
                jSONObject.put("networkExtras", this.f56814o);
                jSONObject.put("networkExtrasExpirationSecs", this.f56816q);
            }
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m55999j(String str, long j10) {
        this.f56814o = str;
        this.f56816q = j10;
        m55989A();
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m56000k(String str) {
        this.f56823x = str;
        C19070s.m92446l().m57519t().mo98943t(this.f56823x);
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m56001l(String str, g52 g52Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue() && m56009t()) {
            if (this.f56819t >= ((Integer) C19327a0.m93451c().m58502d(b40.f43446Fa)).intValue()) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            Map map = this.f56811l;
            if (!map.containsKey(str)) {
                map.put(str, new ArrayList());
            }
            this.f56819t++;
            ((List) map.get(str)).add(g52Var);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43822bb)).booleanValue()) {
                String strM49603b = g52Var.m49603b();
                this.f56812m.put(strM49603b, g52Var);
                Map map2 = this.f56813n;
                if (map2.containsKey(strM49603b)) {
                    List list = (List) map2.get(strM49603b);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((qq0) it.next()).m54791c(g52Var);
                    }
                    list.clear();
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m56002m(long j10) {
        this.f56822w += j10;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m56003n() {
        return this.f56822w < ((Long) C19327a0.m93451c().m58502d(b40.f43769Ya)).longValue();
    }

    /* JADX INFO: renamed from: o */
    public final synchronized InterfaceFutureC16850n m56004o(String str) {
        qq0 qq0Var;
        try {
            qq0Var = new qq0();
            Map map = this.f56812m;
            if (map.containsKey(str)) {
                qq0Var.m54791c((g52) map.get(str));
            } else {
                Map map2 = this.f56813n;
                if (!map2.containsKey(str)) {
                    map2.put(str, new ArrayList());
                }
                ((List) map2.get(str)).add(qq0Var);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return qq0Var;
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m56005p(InterfaceC19379i2 interfaceC19379i2, s52 s52Var) {
        if (!m56009t()) {
            try {
                interfaceC19379i2.mo54116Y1(w63.m57261d(18, null, null));
                return;
            } catch (RemoteException unused) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue()) {
            this.f56821v = s52Var;
            this.f56800a.m48564c(interfaceC19379i2, new cc0(this), new ub0(this.f56805f), new fb0(this));
            return;
        } else {
            try {
                interfaceC19379i2.mo54116Y1(w63.m57261d(1, null, null));
                return;
            } catch (RemoteException unused2) {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("Ad inspector had an internal error.");
                return;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: q */
    public final synchronized void m56006q(JSONObject jSONObject) {
        this.f56815p = jSONObject;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m56007r() {
        return this.f56815p != null;
    }

    /* JADX INFO: renamed from: s */
    public final synchronized JSONObject m56008s() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("platform", "ANDROID");
                String str = this.f56810k;
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12);
                    sb2.append("afma-sdk-a-v");
                    sb2.append(str);
                    jSONObject.put("sdkVersion", sb2.toString());
                }
                jSONObject.put("internalSdkVersion", this.f56808i);
                jSONObject.put("osVersion", Build.VERSION.RELEASE);
                jSONObject.put("adapters", this.f56803d.m53282b());
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43876eb)).booleanValue()) {
                    String strM57525z = C19070s.m92446l().m57525z();
                    if (!TextUtils.isEmpty(strM57525z)) {
                        jSONObject.put("plugin", strM57525z);
                    }
                }
                if (this.f56816q < C19070s.m92449o().mo89628b() / 1000) {
                    this.f56814o = "{}";
                }
                jSONObject.put("networkExtras", this.f56814o);
                jSONObject.put("adSlots", m56012w());
                jSONObject.put("appInfo", this.f56804e.m47634a());
                String strM55209d = C19070s.m92446l().m57519t().mo98911L0().m55209d();
                if (!TextUtils.isEmpty(strM55209d)) {
                    jSONObject.put("cld", new JSONObject(strM55209d));
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43684Ta)).booleanValue() && (jSONObject2 = this.f56815p) != null) {
                    String string = jSONObject2.toString();
                    StringBuilder sb3 = new StringBuilder(string.length() + 13);
                    sb3.append("Server data: ");
                    sb3.append(string);
                    String string2 = sb3.toString();
                    int i10 = C21183m1.f102850b;
                    C0195o.m902a(string2);
                    jSONObject.put("serverData", this.f56815p);
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue()) {
                    jSONObject.put("openAction", this.f56821v);
                    jSONObject.put("gesture", this.f56817r);
                }
                jSONObject.put("isGamRegisteredTestDevice", C19070s.m92453s().m99022k());
                C19070s.m92441g();
                C19466x.m93622a();
                jSONObject.put("isSimulator", C0186f.m848C());
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43912gb)).booleanValue()) {
                    jSONObject.put("uiStorage", new JSONObject(this.f56823x));
                }
                if (!TextUtils.isEmpty((CharSequence) C19327a0.m93451c().m58502d(b40.f43948ib))) {
                    jSONObject.put("gmaDisk", this.f56807h.m46042b());
                }
                if (!TextUtils.isEmpty((CharSequence) C19327a0.m93451c().m58502d(b40.f43930hb))) {
                    jSONObject.put("userDisk", this.f56806g.m46042b());
                }
            } catch (JSONException e10) {
                C19070s.m92446l().m57512m(e10, "Inspector.toJson");
                int i11 = C21183m1.f102850b;
                C0195o.m908g("Ad inspector encountered an error", e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: t */
    public final synchronized boolean m56009t() {
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue();
        boolean z10 = this.f56818s;
        if (zBooleanValue) {
            return z10 || C19070s.m92453s().m99022k();
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    /* JADX INFO: renamed from: u */
    public final synchronized void m56010u(boolean z10, boolean z11) {
        try {
            if (this.f56818s != z10) {
                this.f56818s = z10;
                if (z10) {
                    if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue() || !C19070s.m92453s().m99022k()) {
                        m56014y();
                    } else if (!m56009t()) {
                        m56015z();
                    }
                } else if (!m56009t()) {
                    m56015z();
                }
                if (z11) {
                    m55989A();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public final synchronized void m56011v(o52 o52Var, boolean z10) {
        try {
            if (this.f56817r != o52Var) {
                if (m56009t()) {
                    m56015z();
                }
                this.f56817r = o52Var;
                if (m56009t()) {
                    m56014y();
                }
                if (z10) {
                    m55989A();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: w */
    public final synchronized JSONObject m56012w() throws JSONException {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.f56811l.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (g52 g52Var : (List) entry.getValue()) {
                    if (g52Var.m49602a()) {
                        jSONArray.put(g52Var.m49606e());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: x */
    public final void m56013x() {
        this.f56820u = true;
        this.f56803d.m53281a();
        this.f56800a.m48563b(this);
        this.f56801b.m57732b(this);
        this.f56802c.m48554b(this);
        this.f56805f.m54601a6(this);
        s30 s30Var = b40.f43930hb;
        if (!TextUtils.isEmpty((CharSequence) C19327a0.m93451c().m58502d(s30Var))) {
            this.f56806g.m46041a(PreferenceManager.getDefaultSharedPreferences(this.f56809j), Arrays.asList(((String) C19327a0.m93451c().m58502d(s30Var)).split(SystemInfoUtil.COMMA)));
        }
        s30 s30Var2 = b40.f43948ib;
        if (!TextUtils.isEmpty((CharSequence) C19327a0.m93451c().m58502d(s30Var2))) {
            this.f56807h.m46041a(this.f56809j.getSharedPreferences("admob", 0), Arrays.asList(((String) C19327a0.m93451c().m58502d(s30Var2)).split(SystemInfoUtil.COMMA)));
        }
        m55990a(C19070s.m92446l().m57519t().mo98907C());
        this.f56823x = C19070s.m92446l().m57519t().mo98922b();
    }

    /* JADX INFO: renamed from: y */
    public final synchronized void m56014y() {
        int iOrdinal = this.f56817r.ordinal();
        if (iOrdinal == 1) {
            this.f56801b.m57733c();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f56802c.m48555c();
        }
    }

    /* JADX INFO: renamed from: z */
    public final synchronized void m56015z() {
        int iOrdinal = this.f56817r.ordinal();
        if (iOrdinal == 1) {
            this.f56801b.m57734d();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f56802c.m48556d();
        }
    }
}
