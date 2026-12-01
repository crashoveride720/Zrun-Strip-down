package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class yj0 extends BinderC8945ew implements zj0 {
    /* JADX INFO: renamed from: a6 */
    public static zj0 m58260a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
        return iInterfaceQueryLocalInterface instanceof zj0 ? (zj0) iInterfaceQueryLocalInterface : new vj0(iBinder);
    }
}
