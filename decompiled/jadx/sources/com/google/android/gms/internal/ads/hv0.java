package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class hv0 extends nr0 {

    /* JADX INFO: renamed from: c */
    public final js0 f49498c;

    /* JADX INFO: renamed from: d */
    public iv0 f49499d;

    /* JADX INFO: renamed from: e */
    public Uri f49500e;

    /* JADX INFO: renamed from: f */
    public mr0 f49501f;

    /* JADX INFO: renamed from: g */
    public boolean f49502g;

    /* JADX INFO: renamed from: h */
    public int f49503h;

    public hv0(Context context, js0 js0Var) {
        super(context);
        this.f49503h = 1;
        this.f49502g = false;
        this.f49498c = js0Var;
        js0Var.m51468a(this);
    }

    /* JADX INFO: renamed from: F */
    private final boolean m50450F() {
        int i10 = this.f49503h;
        return (i10 == 1 || i10 == 2 || this.f49499d == null) ? false : true;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m50451C() {
        mr0 mr0Var = this.f49501f;
        if (mr0Var != null) {
            mr0Var.mo53083p();
        }
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m50452D() {
        mr0 mr0Var = this.f49501f;
        if (mr0Var != null) {
            if (!this.f49502g) {
                mr0Var.mo53075J0();
                this.f49502g = true;
            }
            this.f49501f.zzc();
        }
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m50453E() {
        mr0 mr0Var = this.f49501f;
        if (mr0Var != null) {
            mr0Var.mo53081j();
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m50454G(int i10) {
        if (i10 == 4) {
            this.f49498c.m51472e();
            this.f53472b.m53103d();
        } else if (this.f49503h == 4) {
            this.f49498c.m51473f();
            this.f53472b.m53104e();
        }
        this.f49503h = i10;
    }

    @Override // com.google.android.gms.internal.ads.nr0, com.google.android.gms.internal.ads.ls0
    /* JADX INFO: renamed from: N0 */
    public final void mo47293N0() {
        if (this.f49499d != null) {
            this.f53472b.m53102c();
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: g */
    public final String mo47314g() {
        return "ImmersivePlayer";
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: h */
    public final void mo47315h(mr0 mr0Var) {
        this.f49501f = mr0Var;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: i */
    public final void mo47316i(String str) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            this.f49500e = uri;
            this.f49499d = new iv0(uri.toString());
            m50454G(3);
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.gv0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48821a.m50451C();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: j */
    public final void mo47317j() {
        C21183m1.m98902k("AdImmersivePlayerView stop");
        iv0 iv0Var = this.f49499d;
        if (iv0Var != null) {
            iv0Var.m50922d();
            this.f49499d = null;
            m50454G(1);
        }
        this.f49498c.m51470c();
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: k */
    public final void mo47318k() {
        C21183m1.m98902k("AdImmersivePlayerView play");
        if (m50450F()) {
            this.f49499d.m50920b();
            m50454G(4);
            this.f53471a.m47913a();
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ev0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f47145a.m50452D();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: l */
    public final void mo47319l() {
        C21183m1.m98902k("AdImmersivePlayerView pause");
        if (m50450F() && this.f49499d.m50919a()) {
            this.f49499d.m50921c();
            m50454G(5);
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.fv0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f47749a.m50453E();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: m */
    public final int mo47320m() {
        return m50450F() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: n */
    public final int mo47321n() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: o */
    public final void mo47322o(int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 27);
        sb2.append("AdImmersivePlayerView seek ");
        sb2.append(i10);
        C21183m1.m98902k(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: p */
    public final void mo47323p(float f10, float f11) {
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: q */
    public final int mo47324q() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: r */
    public final int mo47325r() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: s */
    public final long mo47326s() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: t */
    public final long mo47327t() {
        return 0L;
    }

    @Override // android.view.View
    public final String toString() {
        String name = hv0.class.getName();
        String hexString = Integer.toHexString(hashCode());
        StringBuilder sb2 = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
        sb2.append(name);
        sb2.append("@");
        sb2.append(hexString);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: u */
    public final long mo47328u() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: v */
    public final int mo47329v() {
        return m50450F() ? 0 : -1;
    }
}
