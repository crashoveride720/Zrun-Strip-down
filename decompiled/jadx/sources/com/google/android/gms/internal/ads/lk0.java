package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class lk0 extends BinderC8945ew implements mk0 {
    /* JADX INFO: renamed from: a6 */
    public static mk0 m52328a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
        return iInterfaceQueryLocalInterface instanceof mk0 ? (mk0) iInterfaceQueryLocalInterface : new kk0(iBinder);
    }
}
