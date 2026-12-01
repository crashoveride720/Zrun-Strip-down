package p680vd;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.ak0;
import com.google.android.gms.internal.ads.cl0;
import com.google.android.gms.internal.ads.dk0;
import com.google.android.gms.internal.ads.en0;
import com.google.android.gms.internal.ads.gp0;
import com.google.android.gms.internal.ads.l90;
import com.google.android.gms.internal.ads.mg0;
import com.google.android.gms.internal.ads.n90;
import com.google.android.gms.internal.ads.qn0;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.x70;
import com.umeng.ccg.C11902a;

/* JADX INFO: renamed from: vd.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C19454v {

    /* JADX INFO: renamed from: a */
    public final C19435r4 f97894a;

    /* JADX INFO: renamed from: b */
    public final C19423p4 f97895b;

    /* JADX INFO: renamed from: c */
    public final C19464w3 f97896c;

    /* JADX INFO: renamed from: d */
    public final l90 f97897d;

    /* JADX INFO: renamed from: e */
    public final ak0 f97898e;

    /* JADX INFO: renamed from: f */
    public cl0 f97899f;

    /* JADX INFO: renamed from: g */
    public final C19441s4 f97900g;

    public C19454v(C19435r4 c19435r4, C19423p4 c19423p4, C19464w3 c19464w3, l90 l90Var, qn0 qn0Var, ak0 ak0Var, n90 n90Var, C19441s4 c19441s4) {
        this.f97894a = c19435r4;
        this.f97895b = c19423p4;
        this.f97896c = c19464w3;
        this.f97897d = l90Var;
        this.f97898e = ak0Var;
        this.f97900g = c19441s4;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m93595k(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(C11902a.f67838w, "no_ads_fallback");
        bundle.putString("flow", str);
        C19466x.m93622a().m871t(context, C19466x.m93628g().afmaVersion, "gmob-apps", bundle, true);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC19449u0 m93596a(Context context, zzr zzrVar, String str, mg0 mg0Var) {
        return (InterfaceC19449u0) new C19394l(this, context, zzrVar, str, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC19449u0 m93597b(Context context, zzr zzrVar, String str, mg0 mg0Var) {
        return (InterfaceC19449u0) new C19400m(this, context, zzrVar, str, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC19425q0 m93598c(Context context, String str, mg0 mg0Var) {
        return (InterfaceC19425q0) new C19412o(this, context, str, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC19360f1 m93599d(Context context, mg0 mg0Var) {
        return (InterfaceC19360f1) new C19424q(this, context, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: e */
    public final x70 m93600e(Context context, FrameLayout frameLayout, FrameLayout frameLayout2) {
        return (x70) new C19448u(this, frameLayout, frameLayout2, context).m93616d(context, false);
    }

    /* JADX INFO: renamed from: f */
    public final en0 m93601f(Context context, String str, mg0 mg0Var) {
        return (en0) new C19333b(this, context, str, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: g */
    public final dk0 m93602g(Activity activity) {
        C19346d c19346d = new C19346d(this, activity);
        Intent intent = activity.getIntent();
        boolean booleanExtra = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            booleanExtra = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            C0195o.m904c("useClientJar flag not found in activity intent extras.");
        }
        return (dk0) c19346d.m93616d(activity, booleanExtra);
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC19433r2 m93603h(Context context, mg0 mg0Var) {
        return (InterfaceC19433r2) new C19358f(this, context, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: i */
    public final gp0 m93604i(Context context, mg0 mg0Var) {
        return (gp0) new C19370h(this, context, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: j */
    public final uj0 m93605j(Context context, mg0 mg0Var) {
        return (uj0) new C19382j(this, context, mg0Var).m93616d(context, false);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C19435r4 m93606l() {
        return this.f97894a;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C19423p4 m93607m() {
        return this.f97895b;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C19464w3 m93608n() {
        return this.f97896c;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l90 m93609o() {
        return this.f97897d;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ak0 m93610p() {
        return this.f97898e;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ cl0 m93611q() {
        return this.f97899f;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m93612r(cl0 cl0Var) {
        this.f97899f = cl0Var;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C19441s4 m93613s() {
        return this.f97900g;
    }
}
