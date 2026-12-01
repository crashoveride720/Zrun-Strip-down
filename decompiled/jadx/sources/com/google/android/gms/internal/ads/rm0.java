package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class rm0 extends BinderC8945ew implements sm0 {
    /* JADX INFO: renamed from: a6 */
    public static sm0 m55150a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof sm0 ? (sm0) iInterfaceQueryLocalInterface : new qm0(iBinder);
    }
}
