package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import p658ue.AbstractC19073c;

/* JADX INFO: loaded from: classes4.dex */
public final class n90 extends AbstractC19073c {
    public n90() {
        super("com.google.android.gms.ads.NativeAdViewHolderDelegateCreatorImpl");
    }

    @Override // p658ue.AbstractC19073c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo46295a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegateCreator");
        return iInterfaceQueryLocalInterface instanceof d80 ? (d80) iInterfaceQueryLocalInterface : new d80(iBinder);
    }
}
