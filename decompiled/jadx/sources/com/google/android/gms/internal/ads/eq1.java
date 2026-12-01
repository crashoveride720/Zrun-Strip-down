package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class eq1 implements re1, km1 {

    /* JADX INFO: renamed from: a */
    public final qo0 f47072a;

    /* JADX INFO: renamed from: b */
    public final Context f47073b;

    /* JADX INFO: renamed from: c */
    public final to0 f47074c;

    /* JADX INFO: renamed from: d */
    public final View f47075d;

    /* JADX INFO: renamed from: e */
    public String f47076e;

    /* JADX INFO: renamed from: f */
    public final EnumC9620wz f47077f;

    /* JADX INFO: renamed from: g */
    public final z43 f47078g;

    public eq1(qo0 qo0Var, Context context, to0 to0Var, View view, EnumC9620wz enumC9620wz, z43 z43Var) {
        this.f47072a = qo0Var;
        this.f47073b = context;
        this.f47074c = to0Var;
        this.f47075d = view;
        this.f47077f = enumC9620wz;
        this.f47078g = z43Var;
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: G0 */
    public final void mo47614G0() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: H */
    public final void mo47615H(mm0 mm0Var, String str, String str2) {
        to0 to0Var = this.f47074c;
        Context context = this.f47073b;
        if (to0Var.m56283b(context) && this.f47078g.f60720I0) {
            try {
                to0Var.m56297p(context, to0Var.m56292k(context), this.f47072a.m54757e(), mm0Var.mo51404k(), mm0Var.mo51405p());
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m908g("Remote Exception to get reward item.", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.km1
    /* JADX INFO: renamed from: H0 */
    public final void mo48665H0() {
        EnumC9620wz enumC9620wz = this.f47077f;
        if (enumC9620wz != EnumC9620wz.APP_OPEN && this.f47078g.f60720I0) {
            String strM56288g = this.f47074c.m56288g(this.f47073b);
            this.f47076e = strM56288g;
            this.f47076e = String.valueOf(strM56288g).concat(enumC9620wz == EnumC9620wz.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial");
        }
    }

    @Override // com.google.android.gms.internal.ads.km1
    /* JADX INFO: renamed from: e */
    public final void mo48667e() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: i */
    public final void mo47625i() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: k */
    public final void mo47627k() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: o */
    public final void mo47629o() {
        if (this.f47078g.f60720I0) {
            View view = this.f47075d;
            if (view != null && this.f47076e != null) {
                this.f47074c.m56289h(view.getContext(), this.f47076e);
            }
            this.f47072a.m54756a(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: t */
    public final void mo47631t() {
        if (this.f47078g.f60720I0) {
            this.f47072a.m54756a(false);
        }
    }
}
