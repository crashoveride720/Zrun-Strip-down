package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class ok0 extends BinderC8945ew implements pk0 {
    /* JADX INFO: renamed from: a6 */
    public static pk0 m53909a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener");
        return iInterfaceQueryLocalInterface instanceof pk0 ? (pk0) iInterfaceQueryLocalInterface : new nk0(iBinder);
    }
}
