package com.google.android.gms.internal.ads;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.k0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9136k0 extends AbstractC8876d0 {

    /* JADX INFO: renamed from: e */
    public final boolean f51053e;

    /* JADX INFO: renamed from: f */
    public final C9658y f51054f;

    /* JADX INFO: renamed from: g */
    public final boolean f51055g;

    /* JADX INFO: renamed from: h */
    public final boolean f51056h;

    /* JADX INFO: renamed from: i */
    public final boolean f51057i;

    /* JADX INFO: renamed from: j */
    public final int f51058j;

    /* JADX INFO: renamed from: k */
    public final int f51059k;

    /* JADX INFO: renamed from: l */
    public final int f51060l;

    /* JADX INFO: renamed from: m */
    public final int f51061m;

    /* JADX INFO: renamed from: n */
    public final int f51062n;

    /* JADX INFO: renamed from: o */
    public final int f51063o;

    /* JADX INFO: renamed from: p */
    public final int f51064p;

    /* JADX INFO: renamed from: q */
    public final boolean f51065q;

    /* JADX INFO: renamed from: r */
    public final int f51066r;

    /* JADX INFO: renamed from: s */
    public final int f51067s;

    /* JADX INFO: renamed from: t */
    public final boolean f51068t;

    /* JADX INFO: renamed from: u */
    public final boolean f51069u;

    /* JADX INFO: renamed from: v */
    public final boolean f51070v;

    /* JADX INFO: renamed from: w */
    public final int f51071w;

    /* JADX INFO: renamed from: x */
    public final boolean f51072x;

    /* JADX INFO: renamed from: y */
    public final String f51073y;

    /* JADX WARN: Code duplicated, block: B:127:0x018c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0197  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:33:0x004d  */
    public C9136k0(int i10, C9691yw c9691yw, int i11, C9658y c9658y, int i12, String str, int i13, boolean z10) {
        boolean z11;
        boolean z12;
        int i14;
        int iM52090s;
        boolean z13;
        int i15;
        boolean z14;
        boolean z15;
        int i16;
        lv5 lv5Var;
        int i17;
        int i18;
        int i19;
        lv5 lv5Var2;
        int i20;
        int i21;
        int i22;
        super(i10, c9691yw, i11);
        this.f51054f = c9658y;
        int i23 = 1;
        int i24 = true != c9658y.f60007L ? 16 : 24;
        if (!z10 || (((i20 = (lv5Var2 = this.f45636d).f52288w) != -1 && i20 > c9658y.f51835a) || ((i21 = lv5Var2.f52289x) != -1 && i21 > c9658y.f51836b))) {
            z11 = false;
        } else {
            float f10 = lv5Var2.f52248A;
            if ((f10 == -1.0f || f10 <= c9658y.f51837c) && ((i22 = lv5Var2.f52275j) == -1 || i22 <= c9658y.f51838d)) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        this.f51053e = z11;
        if (!z10 || (((i17 = (lv5Var = this.f45636d).f52288w) != -1 && i17 < 0) || ((i18 = lv5Var.f52289x) != -1 && i18 < 0))) {
            z12 = false;
        } else {
            float f11 = lv5Var.f52248A;
            if ((f11 == -1.0f || f11 >= LlmConfig.TEMPERATURE_MIN) && ((i19 = lv5Var.f52275j) == -1 || i19 >= 0)) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        this.f51055g = z12;
        this.f51056h = kn5.m51867r(i12, false);
        lv5 lv5Var3 = this.f45636d;
        float f12 = lv5Var3.f52248A;
        this.f51057i = f12 != -1.0f && f12 >= 10.0f;
        this.f51058j = lv5Var3.f52275j;
        this.f51059k = lv5Var3.m52487c();
        int i25 = 0;
        while (true) {
            i14 = Integer.MAX_VALUE;
            if (i25 >= c9658y.f51849o.size()) {
                iM52090s = 0;
                i25 = Integer.MAX_VALUE;
                break;
            } else {
                iM52090s = C9173l0.m52090s(this.f45636d, (String) c9658y.f51849o.get(i25), false);
                if (iM52090s > 0) {
                    break;
                } else {
                    i25++;
                }
            }
        }
        this.f51061m = i25;
        this.f51062n = iM52090s;
        this.f51063o = C9173l0.m52091v(this.f45636d.f52271f, 0);
        int i26 = this.f45636d.f52271f;
        this.f51065q = i26 == 0 || (i26 & 1) != 0;
        this.f51066r = C9173l0.m52090s(this.f45636d, str, C9173l0.m52089r(str) == null);
        lv5 lv5Var4 = this.f45636d;
        String str2 = lv5Var4.f52281p;
        int i27 = i12 & 384;
        int i28 = 256;
        if (i27 == 256) {
            String strM48957g = ex5.m48957g(lv5Var4);
            str2 = strM48957g != null ? strM48957g : str2;
            i27 = 256;
        }
        for (int i29 = 0; i29 < c9658y.f51847m.size(); i29++) {
            if (str2 != null && str2.equals(c9658y.f51847m.get(i29))) {
                i14 = i29;
                break;
            }
        }
        this.f51060l = i14;
        this.f51064p = C9173l0.m52092w(this.f45636d, c9658y.f51848n);
        if (i27 == 128) {
            z13 = true;
            i28 = i27;
        } else if (i27 == 256) {
            z13 = true;
        } else {
            i28 = i27;
            z13 = false;
        }
        this.f51068t = z13;
        boolean z16 = i28 == 128;
        this.f51069u = z16;
        this.f51070v = (i12 & 64) == 64;
        this.f51073y = str2;
        if (str2 != null) {
            switch (str2) {
                case "video/dolby-vision":
                    i15 = 5;
                    break;
                case "video/av01":
                    i15 = 4;
                    break;
                case "video/hevc":
                    i15 = 3;
                    break;
                case "video/avc":
                    i15 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i15 = 2;
                    break;
                default:
                    i15 = 0;
                    break;
            }
        } else {
            i15 = 0;
        }
        this.f51071w = i15;
        if (z16) {
            y15 y15Var = this.f45636d.f52254G;
            y15 y15Var2 = y15.f60040h;
            if (y15Var == null || !((i16 = y15Var.f60043c) == 7 || i16 == 6)) {
                z14 = false;
            } else {
                z14 = true;
            }
        } else {
            z14 = false;
        }
        this.f51072x = z14;
        lv5 lv5Var5 = this.f45636d;
        if ((lv5Var5.f52271f & 16384) != 0) {
            i23 = 0;
        } else {
            C9658y c9658y2 = this.f51054f;
            if (!kn5.m51867r(i12, c9658y2.f60016U) || (!(z15 = this.f51053e) && !c9658y2.f60005J)) {
                i23 = 0;
            } else if (kn5.m51867r(i12, false) && this.f51055g && z15 && lv5Var5.f52275j != -1 && (i24 & i12) != 0) {
                i23 = 2;
            }
        }
        this.f51067s = i23;
    }

    /* JADX INFO: renamed from: h */
    public static int m51563h(C9136k0 c9136k0, C9136k0 c9136k1) {
        return y84.m58160f().mo57285d(c9136k0.f51056h, c9136k1.f51056h).mo57282a(Integer.valueOf(c9136k0.f51061m), Integer.valueOf(c9136k1.f51061m), hb4.m50298b().mo49166a()).mo57283b(c9136k0.f51062n, c9136k1.f51062n).mo57283b(c9136k0.f51063o, c9136k1.f51063o).mo57282a(Integer.valueOf(c9136k0.f51064p), Integer.valueOf(c9136k1.f51064p), hb4.m50298b().mo49166a()).mo57285d(c9136k0.f51065q, c9136k1.f51065q).mo57283b(c9136k0.f51066r, c9136k1.f51066r).mo57285d(c9136k0.f51057i, c9136k1.f51057i).mo57285d(c9136k0.f51053e, c9136k1.f51053e).mo57285d(c9136k0.f51055g, c9136k1.f51055g).mo57282a(Integer.valueOf(c9136k0.f51060l), Integer.valueOf(c9136k1.f51060l), hb4.m50298b().mo49166a()).mo57285d(c9136k0.f51068t, c9136k1.f51068t).mo57285d(c9136k0.f51070v, c9136k1.f51070v).mo57286e();
    }

    /* JADX INFO: renamed from: l */
    public static int m51564l(C9136k0 c9136k0, C9136k0 c9136k1) {
        hb4 hb4VarMo49166a = (c9136k0.f51053e && c9136k0.f51056h) ? C9173l0.f51741k : C9173l0.f51741k.mo49166a();
        y84 y84VarM58160f = y84.m58160f();
        boolean z10 = c9136k0.f51054f.f51831F;
        y84 y84VarMo57282a = y84VarM58160f.mo57285d(c9136k0.f51072x, c9136k1.f51072x).mo57282a(Integer.valueOf(c9136k0.f51059k), Integer.valueOf(c9136k1.f51059k), hb4VarMo49166a);
        if (c9136k0.f51068t && c9136k0.f51070v) {
            y84VarMo57282a = y84VarMo57282a.mo57283b(c9136k0.f51071w, c9136k1.f51071w);
        }
        return y84VarMo57282a.mo57285d(c9136k0.f51069u, c9136k1.f51069u).mo57282a(Integer.valueOf(c9136k0.f51058j), Integer.valueOf(c9136k1.f51058j), hb4VarMo49166a).mo57286e();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo45881a(AbstractC8876d0 abstractC8876d0) {
        C9136k0 c9136k0 = (C9136k0) abstractC8876d0;
        if (!Objects.equals(this.f51073y, c9136k0.f51073y)) {
            return false;
        }
        boolean z10 = this.f51054f.f60008M;
        return this.f51068t == c9136k0.f51068t && this.f51070v == c9136k0.f51070v;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: k */
    public final int mo45883k() {
        return this.f51067s;
    }
}
