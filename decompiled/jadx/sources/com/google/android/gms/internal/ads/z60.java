package com.google.android.gms.internal.ads;

import ae.C0195o;
import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class z60 {

    /* JADX INFO: renamed from: a */
    public final Context f60828a;

    public z60(Context context) {
        this.f60828a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m58542a(gl0 gl0Var) {
        try {
            ((a70) C0199s.m915a(this.f60828a, "com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy", new InterfaceC0197q() { // from class: com.google.android.gms.internal.ads.y60
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                    return iInterfaceQueryLocalInterface instanceof a70 ? (a70) iInterfaceQueryLocalInterface : new a70(iBinder);
                }
            })).m46054R1(gl0Var);
        } catch (C0198r e10) {
            C0195o.m907f("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e10.getMessage())));
        } catch (RemoteException e11) {
            C0195o.m907f("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e11.getMessage())));
        }
    }
}
