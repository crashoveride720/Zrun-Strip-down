package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C9098j extends AbstractC8876d0 implements Comparable {

    /* JADX INFO: renamed from: e */
    public final int f50173e;

    /* JADX INFO: renamed from: f */
    public final boolean f50174f;

    /* JADX INFO: renamed from: g */
    public final String f50175g;

    /* JADX INFO: renamed from: h */
    public final C9658y f50176h;

    /* JADX INFO: renamed from: i */
    public final boolean f50177i;

    /* JADX INFO: renamed from: j */
    public final int f50178j;

    /* JADX INFO: renamed from: k */
    public final int f50179k;

    /* JADX INFO: renamed from: l */
    public final int f50180l;

    /* JADX INFO: renamed from: m */
    public final int f50181m;

    /* JADX INFO: renamed from: n */
    public final boolean f50182n;

    /* JADX INFO: renamed from: o */
    public final int f50183o;

    /* JADX INFO: renamed from: p */
    public final int f50184p;

    /* JADX INFO: renamed from: q */
    public final boolean f50185q;

    /* JADX INFO: renamed from: r */
    public final int f50186r;

    /* JADX INFO: renamed from: s */
    public final int f50187s;

    /* JADX INFO: renamed from: t */
    public final int f50188t;

    /* JADX INFO: renamed from: u */
    public final int f50189u;

    /* JADX INFO: renamed from: v */
    public final boolean f50190v;

    /* JADX INFO: renamed from: w */
    public final boolean f50191w;

    /* JADX INFO: renamed from: x */
    public final boolean f50192x;

    public C9098j(int i10, C9691yw c9691yw, int i11, C9658y c9658y, int i12, boolean z10, i64 i64Var, int i13) {
        int i14;
        int iM52090s;
        int iHashCode;
        int iM52090s2;
        boolean z11;
        super(i10, c9691yw, i11);
        this.f50176h = c9658y;
        int i15 = 1;
        int i16 = true != c9658y.f60014S ? 16 : 24;
        this.f50175g = C9173l0.m52089r(this.f45636d.f52269d);
        this.f50177i = kn5.m51867r(i12, false);
        int i17 = 0;
        while (true) {
            i14 = Integer.MAX_VALUE;
            if (i17 >= c9658y.f51851q.size()) {
                iM52090s = 0;
                i17 = Integer.MAX_VALUE;
                break;
            } else {
                iM52090s = C9173l0.m52090s(this.f45636d, (String) c9658y.f51851q.get(i17), false);
                if (iM52090s > 0) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        this.f50179k = i17;
        this.f50178j = iM52090s;
        this.f50180l = C9173l0.m52091v(this.f45636d.f52271f, 0);
        this.f50181m = C9173l0.m52092w(this.f45636d, c9658y.f51852r);
        lv5 lv5Var = this.f45636d;
        int i18 = lv5Var.f52271f;
        this.f50182n = i18 == 0 || (i18 & 1) != 0;
        this.f50185q = 1 == (lv5Var.f52270e & 1);
        String str = lv5Var.f52281p;
        this.f50192x = str != null && ((iHashCode = str.hashCode()) == -2123537834 ? str.equals("audio/eac3-joc") : !(iHashCode == 187078297 ? !str.equals("audio/ac4") : !(iHashCode == 1504698186 && str.equals("audio/iamf"))));
        int i19 = lv5Var.f52256I;
        this.f50186r = i19;
        this.f50187s = lv5Var.f52258K;
        int i20 = lv5Var.f52275j;
        this.f50188t = i20;
        this.f50174f = (i20 == -1 || i20 <= c9658y.f51855u) && (i19 == -1 || i19 <= c9658y.f51854t) && i64Var.mo48098a(lv5Var);
        String str2 = m93.f52494a;
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(SystemInfoUtil.COMMA, -1);
        for (int i21 = 0; i21 < strArrSplit.length; i21++) {
            strArrSplit[i21] = m93.m52688I(strArrSplit[i21]);
        }
        int i22 = 0;
        while (true) {
            if (i22 >= strArrSplit.length) {
                iM52090s2 = 0;
                i22 = Integer.MAX_VALUE;
                break;
            } else {
                iM52090s2 = C9173l0.m52090s(this.f45636d, strArrSplit[i22], false);
                if (iM52090s2 > 0) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.f50183o = i22;
        this.f50184p = iM52090s2;
        for (int i23 = 0; i23 < c9658y.f51856v.size(); i23++) {
            String str3 = this.f45636d.f52281p;
            if (str3 != null && str3.equals(c9658y.f51856v.get(i23))) {
                i14 = i23;
                break;
            }
        }
        this.f50189u = i14;
        this.f50190v = (i12 & 384) == 128;
        this.f50191w = (i12 & 64) == 64;
        C9658y c9658y2 = this.f50176h;
        if (kn5.m51867r(i12, c9658y2.f60016U) && ((z11 = this.f50174f) || c9658y2.f60009N)) {
            int i24 = c9658y2.f51857w.f50606a;
            if (kn5.m51867r(i12, false) && z11 && this.f45636d.f52275j != -1 && ((c9658y2.f60018W || !z10) && (i16 & i12) != 0)) {
                i15 = 2;
            }
        } else {
            i15 = 0;
        }
        this.f50173e = i15;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo45881a(AbstractC8876d0 abstractC8876d0) {
        String str;
        int i10;
        C9098j c9098j = (C9098j) abstractC8876d0;
        boolean z10 = this.f50176h.f60012Q;
        lv5 lv5Var = this.f45636d;
        int i11 = lv5Var.f52256I;
        if (i11 == -1) {
            return false;
        }
        lv5 lv5Var2 = c9098j.f45636d;
        return i11 == lv5Var2.f52256I && (str = lv5Var.f52281p) != null && TextUtils.equals(str, lv5Var2.f52281p) && (i10 = lv5Var.f52258K) != -1 && i10 == lv5Var2.f52258K && this.f50190v == c9098j.f50190v && this.f50191w == c9098j.f50191w;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C9098j c9098j) {
        boolean z10 = this.f50174f;
        hb4 hb4VarMo49166a = (z10 && this.f50177i) ? C9173l0.f51741k : C9173l0.f51741k.mo49166a();
        y84 y84VarMo57282a = y84.m58160f().mo57285d(this.f50177i, c9098j.f50177i).mo57282a(Integer.valueOf(this.f50179k), Integer.valueOf(c9098j.f50179k), hb4.m50298b().mo49166a()).mo57283b(this.f50178j, c9098j.f50178j).mo57283b(this.f50180l, c9098j.f50180l).mo57282a(Integer.valueOf(this.f50181m), Integer.valueOf(c9098j.f50181m), hb4.m50298b().mo49166a()).mo57285d(this.f50185q, c9098j.f50185q).mo57285d(this.f50182n, c9098j.f50182n).mo57282a(Integer.valueOf(this.f50183o), Integer.valueOf(c9098j.f50183o), hb4.m50298b().mo49166a()).mo57283b(this.f50184p, c9098j.f50184p).mo57285d(z10, c9098j.f50174f).mo57282a(Integer.valueOf(this.f50189u), Integer.valueOf(c9098j.f50189u), hb4.m50298b().mo49166a());
        boolean z11 = this.f50176h.f51831F;
        y84 y84VarMo57282a2 = y84VarMo57282a.mo57285d(this.f50190v, c9098j.f50190v).mo57285d(this.f50191w, c9098j.f50191w).mo57285d(this.f50192x, c9098j.f50192x).mo57282a(Integer.valueOf(this.f50186r), Integer.valueOf(c9098j.f50186r), hb4VarMo49166a).mo57282a(Integer.valueOf(this.f50187s), Integer.valueOf(c9098j.f50187s), hb4VarMo49166a);
        if (Objects.equals(this.f50175g, c9098j.f50175g)) {
            y84VarMo57282a2 = y84VarMo57282a2.mo57282a(Integer.valueOf(this.f50188t), Integer.valueOf(c9098j.f50188t), hb4VarMo49166a);
        }
        return y84VarMo57282a2.mo57286e();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: k */
    public final int mo45883k() {
        return this.f50173e;
    }
}
