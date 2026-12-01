package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class rg0 extends BinderC8945ew implements sg0 {
    public rg0() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    /* JADX INFO: renamed from: a6 */
    public static sg0 m55116a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof sg0 ? (sg0) iInterfaceQueryLocalInterface : new qg0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                mo53499i();
                break;
            case 2:
                mo53490G0();
                break;
            case 3:
                int i12 = parcel.readInt();
                C8983fw.m49470h(parcel);
                mo53503r0(i12);
                break;
            case 4:
                mo53491H0();
                break;
            case 5:
                mo53493L0();
                break;
            case 6:
                mo53492I0();
                break;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                }
                C8983fw.m49470h(parcel);
                break;
            case 8:
                mo49751J0();
                break;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo53500j3(string, string2);
                break;
            case 10:
                j80.m51130a6(parcel.readStrongBinder());
                parcel.readString();
                C8983fw.m49470h(parcel);
                break;
            case 11:
                mo52313O0();
                break;
            case 12:
                parcel.readString();
                C8983fw.m49470h(parcel);
                break;
            case 13:
                mo52314P0();
                break;
            case 14:
                zzcdf zzcdfVar = (zzcdf) C8983fw.m49464b(parcel, zzcdf.CREATOR);
                C8983fw.m49470h(parcel);
                mo52316g3(zzcdfVar);
                break;
            case 15:
                mo53495N0();
                break;
            case 16:
                bn0 bn0VarM46346a6 = an0.m46346a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo52312E0(bn0VarM46346a6);
                break;
            case 17:
                int i13 = parcel.readInt();
                C8983fw.m49470h(parcel);
                mo53494M(i13);
                break;
            case 18:
                mo52315Q0();
                break;
            case 19:
                C8983fw.m49470h(parcel);
                break;
            case 20:
                mo53501m();
                break;
            case 21:
                String string3 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo53496Q(string3);
                break;
            case 22:
                int i14 = parcel.readInt();
                String string4 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo53497V5(i14, string4);
                break;
            case 23:
                zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
                C8983fw.m49470h(parcel);
                mo53498a1(zzeVar);
                break;
            case 24:
                zze zzeVar2 = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
                C8983fw.m49470h(parcel);
                mo53502m1(zzeVar2);
                break;
            case 25:
                mo52317q();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
