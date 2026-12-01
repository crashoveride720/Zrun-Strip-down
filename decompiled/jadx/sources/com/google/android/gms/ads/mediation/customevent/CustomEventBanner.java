package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import de.InterfaceC13064a;
import de.InterfaceC13065b;
import p049ce.InterfaceC2177e;
import p515od.C16756i;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface CustomEventBanner extends InterfaceC13064a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestBannerAd(Context context, InterfaceC13065b interfaceC13065b, String str, C16756i c16756i, InterfaceC2177e interfaceC2177e, Bundle bundle);
}
