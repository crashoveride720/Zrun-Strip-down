package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class xz1 {

    /* JADX INFO: renamed from: a */
    public final q63 f59988a;

    /* JADX INFO: renamed from: b */
    public final tz1 f59989b;

    public xz1(q63 q63Var, tz1 tz1Var) {
        this.f59988a = q63Var;
        this.f59989b = tz1Var;
    }

    /* JADX INFO: renamed from: a */
    public final s63 m58021a(String str, JSONObject jSONObject) throws a63 {
        pg0 pg0VarMo50733h;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                pg0VarMo50733h = new mh0(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                pg0VarMo50733h = new mh0(new zzbyy());
            } else {
                mg0 mg0VarM58024d = m58024d();
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        if (mg0VarM58024d.mo50734o(string)) {
                            pg0VarMo50733h = mg0VarM58024d.mo50733h("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                        } else {
                            pg0VarMo50733h = mg0VarM58024d.mo50731F(string) ? mg0VarM58024d.mo50733h(string) : mg0VarM58024d.mo50733h("com.google.ads.mediation.customevent.CustomEventAdapter");
                        }
                    } catch (JSONException e10) {
                        int i10 = C21183m1.f102850b;
                        C0195o.m905d("Invalid custom event.", e10);
                        pg0VarMo50733h = mg0VarM58024d.mo50733h(str);
                    }
                } else {
                    pg0VarMo50733h = mg0VarM58024d.mo50733h(str);
                }
            }
            s63 s63Var = new s63(pg0VarMo50733h);
            this.f59989b.m56376a(str, s63Var);
            return s63Var;
        } catch (Throwable th2) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43804ab)).booleanValue()) {
                this.f59989b.m56376a(str, null);
            }
            wz1.m57650a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ji0 m58022b(String str) throws RemoteException {
        ji0 ji0VarMo50732S = m58024d().mo50732S(str);
        this.f59989b.m56377b(str, ji0VarMo50732S);
        return ji0VarMo50732S;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m58023c() {
        return this.f59988a.m54614d() != null;
    }

    /* JADX INFO: renamed from: d */
    public final mg0 m58024d() throws RemoteException {
        mg0 mg0VarM54614d = this.f59988a.m54614d();
        if (mg0VarM54614d != null) {
            return mg0VarM54614d;
        }
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Unexpected call to adapter creator.");
        hg0.m50331a();
        return null;
    }
}
