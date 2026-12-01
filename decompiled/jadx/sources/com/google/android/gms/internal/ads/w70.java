package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w70 extends BinderC8945ew implements x70 {
    public w70() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    /* JADX INFO: renamed from: a6 */
    public static x70 m57274a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
        return iInterfaceQueryLocalInterface instanceof x70 ? (x70) iInterfaceQueryLocalInterface : new v70(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        q70 o70Var;
        switch (i10) {
            case 1:
                String string = parcel.readString();
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47336D2(string, interfaceC19071aM92461X);
                parcel2.writeNoException();
                return true;
            case 2:
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                InterfaceC19071a interfaceC19071aMo47357o = mo47357o(string2);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo47357o);
                return true;
            case 3:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47347O(interfaceC19071aM92461X2);
                parcel2.writeNoException();
                return true;
            case 4:
                mo47356j();
                parcel2.writeNoException();
                return true;
            case 5:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                parcel.readInt();
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47355f1(interfaceC19071aM92461X3);
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47344M1(interfaceC19071aM92461X4);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    o70Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    o70Var = iInterfaceQueryLocalInterface instanceof q70 ? (q70) iInterfaceQueryLocalInterface : new o70(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo47346N2(o70Var);
                parcel2.writeNoException();
                return true;
            case 9:
                InterfaceC19071a interfaceC19071aM92461X5 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47359u1(interfaceC19071aM92461X5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
