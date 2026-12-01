package p657ud;

import ae.C0195o;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.gf0;
import com.google.android.gms.internal.ads.i22;
import com.google.android.gms.internal.ads.j22;
import com.google.android.gms.internal.ads.jf4;
import com.google.android.gms.internal.ads.kb3;
import com.google.android.gms.internal.ads.kf0;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.nf0;
import com.google.android.gms.internal.ads.nq0;
import com.google.android.gms.internal.ads.pe4;
import com.google.android.gms.internal.ads.qf0;
import com.google.android.gms.internal.ads.rp0;
import com.google.android.gms.internal.ads.s30;
import com.google.android.gms.internal.ads.tf4;
import com.google.android.gms.internal.ads.xa3;
import com.umeng.ccg.C11902a;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p641te.C18881c;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: ud.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C19057f {

    /* JADX INFO: renamed from: a */
    public Context f96661a;

    /* JADX INFO: renamed from: b */
    public long f96662b = 0;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ InterfaceFutureC16850n m92400d(Long l10, j22 j22Var, xa3 xa3Var, kb3 kb3Var, JSONObject jSONObject) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (zOptBoolean) {
            C19070s.m92446l().m57519t().mo98908H(jSONObject.getString("appSettingsJson"));
            if (l10 != null) {
                m92402f(j22Var, "cld_s", C19070s.m92449o().mo89627a() - l10.longValue());
            }
        }
        String strOptString = jSONObject.optString("errorReason", "");
        if (!TextUtils.isEmpty(strOptString)) {
            xa3Var.mo48166L(strOptString);
        }
        xa3Var.mo48168a(zOptBoolean);
        kb3Var.m51761b(xa3Var.mo48167M0());
        return jf4.m51318a(null);
    }

    /* JADX INFO: renamed from: f */
    public static final void m92402f(j22 j22Var, String str, long j10) {
        if (j22Var != null) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43381Be)).booleanValue()) {
                i22 i22VarM51083a = j22Var.m51083a();
                i22VarM51083a.m50570c(C11902a.f67838w, "lat_init");
                i22VarM51083a.m50570c(str, Long.toString(j10));
                i22VarM51083a.m50571d();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m92403a(Context context, VersionInfoParcel versionInfoParcel, String str, Runnable runnable, kb3 kb3Var, j22 j22Var, Long l10, boolean z10) {
        m92405c(context, versionInfoParcel, true, null, str, null, runnable, kb3Var, j22Var, l10, z10);
    }

    /* JADX INFO: renamed from: b */
    public final void m92404b(Context context, VersionInfoParcel versionInfoParcel, String str, rp0 rp0Var, kb3 kb3Var, boolean z10) {
        m92405c(context, versionInfoParcel, false, rp0Var, rp0Var != null ? rp0Var.m55210e() : null, str, null, kb3Var, null, null, z10);
    }

    /* JADX INFO: renamed from: c */
    public final void m92405c(Context context, VersionInfoParcel versionInfoParcel, boolean z10, rp0 rp0Var, String str, String str2, Runnable runnable, final kb3 kb3Var, final j22 j22Var, final Long l10, boolean z11) {
        xa3 xa3Var;
        Exception exc;
        PackageInfo packageInfoM91787f;
        if (C19070s.m92449o().mo89627a() - this.f96662b < 5000) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Not retrying to fetch app settings");
            return;
        }
        this.f96662b = C19070s.m92449o().mo89627a();
        if (rp0Var != null && !TextUtils.isEmpty(rp0Var.m55209d())) {
            if (C19070s.m92449o().mo89628b() - rp0Var.m55207b() <= ((Long) C19327a0.m93451c().m58502d(b40.f44085q5)).longValue() && rp0Var.m55208c()) {
                return;
            }
        }
        if (context == null) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i12 = C21183m1.f102850b;
            C0195o.m907f("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.f96661a = applicationContext;
        final xa3 xa3VarM57782f = xa3.m57782f(context, 4);
        xa3VarM57782f.mo48174k();
        qf0 qf0VarM50327b = C19070s.m92456v().m50327b(this.f96661a, versionInfoParcel, kb3Var);
        kf0 kf0Var = nf0.f53311a;
        gf0 gf0VarM54682a = qf0VarM50327b.m54682a("google.afma.config.fetchAppSettings", kf0Var, kf0Var);
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put(HttpConstants.HTTP_APP_ID, str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("ad_unit_id", str2);
                }
                jSONObject.put("is_init", z10);
                jSONObject.put("pn", context.getPackageName());
                s30 s30Var = b40.f43792a;
                jSONObject.put("experiment_ids", TextUtils.join(SystemInfoUtil.COMMA, C19327a0.m93450b().m55960e()));
                jSONObject.put("js", versionInfoParcel.afmaVersion);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43965jb)).booleanValue()) {
                    jSONObject.put("inspector_enabled", z11);
                }
                try {
                    ApplicationInfo applicationInfo = this.f96661a.getApplicationInfo();
                    if (applicationInfo != null && (packageInfoM91787f = C18881c.m91789a(context).m91787f(applicationInfo.packageName, 0)) != null) {
                        jSONObject.put("version", packageInfoM91787f.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    C21183m1.m98902k("Error fetching PackageInfo.");
                }
                InterfaceFutureC16850n interfaceFutureC16850nMo49707b = gf0VarM54682a.mo49707b(jSONObject);
                try {
                    pe4 pe4Var = new pe4(this) { // from class: ud.d
                        @Override // com.google.android.gms.internal.ads.pe4
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                            return C19057f.m92400d(l10, j22Var, xa3VarM57782f, kb3Var, (JSONObject) obj);
                        }
                    };
                    xa3Var = xa3VarM57782f;
                    try {
                        tf4 tf4Var = kq0.f51524h;
                        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nMo49707b, pe4Var, tf4Var);
                        if (runnable != null) {
                            interfaceFutureC16850nMo49707b.mo245e(runnable, tf4Var);
                        }
                        if (l10 != null) {
                            interfaceFutureC16850nMo49707b.mo245e(new Runnable(this) { // from class: ud.e
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    C19057f.m92402f(j22Var, "cld_r", C19070s.m92449o().mo89627a() - l10.longValue());
                                }
                            }, tf4Var);
                        }
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43682T8)).booleanValue()) {
                            nq0.m53597b(interfaceFutureC16850nM51327j, "ConfigLoader.maybeFetchNewAppSettings");
                        } else {
                            nq0.m53596a(interfaceFutureC16850nM51327j, "ConfigLoader.maybeFetchNewAppSettings", tf4Var);
                        }
                    } catch (Exception e10) {
                        e = e10;
                        exc = e;
                        int i13 = C21183m1.f102850b;
                        C0195o.m905d("Error requesting application settings", exc);
                        xa3Var.mo48169b(exc);
                        xa3Var.mo48168a(false);
                        kb3Var.m51761b(xa3Var.mo48167M0());
                    }
                } catch (Exception e11) {
                    e = e11;
                    xa3Var = xa3VarM57782f;
                }
            } catch (Exception e12) {
                exc = e12;
                xa3Var = xa3VarM57782f;
                int i14 = C21183m1.f102850b;
                C0195o.m905d("Error requesting application settings", exc);
                xa3Var.mo48169b(exc);
                xa3Var.mo48168a(false);
                kb3Var.m51761b(xa3Var.mo48167M0());
            }
        } catch (Exception e13) {
            e = e13;
            xa3Var = xa3VarM57782f;
        }
    }
}
