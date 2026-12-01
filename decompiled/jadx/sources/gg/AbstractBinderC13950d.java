package gg;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import bf.BinderC1590b;
import bf.C1591c;

/* JADX INFO: renamed from: gg.d */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC13950d extends BinderC1590b implements InterfaceC13951e {
    public AbstractBinderC13950d() {
        super("com.google.android.play.core.hsdp.protocol.IHpoaServiceListener");
    }

    @Override // bf.BinderC1590b
    /* JADX INFO: renamed from: P */
    public final boolean mo8280P(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) C1591c.m8281a(parcel, Bundle.CREATOR);
        C1591c.m8282b(parcel);
        mo73782V(bundle);
        return true;
    }
}
