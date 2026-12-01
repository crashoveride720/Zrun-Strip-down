package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a90 extends BinderC8945ew implements b90 {
    /* JADX INFO: renamed from: a6 */
    public static b90 m46109a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
        return iInterfaceQueryLocalInterface instanceof b90 ? (b90) iInterfaceQueryLocalInterface : new z80(iBinder);
    }
}
