package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19409n2;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19449u0;
import p680vd.InterfaceC19457v2;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ky */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC9170ky extends BinderC8945ew implements InterfaceC9208ly {
    public AbstractBinderC9170ky() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        InterfaceC9469sy c9395qy;
        switch (i10) {
            case 2:
                InterfaceC19449u0 interfaceC19449u0Mo52536i = mo52536i();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19449u0Mo52536i);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                }
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    c9395qy = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    c9395qy = iInterfaceQueryLocalInterface instanceof InterfaceC9469sy ? (InterfaceC9469sy) iInterfaceQueryLocalInterface : new C9395qy(strongBinder2);
                }
                C8983fw.m49470h(parcel);
                mo51532C3(interfaceC19071aM92461X, c9395qy);
                parcel2.writeNoException();
                return true;
            case 5:
                InterfaceC19457v2 interfaceC19457v2Mo51533e = mo51533e();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19457v2Mo51533e);
                return true;
            case 6:
                boolean zM49463a = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo52535T0(zM49463a);
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC19415o2 interfaceC19415o2M93561a6 = AbstractBinderC19409n2.m93561a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo52534K3(interfaceC19415o2M93561a6);
                parcel2.writeNoException();
                return true;
            case 8:
                String strMo52532I0 = mo52532I0();
                parcel2.writeNoException();
                parcel2.writeString(strMo52532I0);
                return true;
            case 9:
                long jMo52533J0 = mo52533J0();
                parcel2.writeNoException();
                parcel2.writeLong(jMo52533J0);
                return true;
            case 10:
                long j10 = parcel.readLong();
                C8983fw.m49470h(parcel);
                mo52537w0(j10);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
