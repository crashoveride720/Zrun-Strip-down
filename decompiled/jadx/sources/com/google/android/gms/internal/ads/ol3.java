package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p658ue.BinderC19072b;

/* JADX INFO: loaded from: classes4.dex */
public final class ol3 {

    /* JADX INFO: renamed from: a */
    public final rl3 f53942a;

    /* JADX INFO: renamed from: b */
    public final boolean f53943b;

    public ol3(rl3 rl3Var) {
        this.f53942a = rl3Var;
        this.f53943b = rl3Var != null;
    }

    /* JADX INFO: renamed from: b */
    public static ol3 m53930b(Context context, String str, String str2) {
        rl3 pl3Var;
        try {
            try {
                try {
                    IBinder iBinderM45875d = DynamiteModule.m45866e(context, DynamiteModule.f42406b, ModuleDescriptor.MODULE_ID).m45875d("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderM45875d == null) {
                        pl3Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderM45875d.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        pl3Var = iInterfaceQueryLocalInterface instanceof rl3 ? (rl3) iInterfaceQueryLocalInterface : new pl3(iBinderM45875d);
                    }
                    pl3Var.mo54302O1(BinderC19072b.m92462n1(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new ol3(pl3Var);
                } catch (Exception e10) {
                    throw new vk3(e10);
                }
            } catch (RemoteException | vk3 | NullPointerException | SecurityException unused) {
                Log.d("GASS", "Cannot dynamite load clearcut");
                return new ol3(new sl3());
            }
        } catch (Exception e11) {
            throw new vk3(e11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static ol3 m53931c() {
        sl3 sl3Var = new sl3();
        Log.d("GASS", "Clearcut logging disabled");
        return new ol3(sl3Var);
    }

    /* JADX INFO: renamed from: a */
    public final nl3 m53932a(byte[] bArr) {
        return new nl3(this, bArr, null);
    }
}
