package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class wm0 extends BinderC8945ew implements xm0 {
    public wm0() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    /* JADX INFO: renamed from: a6 */
    public static xm0 m57482a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof xm0 ? (xm0) iInterfaceQueryLocalInterface : new vm0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46299G(interfaceC19071aM92461X);
                break;
            case 2:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                C8983fw.m49470h(parcel);
                mo46298F0(interfaceC19071aM92461X2, i12);
                break;
            case 3:
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46307q4(interfaceC19071aM92461X3);
                break;
            case 4:
                InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46302T(interfaceC19071aM92461X4);
                break;
            case 5:
                InterfaceC19071a interfaceC19071aM92461X5 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46309x0(interfaceC19071aM92461X5);
                break;
            case 6:
                InterfaceC19071a interfaceC19071aM92461X6 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46303W(interfaceC19071aM92461X6);
                break;
            case 7:
                InterfaceC19071a interfaceC19071aM92461X7 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzcdf zzcdfVar = (zzcdf) C8983fw.m49464b(parcel, zzcdf.CREATOR);
                C8983fw.m49470h(parcel);
                mo46306h5(interfaceC19071aM92461X7, zzcdfVar);
                break;
            case 8:
                InterfaceC19071a interfaceC19071aM92461X8 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46300J5(interfaceC19071aM92461X8);
                break;
            case 9:
                InterfaceC19071a interfaceC19071aM92461X9 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                C8983fw.m49470h(parcel);
                mo46308w4(interfaceC19071aM92461X9, i13);
                break;
            case 10:
                InterfaceC19071a interfaceC19071aM92461X10 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46304d0(interfaceC19071aM92461X10);
                break;
            case 11:
                InterfaceC19071a interfaceC19071aM92461X11 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46305g0(interfaceC19071aM92461X11);
                break;
            case 12:
                C8983fw.m49470h(parcel);
                break;
            case 13:
                InterfaceC19071a interfaceC19071aM92461X12 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo46301L1(interfaceC19071aM92461X12);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
