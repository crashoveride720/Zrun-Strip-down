package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class rk0 extends BinderC8945ew implements sk0 {
    /* JADX INFO: renamed from: a6 */
    public static sk0 m55141a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
        return iInterfaceQueryLocalInterface instanceof sk0 ? (sk0) iInterfaceQueryLocalInterface : new qk0(iBinder);
    }
}
