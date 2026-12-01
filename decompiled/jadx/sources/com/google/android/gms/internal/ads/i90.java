package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19329a2;
import p680vd.AbstractBinderC19349d2;
import p680vd.AbstractBinderC19409n2;
import p680vd.InterfaceC19336b2;
import p680vd.InterfaceC19355e2;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19457v2;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i90 extends BinderC8945ew implements j90 {
    public i90() {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        g90 f90Var;
        switch (i10) {
            case 2:
                String strMo50263i = mo50263i();
                parcel2.writeNoException();
                parcel2.writeString(strMo50263i);
                return true;
            case 3:
                List listMo50253G0 = mo50253G0();
                parcel2.writeNoException();
                parcel2.writeList(listMo50253G0);
                return true;
            case 4:
                String strMo50262e = mo50262e();
                parcel2.writeNoException();
                parcel2.writeString(strMo50262e);
                return true;
            case 5:
                t70 t70VarMo50254H0 = mo50254H0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, t70VarMo50254H0);
                return true;
            case 6:
                String strMo50258L0 = mo50258L0();
                parcel2.writeNoException();
                parcel2.writeString(strMo50258L0);
                return true;
            case 7:
                String strMo50255I0 = mo50255I0();
                parcel2.writeNoException();
                parcel2.writeString(strMo50255I0);
                return true;
            case 8:
                double dMo50256J0 = mo50256J0();
                parcel2.writeNoException();
                parcel2.writeDouble(dMo50256J0);
                return true;
            case 9:
                String strMo50257K0 = mo50257K0();
                parcel2.writeNoException();
                parcel2.writeString(strMo50257K0);
                return true;
            case 10:
                String strMo50259M0 = mo50259M0();
                parcel2.writeNoException();
                parcel2.writeString(strMo50259M0);
                return true;
            case 11:
                InterfaceC19475y2 interfaceC19475y2Mo50261O0 = mo50261O0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19475y2Mo50261O0);
                return true;
            case 12:
                String strMo51186P0 = mo51186P0();
                parcel2.writeNoException();
                parcel2.writeString(strMo51186P0);
                return true;
            case 13:
                mo51192g();
                parcel2.writeNoException();
                return true;
            case 14:
                l70 l70VarMo50260N0 = mo50260N0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, l70VarMo50260N0);
                return true;
            case 15:
                Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo51200v5(bundle);
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                boolean zMo51194j5 = mo51194j5(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zMo51194j5 ? 1 : 0);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo51187P4(bundle3);
                parcel2.writeNoException();
                return true;
            case 18:
                InterfaceC19071a interfaceC19071aMo50264m = mo50264m();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo50264m);
                return true;
            case 19:
                InterfaceC19071a interfaceC19071aMo50267z = mo50267z();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo50267z);
                return true;
            case 20:
                Bundle bundleMo51201w = mo51201w();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo51201w);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    f90Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    f90Var = iInterfaceQueryLocalInterface instanceof g90 ? (g90) iInterfaceQueryLocalInterface : new f90(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo51195m3(f90Var);
                parcel2.writeNoException();
                return true;
            case 22:
                mo51197t();
                parcel2.writeNoException();
                return true;
            case 23:
                List listMo50265q = mo50265q();
                parcel2.writeNoException();
                parcel2.writeList(listMo50265q);
                return true;
            case 24:
                boolean zMo51198u = mo51198u();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zMo51198u ? 1 : 0);
                return true;
            case 25:
                InterfaceC19355e2 interfaceC19355e2M93479a6 = AbstractBinderC19349d2.m93479a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo51190b3(interfaceC19355e2M93479a6);
                parcel2.writeNoException();
                return true;
            case 26:
                InterfaceC19336b2 interfaceC19336b2M93455a6 = AbstractBinderC19329a2.m93455a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo51189a4(interfaceC19336b2M93455a6);
                parcel2.writeNoException();
                return true;
            case 27:
                mo51202x();
                parcel2.writeNoException();
                return true;
            case 28:
                mo51203y();
                parcel2.writeNoException();
                return true;
            case 29:
                q70 q70VarMo51199v = mo51199v();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, q70VarMo51199v);
                return true;
            case 30:
                boolean zMo51191e0 = mo51191e0();
                parcel2.writeNoException();
                ClassLoader classLoader2 = C8983fw.f47756a;
                parcel2.writeInt(zMo51191e0 ? 1 : 0);
                return true;
            case 31:
                InterfaceC19457v2 interfaceC19457v2Mo50252C = mo50252C();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19457v2Mo50252C);
                return true;
            case 32:
                InterfaceC19415o2 interfaceC19415o2M93561a6 = AbstractBinderC19409n2.m93561a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo51188Z2(interfaceC19415o2M93561a6);
                parcel2.writeNoException();
                return true;
            case 33:
                Bundle bundle4 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo50266w2(bundle4);
                parcel2.writeNoException();
                return true;
            case 34:
                long jMo51196r = mo51196r();
                parcel2.writeNoException();
                parcel2.writeLong(jMo51196r);
                return true;
            case 35:
                long j10 = parcel.readLong();
                C8983fw.m49470h(parcel);
                mo51193h4(j10);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
