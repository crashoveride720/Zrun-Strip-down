package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import p049ce.InterfaceC2178f;
import p049ce.InterfaceC2186n;
import p049ce.InterfaceC2188p;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface MediationNativeAdapter extends InterfaceC2178f {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestNativeAd(Context context, InterfaceC2186n interfaceC2186n, Bundle bundle, InterfaceC2188p interfaceC2188p, Bundle bundle2);
}
