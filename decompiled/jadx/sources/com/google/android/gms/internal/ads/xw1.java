package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;
import p743y0.C20363a;
import p743y0.C20374l;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class xw1 extends j80 {

    /* JADX INFO: renamed from: a */
    public final Context f59938a;

    /* JADX INFO: renamed from: b */
    public final gs1 f59939b;

    /* JADX INFO: renamed from: c */
    public gt1 f59940c;

    /* JADX INFO: renamed from: d */
    public as1 f59941d;

    public xw1(Context context, gs1 gs1Var, gt1 gt1Var, as1 as1Var) {
        this.f59938a = context;
        this.f59939b = gs1Var;
        this.f59940c = gt1Var;
        this.f59941d = as1Var;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: H0 */
    public final String mo50641H0() {
        return this.f59939b.m49925s();
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: I0 */
    public final void mo51695I0() {
        as1 as1Var = this.f59941d;
        if (as1Var != null) {
            as1Var.m46526V();
        }
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: J0 */
    public final InterfaceC19475y2 mo51696J0() {
        return this.f59939b.m49917l0();
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: K */
    public final void mo51697K(String str) {
        as1 as1Var = this.f59941d;
        if (as1Var != null) {
            as1Var.m46515K(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: K0 */
    public final void mo51698K0() {
        as1 as1Var = this.f59941d;
        if (as1Var != null) {
            as1Var.mo46531a();
        }
        this.f59941d = null;
        this.f59940c = null;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: M0 */
    public final InterfaceC19071a mo50642M0() {
        return BinderC19072b.m92462n1(this.f59938a);
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: P0 */
    public final boolean mo51699P0() {
        as1 as1Var = this.f59941d;
        if (as1Var != null && !as1Var.m46553w()) {
            return false;
        }
        gs1 gs1Var = this.f59939b;
        return gs1Var.m49929w() != null && gs1Var.m49926t() == null;
    }

    /* JADX INFO: renamed from: b6 */
    public final /* synthetic */ as1 m58012b6() {
        return this.f59941d;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: d0 */
    public final boolean mo50643d0(InterfaceC19071a interfaceC19071a) {
        gt1 gt1Var;
        Object objM92463z0 = BinderC19072b.m92463z0(interfaceC19071a);
        if (!(objM92463z0 instanceof ViewGroup) || (gt1Var = this.f59940c) == null || !gt1Var.m49942d((ViewGroup) objM92463z0)) {
            return false;
        }
        this.f59939b.m49926t().mo54414Y0(new ww1(this, "_videoMediaView"));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: e */
    public final List mo51700e() {
        try {
            gs1 gs1Var = this.f59939b;
            C20374l c20374lM49877B = gs1Var.m49877B();
            C20374l c20374lM49880E = gs1Var.m49880E();
            String[] strArr = new String[c20374lM49877B.size() + c20374lM49880E.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < c20374lM49877B.size(); i11++) {
                strArr[i10] = (String) c20374lM49877B.m96046f(i11);
                i10++;
            }
            for (int i12 = 0; i12 < c20374lM49880E.size(); i12++) {
                strArr[i10] = (String) c20374lM49880E.m96046f(i12);
                i10++;
            }
            return Arrays.asList(strArr);
        } catch (NullPointerException e10) {
            C19070s.m92446l().m57511l(e10, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
            return new ArrayList();
        }
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: e2 */
    public final void mo51701e2(InterfaceC19071a interfaceC19071a) {
        as1 as1Var;
        Object objM92463z0 = BinderC19072b.m92463z0(interfaceC19071a);
        if (!(objM92463z0 instanceof View) || this.f59939b.m49932z() == null || (as1Var = this.f59941d) == null) {
            return;
        }
        as1Var.m46554x((View) objM92463z0);
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: f */
    public final q70 mo51702f() throws RemoteException {
        try {
            return this.f59941d.m46556z().m48343a();
        } catch (NullPointerException e10) {
            C19070s.m92446l().m57511l(e10, "InternalNativeCustomTemplateAdShim.getMediaContent");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: g */
    public final boolean mo51703g() {
        gs1 gs1Var = this.f59939b;
        ye2 ye2VarM49932z = gs1Var.m49932z();
        if (ye2VarM49932z == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Trying to start OMID session before creation.");
            return false;
        }
        C19070s.m92459y().mo55633d(ye2VarM49932z.m58208a());
        if (gs1Var.m49929w() == null) {
            return true;
        }
        gs1Var.m49929w().mo54430i("onSdkLoaded", new C20363a());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: l */
    public final void mo51704l() {
        try {
            String strM49879D = this.f59939b.m49879D();
            if (Objects.equals(strM49879D, "Google")) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Illegal argument specified for omid partner name.");
            } else if (TextUtils.isEmpty(strM49879D)) {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("Not starting OMID session. OM partner name has not been configured.");
            } else {
                as1 as1Var = this.f59941d;
                if (as1Var != null) {
                    as1Var.m46552v(strM49879D, false);
                }
            }
        } catch (NullPointerException e10) {
            C19070s.m92446l().m57511l(e10, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
        }
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: n */
    public final t70 mo51705n(String str) {
        return (t70) this.f59939b.m49877B().get(str);
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: q0 */
    public final boolean mo50644q0(InterfaceC19071a interfaceC19071a) {
        gt1 gt1Var;
        Object objM92463z0 = BinderC19072b.m92463z0(interfaceC19071a);
        if (!(objM92463z0 instanceof ViewGroup) || (gt1Var = this.f59940c) == null || !gt1Var.m49943e((ViewGroup) objM92463z0)) {
            return false;
        }
        this.f59939b.m49927u().mo54414Y0(new ww1(this, "_videoMediaView"));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: s */
    public final String mo51706s(String str) {
        return (String) this.f59939b.m49880E().get(str);
    }
}
