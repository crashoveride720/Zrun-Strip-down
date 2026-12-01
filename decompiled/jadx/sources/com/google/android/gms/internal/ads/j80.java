package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j80 extends BinderC8945ew implements k80 {
    public j80() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    /* JADX INFO: renamed from: a6 */
    public static k80 m51130a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        return iInterfaceQueryLocalInterface instanceof k80 ? (k80) iInterfaceQueryLocalInterface : new i80(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                String string = parcel.readString();
                C8983fw.m49470h(parcel);
                String strMo51706s = mo51706s(string);
                parcel2.writeNoException();
                parcel2.writeString(strMo51706s);
                return true;
            case 2:
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                t70 t70VarMo51705n = mo51705n(string2);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, t70VarMo51705n);
                return true;
            case 3:
                List<String> listMo51700e = mo51700e();
                parcel2.writeNoException();
                parcel2.writeStringList(listMo51700e);
                return true;
            case 4:
                String strMo50641H0 = mo50641H0();
                parcel2.writeNoException();
                parcel2.writeString(strMo50641H0);
                return true;
            case 5:
                String string3 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo51697K(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                mo51695I0();
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC19475y2 interfaceC19475y2Mo51696J0 = mo51696J0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo51696J0);
                return true;
            case 8:
                mo51698K0();
                parcel2.writeNoException();
                return true;
            case 9:
                InterfaceC19071a interfaceC19071aMo50642M0 = mo50642M0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo50642M0);
                return true;
            case 10:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                boolean zMo50643d0 = mo50643d0(interfaceC19071aM92461X);
                parcel2.writeNoException();
                parcel2.writeInt(zMo50643d0 ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeStrongBinder(null);
                return true;
            case 12:
                boolean zMo51699P0 = mo51699P0();
                parcel2.writeNoException();
                ClassLoader classLoader2 = C8983fw.f47756a;
                parcel2.writeInt(zMo51699P0 ? 1 : 0);
                return true;
            case 13:
                boolean zMo51703g = mo51703g();
                parcel2.writeNoException();
                ClassLoader classLoader3 = C8983fw.f47756a;
                parcel2.writeInt(zMo51703g ? 1 : 0);
                return true;
            case 14:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo51701e2(interfaceC19071aM92461X2);
                parcel2.writeNoException();
                return true;
            case 15:
                mo51704l();
                parcel2.writeNoException();
                return true;
            case 16:
                q70 q70VarMo51702f = mo51702f();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, q70VarMo51702f);
                return true;
            case 17:
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                boolean zMo50644q0 = mo50644q0(interfaceC19071aM92461X3);
                parcel2.writeNoException();
                parcel2.writeInt(zMo50644q0 ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
