package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class rv2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public no3 f55834a;

    /* JADX INFO: renamed from: b */
    public no3 f55835b;

    /* JADX INFO: renamed from: c */
    public boolean f55836c;

    /* JADX INFO: renamed from: d */
    public boolean f55837d;

    /* JADX INFO: renamed from: e */
    public final boolean f55838e = false;

    /* JADX INFO: renamed from: f */
    public final boolean f55839f;

    public rv2(no3 no3Var, no3 no3Var2, boolean z10, boolean z11, boolean z12) {
        this.f55834a = no3Var;
        this.f55835b = no3Var2;
        this.f55836c = z10;
        this.f55837d = z11;
        this.f55839f = z12;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024 A[DONT_INVERT] */
    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (this.f55838e) {
            return;
        }
        Bundle bundleM50615a = i63.m50615a(bundle, "pii");
        boolean z10 = this.f55839f;
        if (!z10) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43941i4)).booleanValue()) {
                if (this.f55834a.m53538c()) {
                    bundleM50615a.putString("paidv1_id_android", this.f55834a.m53536a());
                    bundleM50615a.putLong("paidv1_creation_time_android", this.f55834a.m53537b());
                }
            } else if (z10) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43976k4)).booleanValue()) {
                    if (this.f55834a.m53538c()) {
                        bundleM50615a.putString("paidv1_id_android", this.f55834a.m53536a());
                        bundleM50615a.putLong("paidv1_creation_time_android", this.f55834a.m53537b());
                    }
                }
            }
        } else if (z10) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43976k4)).booleanValue()) {
                if (this.f55834a.m53538c()) {
                    bundleM50615a.putString("paidv1_id_android", this.f55834a.m53536a());
                    bundleM50615a.putLong("paidv1_creation_time_android", this.f55834a.m53537b());
                }
            }
        }
        if (!z10) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43958j4)).booleanValue()) {
                if (this.f55835b.m53538c()) {
                    bundleM50615a.putString("paidv2_id_android", this.f55835b.m53536a());
                    bundleM50615a.putLong("paidv2_creation_time_android", this.f55835b.m53537b());
                }
                bundleM50615a.putBoolean("paidv2_pub_option_android", this.f55836c);
                bundleM50615a.putBoolean("paidv2_user_option_android", this.f55837d);
            } else if (z10) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43994l4)).booleanValue()) {
                    if (this.f55835b.m53538c()) {
                        bundleM50615a.putString("paidv2_id_android", this.f55835b.m53536a());
                        bundleM50615a.putLong("paidv2_creation_time_android", this.f55835b.m53537b());
                    }
                    bundleM50615a.putBoolean("paidv2_pub_option_android", this.f55836c);
                    bundleM50615a.putBoolean("paidv2_user_option_android", this.f55837d);
                }
            }
        } else if (z10) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43994l4)).booleanValue()) {
                if (this.f55835b.m53538c()) {
                    bundleM50615a.putString("paidv2_id_android", this.f55835b.m53536a());
                    bundleM50615a.putLong("paidv2_creation_time_android", this.f55835b.m53537b());
                }
                bundleM50615a.putBoolean("paidv2_pub_option_android", this.f55836c);
                bundleM50615a.putBoolean("paidv2_user_option_android", this.f55837d);
            }
        }
        if (bundleM50615a.isEmpty()) {
            return;
        }
        bundle.putBundle("pii", bundleM50615a);
    }

    public rv2(boolean z10) {
        this.f55839f = z10;
    }
}
