package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;
import p657ud.C19070s;
import p680vd.C19327a0;
import p743y0.C20363a;

/* JADX INFO: loaded from: classes4.dex */
public final class s81 implements gg1, lf1 {

    /* JADX INFO: renamed from: a */
    public final Context f56292a;

    /* JADX INFO: renamed from: b */
    public final sv0 f56293b;

    /* JADX INFO: renamed from: c */
    public final z43 f56294c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f56295d;

    /* JADX INFO: renamed from: e */
    public ye2 f56296e;

    /* JADX INFO: renamed from: f */
    public boolean f56297f;

    /* JADX INFO: renamed from: g */
    public final we2 f56298g;

    public s81(Context context, sv0 sv0Var, z43 z43Var, VersionInfoParcel versionInfoParcel, we2 we2Var) {
        this.f56292a = context;
        this.f56293b = sv0Var;
        this.f56294c = z43Var;
        this.f56295d = versionInfoParcel;
        this.f56298g = we2Var;
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m55569a() {
        sv0 sv0Var;
        ve2 ve2Var;
        ue2 ue2Var;
        try {
            z43 z43Var = this.f56294c;
            if (z43Var.f60734T && (sv0Var = this.f56293b) != null) {
                if (C19070s.m92459y().mo55636g(this.f56292a)) {
                    VersionInfoParcel versionInfoParcel = this.f56295d;
                    int i10 = versionInfoParcel.buddyApkVersion;
                    int i11 = versionInfoParcel.clientJarVersion;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(i11).length());
                    sb2.append(i10);
                    sb2.append(".");
                    sb2.append(i11);
                    String string = sb2.toString();
                    w53 w53Var = z43Var.f60736V;
                    String strM57250a = w53Var.m57250a();
                    if (w53Var.m57252c() == 1) {
                        ue2Var = ue2.VIDEO;
                        ve2Var = ve2.DEFINED_BY_JAVASCRIPT;
                    } else {
                        int i12 = z43Var.f60749e;
                        ue2 ue2Var2 = ue2.HTML_DISPLAY;
                        ve2Var = i12 == 1 ? ve2.ONE_PIXEL : ve2.BEGIN_TO_RENDER;
                        ue2Var = ue2Var2;
                    }
                    C19070s.m92459y();
                    ye2 ye2VarM55624m = se2.m55624m(string, sv0Var.mo54453x(), "", "javascript", strM57250a, "Google", ve2Var, ue2Var, z43Var.f60764l0);
                    this.f56296e = ye2VarM55624m;
                    if (ye2VarM55624m != null) {
                        zf3 zf3VarM58208a = ye2VarM55624m.m58208a();
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44248z6)).booleanValue()) {
                            C19070s.m92459y().mo55639j(zf3VarM58208a, sv0Var.mo54453x());
                            Iterator it = sv0Var.mo54451v().iterator();
                            while (it.hasNext()) {
                                C19070s.m92459y().mo55638i(zf3VarM58208a, (View) it.next());
                            }
                        } else {
                            C19070s.m92459y().mo55639j(zf3VarM58208a, sv0Var.mo54455y());
                        }
                        sv0Var.mo54417a1(this.f56296e);
                        C19070s.m92459y().mo55633d(zf3VarM58208a);
                        this.f56297f = true;
                        sv0Var.mo54430i("onSdkLoaded", new C20363a());
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final synchronized void mo46223F() {
        sv0 sv0Var;
        if (m55570b()) {
            this.f56298g.m57371d();
            return;
        }
        if (!this.f56297f) {
            m55569a();
        }
        if (!this.f56294c.f60734T || this.f56296e == null || (sv0Var = this.f56293b) == null) {
            return;
        }
        sv0Var.mo54430i("onSdkImpression", new C20363a());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m55570b() {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && this.f56298g.m57369b();
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final synchronized void mo46416e() {
        if (m55570b()) {
            this.f56298g.m57370c();
        } else {
            if (this.f56297f) {
                return;
            }
            m55569a();
        }
    }
}
