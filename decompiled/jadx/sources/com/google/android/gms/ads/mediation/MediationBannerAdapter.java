package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import p049ce.InterfaceC2177e;
import p049ce.InterfaceC2178f;
import p049ce.InterfaceC2181i;
import p515od.C16756i;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface MediationBannerAdapter extends InterfaceC2178f {
    View getBannerView();

    @Override // p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /* synthetic */ void onDestroy();

    @Override // p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /* synthetic */ void onPause();

    @Override // p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /* synthetic */ void onResume();

    void requestBannerAd(Context context, InterfaceC2181i interfaceC2181i, Bundle bundle, C16756i c16756i, InterfaceC2177e interfaceC2177e, Bundle bundle2);
}
