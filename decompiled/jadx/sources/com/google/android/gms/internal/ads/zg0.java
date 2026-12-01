package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zg0 extends BinderC8945ew implements ah0 {
    public zg0() {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    /* JADX INFO: renamed from: a6 */
    public static ah0 m58697a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        return iInterfaceQueryLocalInterface instanceof ah0 ? (ah0) iInterfaceQueryLocalInterface : new yg0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 2:
                String strMo46257i = mo46257i();
                parcel2.writeNoException();
                parcel2.writeString(strMo46257i);
                return true;
            case 3:
                List listMo46241G0 = mo46241G0();
                parcel2.writeNoException();
                parcel2.writeList(listMo46241G0);
                return true;
            case 4:
                String strMo46254e = mo46254e();
                parcel2.writeNoException();
                parcel2.writeString(strMo46254e);
                return true;
            case 5:
                t70 t70VarMo46243H0 = mo46243H0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, t70VarMo46243H0);
                return true;
            case 6:
                String strMo46248L0 = mo46248L0();
                parcel2.writeNoException();
                parcel2.writeString(strMo46248L0);
                return true;
            case 7:
                String strMo46245I0 = mo46245I0();
                parcel2.writeNoException();
                parcel2.writeString(strMo46245I0);
                return true;
            case 8:
                double dMo46246J0 = mo46246J0();
                parcel2.writeNoException();
                parcel2.writeDouble(dMo46246J0);
                return true;
            case 9:
                String strMo46247K0 = mo46247K0();
                parcel2.writeNoException();
                parcel2.writeString(strMo46247K0);
                return true;
            case 10:
                String strMo46249M0 = mo46249M0();
                parcel2.writeNoException();
                parcel2.writeString(strMo46249M0);
                return true;
            case 11:
                InterfaceC19475y2 interfaceC19475y2Mo46251O0 = mo46251O0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo46251O0);
                return true;
            case 12:
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeStrongBinder(null);
                return true;
            case 13:
                InterfaceC19071a interfaceC19071aMo46256g = mo46256g();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo46256g);
                return true;
            case 14:
                InterfaceC19071a interfaceC19071aMo46250N0 = mo46250N0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo46250N0);
                return true;
            case 15:
                InterfaceC19071a interfaceC19071aMo46258l = mo46258l();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo46258l);
                return true;
            case 16:
                Bundle bundleMo46255f = mo46255f();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo46255f);
                return true;
            case 17:
                boolean zMo46253Q0 = mo46253Q0();
                parcel2.writeNoException();
                ClassLoader classLoader2 = C8983fw.f47756a;
                parcel2.writeInt(zMo46253Q0 ? 1 : 0);
                return true;
            case 18:
                boolean zMo46259m = mo46259m();
                parcel2.writeNoException();
                ClassLoader classLoader3 = C8983fw.f47756a;
                parcel2.writeInt(zMo46259m ? 1 : 0);
                return true;
            case 19:
                mo46263z();
                parcel2.writeNoException();
                return true;
            case 20:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46262v0(interfaceC19071aM92461X);
                parcel2.writeNoException();
                return true;
            case 21:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46240C5(interfaceC19071aM92461X2, interfaceC19071aM92461X3, interfaceC19071aM92461X4);
                parcel2.writeNoException();
                return true;
            case 22:
                InterfaceC19071a interfaceC19071aM92461X5 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46242G4(interfaceC19071aM92461X5);
                parcel2.writeNoException();
                return true;
            case 23:
                float fMo46260q = mo46260q();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo46260q);
                return true;
            case 24:
                float fMo46261u = mo46261u();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo46261u);
                return true;
            case 25:
                float fMo46244I = mo46244I();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo46244I);
                return true;
            case 26:
                mo46239A();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
