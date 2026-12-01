package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.bt1;
import com.google.android.gms.internal.ads.c33;
import com.google.android.gms.internal.ads.c42;
import com.google.android.gms.internal.ads.c80;
import com.google.android.gms.internal.ads.dk0;
import com.google.android.gms.internal.ads.en0;
import com.google.android.gms.internal.ads.gp0;
import com.google.android.gms.internal.ads.hc0;
import com.google.android.gms.internal.ads.jc0;
import com.google.android.gms.internal.ads.l13;
import com.google.android.gms.internal.ads.ly0;
import com.google.android.gms.internal.ads.mg0;
import com.google.android.gms.internal.ads.pm0;
import com.google.android.gms.internal.ads.s43;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.vl2;
import com.google.android.gms.internal.ads.vz2;
import com.google.android.gms.internal.ads.x70;
import com.google.android.gms.internal.ads.zs1;
import java.util.HashMap;
import p657ud.BinderC19069r;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19396l1;
import p680vd.InterfaceC19360f1;
import p680vd.InterfaceC19425q0;
import p680vd.InterfaceC19433r2;
import p680vd.InterfaceC19449u0;
import p680vd.InterfaceC19462w1;
import p756yd.BinderC20627d;
import p756yd.BinderC20634g0;
import p756yd.BinderC20635h;
import p756yd.BinderC20636h0;
import p756yd.BinderC20639j;
import p756yd.BinderC20641k;

/* JADX INFO: loaded from: classes3.dex */
public class ClientApi extends AbstractBinderC19396l1 {
    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: I2 */
    public final uj0 mo45544I2(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) {
        return ly0.m52539i((Context) BinderC19072b.m92463z0(interfaceC19071a), mg0Var, i10).mo46758D();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: L4 */
    public final InterfaceC19449u0 mo45545L4(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, mg0 mg0Var, int i10) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        c33 c33VarMo46783w = ly0.m52539i(context, mg0Var, i10).mo46783w();
        c33VarMo46783w.mo47569b(context);
        c33VarMo46783w.mo47568a(zzrVar);
        c33VarMo46783w.mo47567F(str);
        return c33VarMo46783w.mo47570k().mo48036k();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: M3 */
    public final c80 mo45546M3(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2, InterfaceC19071a interfaceC19071a3) {
        return new zs1((View) BinderC19072b.m92463z0(interfaceC19071a), (HashMap) BinderC19072b.m92463z0(interfaceC19071a2), (HashMap) BinderC19072b.m92463z0(interfaceC19071a3));
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: R5 */
    public final InterfaceC19360f1 mo45547R5(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) {
        return ly0.m52539i((Context) BinderC19072b.m92463z0(interfaceC19071a), mg0Var, i10).mo46775n();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: S3 */
    public final InterfaceC19449u0 mo45548S3(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, mg0 mg0Var, int i10) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        l13 l13VarMo46779r = ly0.m52539i(context, mg0Var, i10).mo46779r();
        l13VarMo46779r.mo51575b(context);
        l13VarMo46779r.mo51574a(zzrVar);
        l13VarMo46779r.mo51573F(str);
        return l13VarMo46779r.mo51576k().mo52110k();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: W1 */
    public final en0 mo45549W1(InterfaceC19071a interfaceC19071a, String str, mg0 mg0Var, int i10) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        s43 s43VarMo46786z = ly0.m52539i(context, mg0Var, i10).mo46786z();
        s43VarMo46786z.mo47501a(context);
        s43VarMo46786z.mo47503o(str);
        return s43VarMo46786z.mo47502k().mo48009p();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: X2 */
    public final jc0 mo45550X2(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10, hc0 hc0Var) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        c42 c42VarMo46765b = ly0.m52539i(context, mg0Var, i10).mo46765b();
        c42VarMo46765b.mo47608a(context);
        c42VarMo46765b.mo47609b(hc0Var);
        return c42VarMo46765b.mo47610k().mo48052p();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: Y */
    public final pm0 mo45551Y(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        s43 s43VarMo46786z = ly0.m52539i(context, mg0Var, i10).mo46786z();
        s43VarMo46786z.mo47501a(context);
        return s43VarMo46786z.mo47502k().mo48008k();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: Y2 */
    public final InterfaceC19462w1 mo45552Y2(InterfaceC19071a interfaceC19071a, int i10) {
        return ly0.m52539i((Context) BinderC19072b.m92463z0(interfaceC19071a), null, i10).mo46774m();
    }

    @Override // p680vd.InterfaceC19402m1
    @Deprecated
    /* JADX INFO: renamed from: Y3 */
    public final InterfaceC19449u0 mo45553Y3(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, int i10) {
        return new BinderC19069r((Context) BinderC19072b.m92463z0(interfaceC19071a), zzrVar, str, new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, i10, true, false));
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: d3 */
    public final x70 mo45554d3(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2) {
        return new bt1((FrameLayout) BinderC19072b.m92463z0(interfaceC19071a), (FrameLayout) BinderC19072b.m92463z0(interfaceC19071a2), ModuleDescriptor.MODULE_VERSION);
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: i5 */
    public final InterfaceC19449u0 mo45555i5(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, mg0 mg0Var, int i10) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        vz2 vz2VarMo46781t = ly0.m52539i(context, mg0Var, i10).mo46781t();
        vz2VarMo46781t.mo49008o(str);
        vz2VarMo46781t.mo49006a(context);
        return vz2VarMo46781t.mo49007k().mo49528k();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: m2 */
    public final gp0 mo45556m2(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) {
        return ly0.m52539i((Context) BinderC19072b.m92463z0(interfaceC19071a), mg0Var, i10).mo46756B();
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: m4 */
    public final InterfaceC19425q0 mo45557m4(InterfaceC19071a interfaceC19071a, String str, mg0 mg0Var, int i10) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        return new vl2(ly0.m52539i(context, mg0Var, i10), context, str);
    }

    @Override // p680vd.InterfaceC19402m1
    /* JADX INFO: renamed from: r3 */
    public final InterfaceC19433r2 mo45558r3(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) {
        return ly0.m52539i((Context) BinderC19072b.m92463z0(interfaceC19071a), mg0Var, i10).mo46767d();
    }

    @Override // p680vd.InterfaceC19402m1
    public final dk0 zzf(InterfaceC19071a interfaceC19071a) {
        Activity activity = (Activity) BinderC19072b.m92463z0(interfaceC19071a);
        AdOverlayInfoParcel adOverlayInfoParcelZza = AdOverlayInfoParcel.zza(activity.getIntent());
        if (adOverlayInfoParcelZza == null) {
            return new BinderC20636h0(activity);
        }
        int i10 = adOverlayInfoParcelZza.zzk;
        if (i10 == 1) {
            return new BinderC20634g0(activity);
        }
        if (i10 == 2) {
            return new BinderC20639j(activity);
        }
        if (i10 == 3) {
            return new BinderC20641k(activity);
        }
        if (i10 != 4) {
            return i10 != 5 ? new BinderC20636h0(activity) : new BinderC20635h(activity);
        }
        return new BinderC20627d(activity, adOverlayInfoParcelZza);
    }
}
