package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fp0 extends BinderC8945ew implements gp0 {
    public fp0() {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    /* JADX INFO: renamed from: a6 */
    public static gp0 m49410a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        return iInterfaceQueryLocalInterface instanceof gp0 ? (gp0) iInterfaceQueryLocalInterface : new ep0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        dp0 bp0Var = null;
        switch (i10) {
            case 1:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zzcfu zzcfuVar = (zzcfu) C8983fw.m49464b(parcel, zzcfu.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    bp0Var = iInterfaceQueryLocalInterface instanceof dp0 ? (dp0) iInterfaceQueryLocalInterface : new bp0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo48803k1(interfaceC19071aM92461X, zzcfuVar, bp0Var);
                parcel2.writeNoException();
                return true;
            case 2:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                zzf(interfaceC19071aM92461X2);
                parcel2.writeNoException();
                return true;
            case 3:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 4:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                sk0 sk0VarM55141a6 = rk0.m55141a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo49815D0(arrayListCreateTypedArrayList, interfaceC19071aM92461X3, sk0VarM55141a6);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                sk0 sk0VarM55141a7 = rk0.m55141a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo49821q1(arrayListCreateTypedArrayList2, interfaceC19071aM92461X4, sk0VarM55141a7);
                parcel2.writeNoException();
                return true;
            case 7:
                zzcax zzcaxVar = (zzcax) C8983fw.m49464b(parcel, zzcax.CREATOR);
                C8983fw.m49470h(parcel);
                mo49819X1(zzcaxVar);
                parcel2.writeNoException();
                return true;
            case 8:
                InterfaceC19071a interfaceC19071aM92461X5 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo49817W(interfaceC19071aM92461X5);
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList arrayListCreateTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC19071a interfaceC19071aM92461X6 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                sk0 sk0VarM55141a8 = rk0.m55141a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo49818W4(arrayListCreateTypedArrayList3, interfaceC19071aM92461X6, sk0VarM55141a8);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList arrayListCreateTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC19071a interfaceC19071aM92461X7 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                sk0 sk0VarM55141a9 = rk0.m55141a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo49820c5(arrayListCreateTypedArrayList4, interfaceC19071aM92461X7, sk0VarM55141a9);
                parcel2.writeNoException();
                return true;
            case 11:
                InterfaceC19071a interfaceC19071aM92461X8 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                InterfaceC19071a interfaceC19071aM92461X9 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                String string = parcel.readString();
                InterfaceC19071a interfaceC19071aM92461X10 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                InterfaceC19071a interfaceC19071aMo49816G1 = mo49816G1(interfaceC19071aM92461X8, interfaceC19071aM92461X9, string, interfaceC19071aM92461X10);
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo49816G1);
                return true;
            default:
                return false;
        }
    }
}
