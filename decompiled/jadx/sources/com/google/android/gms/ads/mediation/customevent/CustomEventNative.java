package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import de.InterfaceC13064a;
import de.InterfaceC13067d;
import p049ce.InterfaceC2188p;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface CustomEventNative extends InterfaceC13064a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestNativeAd(Context context, InterfaceC13067d interfaceC13067d, String str, InterfaceC2188p interfaceC2188p, Bundle bundle);
}
