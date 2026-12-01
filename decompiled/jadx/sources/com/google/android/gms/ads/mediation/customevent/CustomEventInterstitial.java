package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import de.InterfaceC13064a;
import de.InterfaceC13066c;
import p049ce.InterfaceC2177e;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface CustomEventInterstitial extends InterfaceC13064a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, InterfaceC13066c interfaceC13066c, String str, InterfaceC2177e interfaceC2177e, Bundle bundle);

    void showInterstitial();
}
