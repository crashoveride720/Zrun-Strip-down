package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fk0 extends BinderC8945ew implements gk0 {
    /* JADX INFO: renamed from: a6 */
    public static gk0 m49325a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
        return iInterfaceQueryLocalInterface instanceof gk0 ? (gk0) iInterfaceQueryLocalInterface : new ek0(iBinder);
    }
}
