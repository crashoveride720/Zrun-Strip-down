package p680vd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfp;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.InterfaceC9208ly;
import com.google.android.gms.internal.ads.en0;
import com.google.android.gms.internal.ads.lg0;
import java.util.ArrayList;

/* JADX INFO: renamed from: vd.e1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19354e1 extends BinderC8945ew implements InterfaceC19360f1 {
    public AbstractBinderC19354e1() {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        InterfaceC19328a1 c19479z0 = null;
        InterfaceC19342c1 c19335b1 = null;
        switch (i10) {
            case 1:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzfp.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
                    c19479z0 = iInterfaceQueryLocalInterface instanceof InterfaceC19328a1 ? (InterfaceC19328a1) iInterfaceQueryLocalInterface : new C19479z0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo53412O4(arrayListCreateTypedArrayList, c19479z0);
                parcel2.writeNoException();
                return true;
            case 2:
                String string = parcel.readString();
                C8983fw.m49470h(parcel);
                boolean zMo53418n = mo53418n(string);
                parcel2.writeNoException();
                parcel2.writeInt(zMo53418n ? 1 : 0);
                return true;
            case 3:
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                en0 en0VarMo53408J = mo53408J(string2);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, en0VarMo53408J);
                return true;
            case 4:
                String string3 = parcel.readString();
                C8983fw.m49470h(parcel);
                boolean zMo53407H = mo53407H(string3);
                parcel2.writeNoException();
                parcel2.writeInt(zMo53407H ? 1 : 0);
                return true;
            case 5:
                String string4 = parcel.readString();
                C8983fw.m49470h(parcel);
                InterfaceC9208ly interfaceC9208lyMo53409K = mo53409K(string4);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC9208lyMo53409K);
                return true;
            case 6:
                String string5 = parcel.readString();
                C8983fw.m49470h(parcel);
                boolean zMo53406B5 = mo53406B5(string5);
                parcel2.writeNoException();
                parcel2.writeInt(zMo53406B5 ? 1 : 0);
                return true;
            case 7:
                String string6 = parcel.readString();
                C8983fw.m49470h(parcel);
                InterfaceC19449u0 interfaceC19449u0Mo53410L = mo53410L(string6);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19449u0Mo53410L);
                return true;
            case 8:
                lg0.m52283a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                return true;
            case 9:
                String string7 = parcel.readString();
                zzfp zzfpVar = (zzfp) C8983fw.m49464b(parcel, zzfp.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
                    c19335b1 = iInterfaceQueryLocalInterface2 instanceof InterfaceC19342c1 ? (InterfaceC19342c1) iInterfaceQueryLocalInterface2 : new C19335b1(strongBinder2);
                }
                C8983fw.m49470h(parcel);
                boolean zMo53414W0 = mo53414W0(string7, zzfpVar, c19335b1);
                parcel2.writeNoException();
                parcel2.writeInt(zMo53414W0 ? 1 : 0);
                return true;
            case 10:
                int i12 = parcel.readInt();
                String string8 = parcel.readString();
                C8983fw.m49470h(parcel);
                boolean zMo53422w3 = mo53422w3(i12, string8);
                parcel2.writeNoException();
                parcel2.writeInt(zMo53422w3 ? 1 : 0);
                return true;
            case 11:
                String string9 = parcel.readString();
                C8983fw.m49470h(parcel);
                InterfaceC19449u0 interfaceC19449u0Mo53419o0 = mo53419o0(string9);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19449u0Mo53419o0);
                return true;
            case 12:
                String string10 = parcel.readString();
                C8983fw.m49470h(parcel);
                InterfaceC9208ly interfaceC9208lyMo53417l0 = mo53417l0(string10);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC9208lyMo53417l0);
                return true;
            case 13:
                String string11 = parcel.readString();
                C8983fw.m49470h(parcel);
                en0 en0VarMo53421s0 = mo53421s0(string11);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, en0VarMo53421s0);
                return true;
            case 14:
                int i13 = parcel.readInt();
                String string12 = parcel.readString();
                C8983fw.m49470h(parcel);
                zzfp zzfpVarMo53413R3 = mo53413R3(i13, string12);
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, zzfpVarMo53413R3);
                return true;
            case 15:
                int i14 = parcel.readInt();
                C8983fw.m49470h(parcel);
                Bundle bundleMo53411M = mo53411M(i14);
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo53411M);
                return true;
            case 16:
                int i15 = parcel.readInt();
                String string13 = parcel.readString();
                C8983fw.m49470h(parcel);
                int iMo53423x4 = mo53423x4(i15, string13);
                parcel2.writeNoException();
                parcel2.writeInt(iMo53423x4);
                return true;
            case 17:
                int i16 = parcel.readInt();
                String string14 = parcel.readString();
                C8983fw.m49470h(parcel);
                boolean zMo53420o5 = mo53420o5(i16, string14);
                parcel2.writeNoException();
                parcel2.writeInt(zMo53420o5 ? 1 : 0);
                return true;
            case 18:
                int i17 = parcel.readInt();
                C8983fw.m49470h(parcel);
                mo53415c0(i17);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
