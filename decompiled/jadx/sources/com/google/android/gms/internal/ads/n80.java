package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n80 extends BinderC8945ew implements o80 {
    /* JADX INFO: renamed from: a6 */
    public static o80 m53310a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
        return iInterfaceQueryLocalInterface instanceof o80 ? (o80) iInterfaceQueryLocalInterface : new m80(iBinder);
    }
}
