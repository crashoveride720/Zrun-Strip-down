package gg;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import bf.BinderC1590b;
import bf.C1591c;

/* JADX INFO: renamed from: gg.k */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC13957k extends BinderC1590b implements InterfaceC13958l {
    public AbstractBinderC13957k() {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener");
    }

    @Override // bf.BinderC1590b
    /* JADX INFO: renamed from: P */
    public final boolean mo8280P(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            Bundle bundle = (Bundle) C1591c.m8281a(parcel, Bundle.CREATOR);
            C1591c.m8282b(parcel);
            mo73789U(bundle);
        } else {
            if (i10 != 2) {
                return false;
            }
            Bundle bundle2 = (Bundle) C1591c.m8281a(parcel, Bundle.CREATOR);
            C1591c.m8282b(parcel);
            mo73790V(bundle2);
        }
        return true;
    }
}
