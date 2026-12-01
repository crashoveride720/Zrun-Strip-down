package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class we2 {

    /* JADX INFO: renamed from: a */
    public final Context f59054a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f59055b;

    /* JADX INFO: renamed from: c */
    public final z43 f59056c;

    /* JADX INFO: renamed from: d */
    public final sv0 f59057d;

    /* JADX INFO: renamed from: e */
    public final j22 f59058e;

    /* JADX INFO: renamed from: f */
    public ng3 f59059f;

    public we2(Context context, VersionInfoParcel versionInfoParcel, z43 z43Var, sv0 sv0Var, j22 j22Var) {
        this.f59054a = context;
        this.f59055b = versionInfoParcel;
        this.f59056c = z43Var;
        this.f59057d = sv0Var;
        this.f59058e = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m57368a(boolean z10) {
        sv0 sv0Var;
        z43 z43Var = this.f59056c;
        if (z43Var.f60734T) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && (sv0Var = this.f59057d) != null) {
                    if (this.f59059f != null) {
                        int i10 = C21183m1.f102850b;
                        C0195o.m907f("Omid javascript session service already started for ad.");
                        return false;
                    }
                    if (!C19070s.m92459y().mo55636g(this.f59054a)) {
                        int i11 = C21183m1.f102850b;
                        C0195o.m907f("Unable to initialize omid.");
                        return false;
                    }
                    if (z43Var.f60736V.m57251b()) {
                        ng3 ng3VarMo55635f = C19070s.m92459y().mo55635f(this.f59055b, sv0Var.mo54453x(), true);
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43373B6)).booleanValue()) {
                            j22 j22Var = this.f59058e;
                            String str = ng3VarMo55635f != null ? "1" : "0";
                            i22 i22VarM51083a = j22Var.m51083a();
                            i22VarM51083a.m50570c("omid_js_session_success", str);
                            i22VarM51083a.m50571d();
                        }
                        if (ng3VarMo55635f == null) {
                            int i12 = C21183m1.f102850b;
                            C0195o.m907f("Unable to create javascript session service.");
                            return false;
                        }
                        int i13 = C21183m1.f102850b;
                        C0195o.m906e("Created omid javascript session service.");
                        this.f59059f = ng3VarMo55635f;
                        sv0Var.mo54413X0(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m57369b() {
        return this.f59059f != null;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m57370c() {
        sv0 sv0Var;
        try {
            ng3 ng3Var = this.f59059f;
            if (ng3Var == null || (sv0Var = this.f59057d) == null) {
                return;
            }
            Iterator it = sv0Var.mo54451v().iterator();
            while (it.hasNext()) {
                C19070s.m92459y().mo55630a(ng3Var, (View) it.next());
            }
            sv0Var.mo54430i("onSdkLoaded", p94.m54186a());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m57371d() {
        sv0 sv0Var;
        if (this.f59059f == null || (sv0Var = this.f59057d) == null) {
            return;
        }
        sv0Var.mo54430i("onSdkImpression", p94.m54186a());
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m57372e(mg3 mg3Var) {
        sv0 sv0Var;
        ng3 ng3Var = this.f59059f;
        if (ng3Var == null || (sv0Var = this.f59057d) == null) {
            return;
        }
        C19070s.m92459y().mo55631b(ng3Var, mg3Var);
        this.f59059f = null;
        sv0Var.mo54413X0(null);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m57373f(View view) {
        ng3 ng3Var = this.f59059f;
        if (ng3Var != null) {
            C19070s.m92459y().mo55630a(ng3Var, view);
        }
    }
}
