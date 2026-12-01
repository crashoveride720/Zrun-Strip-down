package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f34 extends BinderC8945ew implements g34 {
    /* JADX INFO: renamed from: a6 */
    public static g34 m49049a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.lmd.protocol.ILmdOverlayService");
        return iInterfaceQueryLocalInterface instanceof g34 ? (g34) iInterfaceQueryLocalInterface : new d34(iBinder);
    }
}
