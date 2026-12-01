package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class kq2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final int f51526a;

    /* JADX INFO: renamed from: b */
    public final boolean f51527b;

    /* JADX INFO: renamed from: c */
    public final boolean f51528c;

    /* JADX INFO: renamed from: d */
    public final int f51529d;

    /* JADX INFO: renamed from: e */
    public final int f51530e;

    /* JADX INFO: renamed from: f */
    public final int f51531f;

    /* JADX INFO: renamed from: g */
    public final int f51532g;

    /* JADX INFO: renamed from: h */
    public final int f51533h;

    /* JADX INFO: renamed from: i */
    public final float f51534i;

    /* JADX INFO: renamed from: j */
    public final boolean f51535j;

    /* JADX INFO: renamed from: k */
    public final boolean f51536k;

    public kq2(int i10, boolean z10, boolean z11, int i11, int i12, int i13, int i14, int i15, float f10, boolean z12, boolean z13) {
        this.f51526a = i10;
        this.f51527b = z10;
        this.f51528c = z11;
        this.f51529d = i11;
        this.f51530e = i12;
        this.f51531f = i13;
        this.f51532g = i14;
        this.f51533h = i15;
        this.f51534i = f10;
        this.f51535j = z12;
        this.f51536k = z13;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43601Oc)).booleanValue()) {
            bundle.putInt("muv_min", this.f51530e);
            bundle.putInt("muv_max", this.f51531f);
        }
        bundle.putFloat("android_app_volume", this.f51534i);
        bundle.putBoolean("android_app_muted", this.f51535j);
        if (this.f51536k) {
            return;
        }
        bundle.putInt("am", this.f51526a);
        bundle.putBoolean("ma", this.f51527b);
        bundle.putBoolean(DimenAttr.DIMEN_TYPE_SP, this.f51528c);
        bundle.putInt("muv", this.f51529d);
        bundle.putInt("rm", this.f51532g);
        bundle.putInt("riv", this.f51533h);
    }
}
