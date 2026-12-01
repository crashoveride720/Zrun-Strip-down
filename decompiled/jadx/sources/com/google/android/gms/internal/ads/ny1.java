package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ny1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f53578a;

    public ny1(bi5 bi5Var) {
        this.f53578a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static ny1 m53666a(bi5 bi5Var) {
        return new ny1(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        EnumC9620wz enumC9620wz = ((he1) this.f53578a).m50317a().f56839p.f48157a == 3 ? EnumC9620wz.REWARDED_INTERSTITIAL : EnumC9620wz.REWARD_BASED_VIDEO_AD;
        ai5.m46273b(enumC9620wz);
        return enumC9620wz;
    }
}
