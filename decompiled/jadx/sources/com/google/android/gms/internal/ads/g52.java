package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.IBinder;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;
import com.umeng.analytics.pro.C11869f;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class g52 implements ue1, ai1, kg1 {

    /* JADX INFO: renamed from: a */
    public final t52 f48142a;

    /* JADX INFO: renamed from: b */
    public final String f48143b;

    /* JADX INFO: renamed from: c */
    public final String f48144c;

    /* JADX INFO: renamed from: f */
    public je1 f48147f;

    /* JADX INFO: renamed from: g */
    public zze f48148g;

    /* JADX INFO: renamed from: k */
    public JSONObject f48152k;

    /* JADX INFO: renamed from: l */
    public JSONObject f48153l;

    /* JADX INFO: renamed from: m */
    public boolean f48154m;

    /* JADX INFO: renamed from: n */
    public boolean f48155n;

    /* JADX INFO: renamed from: o */
    public boolean f48156o;

    /* JADX INFO: renamed from: h */
    public String f48149h = "";

    /* JADX INFO: renamed from: i */
    public String f48150i = "";

    /* JADX INFO: renamed from: j */
    public String f48151j = "";

    /* JADX INFO: renamed from: d */
    public int f48145d = 0;

    /* JADX INFO: renamed from: e */
    public f52 f48146e = f52.AD_REQUESTED;

    public g52(t52 t52Var, t53 t53Var, String str) {
        this.f48142a = t52Var;
        this.f48144c = str;
        this.f48143b = t53Var.f56830g;
    }

    /* JADX INFO: renamed from: g */
    public static JSONObject m49601g(zze zzeVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", zzeVar.zzc);
        jSONObject.put("errorCode", zzeVar.zza);
        jSONObject.put("errorDescription", zzeVar.zzb);
        zze zzeVar2 = zzeVar.zzd;
        jSONObject.put("underlyingError", zzeVar2 == null ? null : m49601g(zzeVar2));
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43822bb)).booleanValue()) {
            return;
        }
        t52 t52Var = this.f48142a;
        if (t52Var.m56009t()) {
            t52Var.m56001l(this.f48143b, this);
        }
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
        t52 t52Var = this.f48142a;
        if (t52Var.m56009t()) {
            k53 k53Var = l53Var.f51866b;
            List list = k53Var.f51170a;
            if (!list.isEmpty()) {
                this.f48145d = ((z43) list.get(0)).f60743b;
            }
            c53 c53Var = k53Var.f51171b;
            String str = c53Var.f45127l;
            if (!TextUtils.isEmpty(str)) {
                this.f48149h = str;
            }
            String str2 = c53Var.f45128m;
            if (!TextUtils.isEmpty(str2)) {
                this.f48150i = str2;
            }
            JSONObject jSONObject = c53Var.f45131p;
            if (jSONObject.length() > 0) {
                this.f48153l = jSONObject;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43752Xa)).booleanValue()) {
                if (!t52Var.m56003n()) {
                    this.f48156o = true;
                    return;
                }
                String str3 = c53Var.f45129n;
                if (!TextUtils.isEmpty(str3)) {
                    this.f48151j = str3;
                }
                JSONObject jSONObject2 = c53Var.f45130o;
                if (jSONObject2.length() > 0) {
                    this.f48152k = jSONObject2;
                }
                JSONObject jSONObject3 = this.f48152k;
                int length = jSONObject3 != null ? jSONObject3.toString().length() : 0;
                if (!TextUtils.isEmpty(this.f48151j)) {
                    length += this.f48151j.length();
                }
                t52Var.m56002m(length);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m49602a() {
        return this.f48146e != f52.AD_REQUESTED;
    }

    /* JADX INFO: renamed from: b */
    public final String m49603b() {
        return this.f48144c;
    }

    /* JADX INFO: renamed from: c */
    public final void m49604c() {
        this.f48154m = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m49605d() {
        this.f48155n = true;
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m49606e() throws JSONException {
        JSONObject jSONObjectM49607f;
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, this.f48146e);
        jSONObject.put("format", z43.m58511a(this.f48145d));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43822bb)).booleanValue()) {
            jSONObject.put("isOutOfContext", this.f48154m);
            if (this.f48154m) {
                jSONObject.put("shown", this.f48155n);
            }
        }
        je1 je1Var = this.f48147f;
        if (je1Var != null) {
            jSONObjectM49607f = m49607f(je1Var);
        } else {
            zze zzeVar = this.f48148g;
            JSONObject jSONObjectM49607f2 = null;
            if (zzeVar != null && (iBinder = zzeVar.zze) != null) {
                je1 je1Var2 = (je1) iBinder;
                jSONObjectM49607f2 = m49607f(je1Var2);
                if (je1Var2.mo51280e().isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(m49601g(this.f48148g));
                    jSONObjectM49607f2.put("errors", jSONArray);
                }
            }
            jSONObjectM49607f = jSONObjectM49607f2;
        }
        jSONObject.put("responseInfo", jSONObjectM49607f);
        return jSONObject;
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m49607f(je1 je1Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", je1Var.mo51281i());
        jSONObject.put("responseSecsSinceEpoch", je1Var.m51278b6());
        jSONObject.put("responseId", je1Var.mo51273G0());
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43701Ua)).booleanValue()) {
            String strZzc = je1Var.zzc();
            if (!TextUtils.isEmpty(strZzc)) {
                String strValueOf = String.valueOf(strZzc);
                int i10 = C21183m1.f102850b;
                C0195o.m902a("Bidding data: ".concat(strValueOf));
                jSONObject.put("biddingData", new JSONObject(strZzc));
            }
        }
        if (!TextUtils.isEmpty(this.f48149h)) {
            jSONObject.put("adRequestUrl", this.f48149h);
        }
        if (!TextUtils.isEmpty(this.f48150i)) {
            jSONObject.put("postBody", this.f48150i);
        }
        if (!TextUtils.isEmpty(this.f48151j)) {
            jSONObject.put("adResponseBody", this.f48151j);
        }
        Object obj = this.f48152k;
        if (obj != null) {
            jSONObject.put("adResponseHeaders", obj);
        }
        Object obj2 = this.f48153l;
        if (obj2 != null) {
            jSONObject.put("transactionExtras", obj2);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43752Xa)).booleanValue()) {
            jSONObject.put("hasExceededMemoryLimit", this.f48156o);
        }
        JSONArray jSONArray = new JSONArray();
        for (zzv zzvVar : je1Var.mo51280e()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adapterClassName", zzvVar.zza);
            jSONObject2.put("latencyMillis", zzvVar.zzb);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43718Va)).booleanValue()) {
                jSONObject2.put("credentials", C19466x.m93622a().m874x(zzvVar.zzd));
            }
            zze zzeVar = zzvVar.zzc;
            jSONObject2.put(C11869f.f67394U, zzeVar == null ? null : m49601g(zzeVar));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.kg1
    /* JADX INFO: renamed from: k0 */
    public final void mo49608k0(f91 f91Var) {
        t52 t52Var = this.f48142a;
        if (t52Var.m56009t()) {
            this.f48147f = f91Var.m49146d();
            this.f48146e = f52.AD_LOADED;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43822bb)).booleanValue()) {
                t52Var.m56001l(this.f48143b, this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(zze zzeVar) {
        t52 t52Var = this.f48142a;
        if (t52Var.m56009t()) {
            this.f48146e = f52.AD_LOAD_FAILED;
            this.f48148g = zzeVar;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43822bb)).booleanValue()) {
                t52Var.m56001l(this.f48143b, this);
            }
        }
    }
}
