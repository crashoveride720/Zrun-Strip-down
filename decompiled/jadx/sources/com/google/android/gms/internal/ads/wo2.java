package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.common.internal.C8690k;
import java.util.ArrayList;
import p447l1.C15613h;

/* JADX INFO: loaded from: classes4.dex */
public final class wo2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final zzr f59193a;

    /* JADX INFO: renamed from: b */
    public final String f59194b;

    /* JADX INFO: renamed from: c */
    public final boolean f59195c;

    /* JADX INFO: renamed from: d */
    public final String f59196d;

    /* JADX INFO: renamed from: e */
    public final float f59197e;

    /* JADX INFO: renamed from: f */
    public final int f59198f;

    /* JADX INFO: renamed from: g */
    public final int f59199g;

    /* JADX INFO: renamed from: h */
    public final String f59200h;

    /* JADX INFO: renamed from: i */
    public final int f59201i;

    /* JADX INFO: renamed from: j */
    public final boolean f59202j;

    /* JADX INFO: renamed from: k */
    public final C15613h f59203k;

    /* JADX INFO: renamed from: l */
    public final oo2 f59204l;

    public wo2(zzr zzrVar, String str, boolean z10, String str2, float f10, int i10, int i11, String str3, int i12, boolean z11, C15613h c15613h, oo2 oo2Var) {
        C8690k.m45798j(zzrVar, "the adSize must not be null");
        this.f59193a = zzrVar;
        this.f59194b = str;
        this.f59195c = z10;
        this.f59196d = str2;
        this.f59197e = f10;
        this.f59198f = i10;
        this.f59199g = i11;
        this.f59200h = str3;
        this.f59201i = i12;
        this.f59202j = z11;
        this.f59203k = c15613h;
        this.f59204l = oo2Var;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        zzr zzrVar = this.f59193a;
        Bundle bundle = (Bundle) obj;
        int i10 = zzrVar.zze;
        i63.m50616b(bundle, "smart_w", "full", i10 == -1);
        int i11 = zzrVar.zzb;
        i63.m50616b(bundle, "smart_h", "auto", i11 == -2);
        i63.m50618d(bundle, "ene", true, zzrVar.zzj);
        i63.m50616b(bundle, "rafmt", "102", zzrVar.zzm);
        i63.m50616b(bundle, "rafmt", "108", zzrVar.zzp);
        i63.m50616b(bundle, "rafmt", "103", zzrVar.zzn);
        i63.m50616b(bundle, "rafmt", "105", zzrVar.zzo);
        i63.m50618d(bundle, "inline_adaptive_slot", true, this.f59202j);
        i63.m50618d(bundle, "interscroller_slot", true, zzrVar.zzo);
        i63.m50619e(bundle, "format", this.f59194b);
        i63.m50616b(bundle, "fluid", "height", this.f59195c);
        String str = this.f59196d;
        i63.m50616b(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.f59197e);
        bundle.putInt("sw", this.f59198f);
        bundle.putInt("sh", this.f59199g);
        String str2 = this.f59200h;
        i63.m50616b(bundle, "sc", str2, true ^ TextUtils.isEmpty(str2));
        int i12 = this.f59201i;
        if (i12 != -1) {
            bundle.putInt("u_mso", i12);
        }
        C15613h c15613h = this.f59203k;
        if (c15613h != null) {
            bundle.putInt("sam_t", c15613h.f83545b);
            bundle.putInt("sam_b", c15613h.f83547d);
            bundle.putInt("sam_l", c15613h.f83544a);
            bundle.putInt("sam_r", c15613h.f83546c);
        }
        oo2 oo2Var = this.f59204l;
        if (oo2Var != null) {
            bundle.putInt("rc_tl", oo2Var.f53996a);
            bundle.putInt("rc_tr", oo2Var.f53997b);
            bundle.putInt("rc_bl", oo2Var.f53998c);
            bundle.putInt("rc_br", oo2Var.f53999d);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i11);
            bundle2.putInt("width", i10);
            bundle2.putBoolean("is_fluid_height", zzrVar.zzi);
            arrayList.add(bundle2);
        } else {
            for (zzr zzrVar2 : zzrVarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzrVar2.zzi);
                bundle3.putInt("height", zzrVar2.zzb);
                bundle3.putInt("width", zzrVar2.zze);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
