package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z70 extends BinderC8945ew implements a80 {
    /* JADX INFO: renamed from: a6 */
    public static a80 m58553a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
        return iInterfaceQueryLocalInterface instanceof a80 ? (a80) iInterfaceQueryLocalInterface : new y70(iBinder);
    }
}
