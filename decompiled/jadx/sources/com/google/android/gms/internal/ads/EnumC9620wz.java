package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wz */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC9620wz implements p95 {
    AD_INITIATER_UNSPECIFIED(0),
    BANNER(1),
    DFP_BANNER(2),
    INTERSTITIAL(3),
    DFP_INTERSTITIAL(4),
    NATIVE_EXPRESS(5),
    AD_LOADER(6),
    REWARD_BASED_VIDEO_AD(7),
    BANNER_SEARCH_ADS(8),
    GOOGLE_MOBILE_ADS_SDK_ADAPTER(9),
    APP_OPEN(10),
    REWARDED_INTERSTITIAL(11);


    /* JADX INFO: renamed from: n */
    public static final q95<EnumC9620wz> f59438n = new q95<EnumC9620wz>() { // from class: com.google.android.gms.internal.ads.wz.a
    };

    /* JADX INFO: renamed from: a */
    public final int f59440a;

    EnumC9620wz(int i10) {
        this.f59440a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC9620wz m57647a(int i10) {
        switch (i10) {
            case 0:
                return AD_INITIATER_UNSPECIFIED;
            case 1:
                return BANNER;
            case 2:
                return DFP_BANNER;
            case 3:
                return INTERSTITIAL;
            case 4:
                return DFP_INTERSTITIAL;
            case 5:
                return NATIVE_EXPRESS;
            case 6:
                return AD_LOADER;
            case 7:
                return REWARD_BASED_VIDEO_AD;
            case 8:
                return BANNER_SEARCH_ADS;
            case 9:
                return GOOGLE_MOBILE_ADS_SDK_ADAPTER;
            case 10:
                return APP_OPEN;
            case 11:
                return REWARDED_INTERSTITIAL;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static r95 m57648b() {
        return C9657xz.f59980a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f59440a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f59440a);
    }
}
