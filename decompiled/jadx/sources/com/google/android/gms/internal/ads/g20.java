package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum g20 implements p95 {
    AD_FORMAT_TYPE_UNSPECIFIED(0),
    BANNER(1),
    INTERSTITIAL(2),
    NATIVE_EXPRESS(3),
    NATIVE_CONTENT(4),
    NATIVE_APP_INSTALL(5),
    NATIVE_CUSTOM_TEMPLATE(6),
    DFP_BANNER(7),
    DFP_INTERSTITIAL(8),
    REWARD_BASED_VIDEO_AD(9),
    BANNER_SEARCH_ADS(10);


    /* JADX INFO: renamed from: m */
    public static final q95<g20> f48090m = new q95<g20>() { // from class: com.google.android.gms.internal.ads.g20.a
    };

    /* JADX INFO: renamed from: a */
    public final int f48092a;

    g20(int i10) {
        this.f48092a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static g20 m49552a(int i10) {
        switch (i10) {
            case 0:
                return AD_FORMAT_TYPE_UNSPECIFIED;
            case 1:
                return BANNER;
            case 2:
                return INTERSTITIAL;
            case 3:
                return NATIVE_EXPRESS;
            case 4:
                return NATIVE_CONTENT;
            case 5:
                return NATIVE_APP_INSTALL;
            case 6:
                return NATIVE_CUSTOM_TEMPLATE;
            case 7:
                return DFP_BANNER;
            case 8:
                return DFP_INTERSTITIAL;
            case 9:
                return REWARD_BASED_VIDEO_AD;
            case 10:
                return BANNER_SEARCH_ADS;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static r95 m49553b() {
        return h20.f49068a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f48092a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f48092a);
    }
}
