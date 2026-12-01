package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import p049ce.InterfaceC2177e;
import p049ce.InterfaceC2178f;
import p049ce.InterfaceC2184l;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface MediationInterstitialAdapter extends InterfaceC2178f {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, InterfaceC2184l interfaceC2184l, Bundle bundle, InterfaceC2177e interfaceC2177e, Bundle bundle2);

    void showInterstitial();
}
