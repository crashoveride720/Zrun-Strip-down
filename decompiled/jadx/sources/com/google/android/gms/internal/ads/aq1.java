package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;
import p657ud.C19070s;
import p680vd.C19327a0;
import p743y0.C20363a;
import p756yd.InterfaceC20626c0;

/* JADX INFO: loaded from: classes4.dex */
public final class aq1 implements gg1, InterfaceC20626c0, lf1 {

    /* JADX INFO: renamed from: a */
    public final Context f42910a;

    /* JADX INFO: renamed from: b */
    public final sv0 f42911b;

    /* JADX INFO: renamed from: c */
    public final z43 f42912c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f42913d;

    /* JADX INFO: renamed from: e */
    public final we2 f42914e;

    /* JADX INFO: renamed from: f */
    public ye2 f42915f;

    public aq1(Context context, sv0 sv0Var, z43 z43Var, VersionInfoParcel versionInfoParcel, we2 we2Var) {
        this.f42910a = context;
        this.f42911b = sv0Var;
        this.f42912c = z43Var;
        this.f42913d = versionInfoParcel;
        this.f42914e = we2Var;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m46409a() {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && this.f42914e.m57369b();
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        sv0 sv0Var;
        if (m46409a()) {
            this.f42914e.m57371d();
        } else {
            if (this.f42915f == null || (sv0Var = this.f42911b) == null) {
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43408D6)).booleanValue()) {
                sv0Var.mo54430i("onSdkImpression", new C20363a());
            }
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final void mo46410H0() {
        sv0 sv0Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43408D6)).booleanValue() || (sv0Var = this.f42911b) == null) {
            return;
        }
        if (this.f42915f != null || m46409a()) {
            if (this.f42915f != null) {
                sv0Var.mo54430i("onSdkImpression", new C20363a());
            } else {
                this.f42914e.m57371d();
            }
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final void mo46414U3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final void mo46415Z4(int i10) {
        this.f42915f = null;
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        sv0 sv0Var;
        ve2 ve2Var;
        ue2 ue2Var;
        z43 z43Var = this.f42912c;
        if (!z43Var.f60734T || (sv0Var = this.f42911b) == null) {
            return;
        }
        if (C19070s.m92459y().mo55636g(this.f42910a)) {
            if (m46409a()) {
                this.f42914e.m57370c();
                return;
            }
            VersionInfoParcel versionInfoParcel = this.f42913d;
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
                ve2Var = z43Var.f60739Y == 2 ? ve2.UNSPECIFIED : ve2.BEGIN_TO_RENDER;
                ue2Var = ue2.HTML_DISPLAY;
            }
            ue2 ue2Var2 = ue2Var;
            ve2 ve2Var2 = ve2Var;
            C19070s.m92459y();
            ye2 ye2VarM55624m = se2.m55624m(string, sv0Var.mo54453x(), "", "javascript", strM57250a, "Google", ve2Var2, ue2Var2, z43Var.f60764l0);
            this.f42915f = ye2VarM55624m;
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
                sv0Var.mo54417a1(this.f42915f);
                C19070s.m92459y().mo55633d(zf3VarM58208a);
                sv0Var.mo54430i("onSdkLoaded", new C20363a());
            }
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final void mo46420v4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
    }
}
