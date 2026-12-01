package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ug0 extends BinderC8945ew implements vg0 {
    /* JADX INFO: renamed from: a6 */
    public static vg0 m56590a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
        return iInterfaceQueryLocalInterface instanceof vg0 ? (vg0) iInterfaceQueryLocalInterface : new tg0(iBinder);
    }
}
