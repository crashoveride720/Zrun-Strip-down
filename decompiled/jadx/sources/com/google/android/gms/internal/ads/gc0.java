package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gc0 extends BinderC8945ew implements hc0 {
    /* JADX INFO: renamed from: a6 */
    public static hc0 m49688a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
        return iInterfaceQueryLocalInterface instanceof hc0 ? (hc0) iInterfaceQueryLocalInterface : new fc0(iBinder);
    }
}
