package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import org.json.JSONObject;
import p680vd.C19327a0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class od1 implements gg1, mf1, lf1 {

    /* JADX INFO: renamed from: a */
    public final Context f53802a;

    /* JADX INFO: renamed from: b */
    public cl0 f53803b;

    /* JADX INFO: renamed from: c */
    public cl0 f53804c;

    /* JADX INFO: renamed from: d */
    public final z43 f53805d;

    /* JADX INFO: renamed from: e */
    public final sv0 f53806e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18466e f53807f;

    /* JADX INFO: renamed from: g */
    public final j22 f53808g;

    /* JADX INFO: renamed from: h */
    public final String f53809h;

    /* JADX INFO: renamed from: i */
    public final gd1 f53810i;

    public od1(Context context, z43 z43Var, sv0 sv0Var, ik0 ik0Var, l53 l53Var, InterfaceC18466e interfaceC18466e, j22 j22Var, gd1 gd1Var) {
        this.f53802a = context;
        this.f53805d = z43Var;
        this.f53806e = sv0Var;
        this.f53807f = interfaceC18466e;
        this.f53808g = j22Var;
        this.f53810i = gd1Var;
        this.f53809h = l53Var.f51866b.f51171b.f45117b;
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        jk0 jk0Var = this.f53805d.f60748d0;
        if (jk0Var == null || !jk0Var.f50859a) {
            return;
        }
        if (m53814i()) {
            if (m53815j(4)) {
                m53811c(m53815j(8), ((Boolean) C19327a0.m93451c().m58502d(b40.f43705Ue)).booleanValue());
                return;
            }
            return;
        }
        if (m53815j(256)) {
            ArrayList arrayList = new ArrayList();
            if (m53815j(512)) {
                String str = jk0Var.f50860b;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                arrayList.add(str);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: a */
    public final void mo50160a(Context context) {
        jk0 jk0Var = this.f53805d.f60748d0;
        if (jk0Var == null || !m53814i()) {
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43654Re)).booleanValue()) {
            String str = jk0Var.f50863e;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                this.f53810i.m49691b(this.f53802a, str);
            } catch (Throwable th2) {
                m53813f(th2, "invokeEndSession");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m53810b(String str, long j10, String str2, Bundle bundle) {
        String string = bundle != null ? new C0186f().m873w(bundle, new JSONObject()).toString() : null;
        j22 j22Var = this.f53808g;
        long jMo89627a = this.f53807f.mo89627a() - j10;
        String str3 = this.f53809h;
        String strEncodeToString = string != null ? Base64.encodeToString(string.getBytes(), 1) : null;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43671Se)).booleanValue()) {
            i22 i22VarM51083a = j22Var.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, str);
            i22VarM51083a.m50570c("ppwpfl", String.valueOf(jMo89627a));
            i22VarM51083a.m50570c("ppwpfst", str2);
            if (str3 != null) {
                i22VarM51083a.m50570c("gqi", str3);
            }
            if (strEncodeToString != null) {
                i22VarM51083a.m50570c("ppwpferr", strEncodeToString);
            }
            i22VarM51083a.m50573f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m53811c(boolean z10, boolean z11) {
        sv0 sv0Var;
        Activity activityMo50473I0;
        jk0 jk0Var = this.f53805d.f60748d0;
        if (jk0Var == null) {
            return;
        }
        if (z10) {
            String str = jk0Var.f50863e;
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                bundle.putString("targetPackage", str);
                bundle.putString("referrer", jk0Var.f50865g);
                bundle.putBundle("extra_query_params", jk0Var.f50866h);
                if (z11 && (sv0Var = this.f53806e) != null && (activityMo50473I0 = sv0Var.mo50473I0()) != null && activityMo50473I0.getWindow() != null && activityMo50473I0.getWindow().getDecorView() != null) {
                    bundle.putBinder("window_token", activityMo50473I0.getWindow().getDecorView().getWindowToken());
                }
                m53812d(bundle, "ppfla");
                return;
            }
        }
        m53812d(null, "ppwla");
    }

    /* JADX INFO: renamed from: d */
    public final void m53812d(Bundle bundle, String str) {
        try {
            md1 md1Var = new md1(this, str, this.f53807f.mo89627a());
            ArrayList arrayList = new ArrayList();
            if (bundle != null) {
                arrayList.add(bundle);
            }
            this.f53810i.m49690a(this.f53802a, arrayList, md1Var);
        } catch (Throwable th2) {
            m53813f(th2, "invokeHsdpPrewarmOrPrefetch");
        }
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        jk0 jk0Var = this.f53805d.f60748d0;
        if (jk0Var == null || !jk0Var.f50859a) {
            return;
        }
        if (m53814i()) {
            if (m53815j(1)) {
                m53811c(m53815j(2), ((Boolean) C19327a0.m93451c().m58502d(b40.f43722Ve)).booleanValue());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = jk0Var.f50860b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    /* JADX INFO: renamed from: f */
    public final void m53813f(Throwable th2, String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43688Te)).booleanValue()) {
            if (this.f53804c == null) {
                this.f53804c = al0.m46325e(this.f53802a);
            }
            this.f53804c.mo46331b(th2, "HsdpServiceUnsampled.".concat(str));
        } else {
            if (this.f53803b == null) {
                this.f53803b = al0.m46323c(this.f53802a);
            }
            this.f53803b.mo46331b(th2, "HsdpService.".concat(str));
        }
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: g */
    public final void mo50161g(Context context) {
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: h */
    public final void mo50162h(Context context) {
    }

    /* JADX INFO: renamed from: i */
    public final boolean m53814i() {
        jk0 jk0Var;
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43603Oe)).booleanValue() && (jk0Var = this.f53805d.f60748d0) != null && jk0Var.f50862d;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m53815j(int i10) {
        jk0 jk0Var = this.f53805d.f60748d0;
        return (jk0Var == null || (i10 & jk0Var.f50864f) == 0) ? false : true;
    }
}
