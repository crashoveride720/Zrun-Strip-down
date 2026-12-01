package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p658ue.AbstractC19073c;
import p658ue.BinderC19072b;

/* JADX INFO: loaded from: classes4.dex */
public final class l90 extends AbstractC19073c {
    public l90() {
        super("com.google.android.gms.ads.NativeAdViewDelegateCreatorImpl");
    }

    @Override // p658ue.AbstractC19073c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo46295a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
        return iInterfaceQueryLocalInterface instanceof a80 ? (a80) iInterfaceQueryLocalInterface : new y70(iBinder);
    }

    /* JADX INFO: renamed from: c */
    public final x70 m52163c(Context context, FrameLayout frameLayout, FrameLayout frameLayout2) {
        try {
            IBinder iBinderMo46066U2 = ((a80) m92464b(context)).mo46066U2(BinderC19072b.m92462n1(context), BinderC19072b.m92462n1(frameLayout), BinderC19072b.m92462n1(frameLayout2), ModuleDescriptor.MODULE_VERSION);
            if (iBinderMo46066U2 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderMo46066U2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            return iInterfaceQueryLocalInterface instanceof x70 ? (x70) iInterfaceQueryLocalInterface : new v70(iBinderMo46066U2);
        } catch (RemoteException e10) {
            e = e10;
            C0195o.m908g("Could not create remote NativeAdViewDelegate.", e);
            return null;
        } catch (AbstractC19073c.a e11) {
            e = e11;
            C0195o.m908g("Could not create remote NativeAdViewDelegate.", e);
            return null;
        }
    }
}
