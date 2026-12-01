package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19467x0;
import p680vd.InterfaceC19457v2;
import p680vd.InterfaceC19473y0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class om0 extends BinderC8945ew implements pm0 {
    public om0() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zzcda zzcdaVar = (zzcda) C8983fw.m49464b(parcel, zzcda.CREATOR);
            C8983fw.m49470h(parcel);
            mo54309L3(zzcdaVar);
            parcel2.writeNoException();
        } else if (i10 != 2) {
            sm0 qm0Var = null;
            nm0 nm0Var = null;
            if (i10 == 3) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    qm0Var = iInterfaceQueryLocalInterface instanceof sm0 ? (sm0) iInterfaceQueryLocalInterface : new qm0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo54311R4(qm0Var);
                parcel2.writeNoException();
            } else if (i10 != 34) {
                switch (i10) {
                    case 5:
                        boolean zMo54319j = mo54319j();
                        parcel2.writeNoException();
                        ClassLoader classLoader = C8983fw.f47756a;
                        parcel2.writeInt(zMo54319j ? 1 : 0);
                        break;
                    case 6:
                        mo54318i();
                        parcel2.writeNoException();
                        break;
                    case 7:
                        mo54307G0();
                        parcel2.writeNoException();
                        break;
                    case 8:
                        mo54314e();
                        parcel2.writeNoException();
                        break;
                    case 9:
                        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                        C8983fw.m49470h(parcel);
                        mo54312T(interfaceC19071aM92461X);
                        parcel2.writeNoException();
                        break;
                    case 10:
                        InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                        C8983fw.m49470h(parcel);
                        mo54325x0(interfaceC19071aM92461X2);
                        parcel2.writeNoException();
                        break;
                    case 11:
                        InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                        C8983fw.m49470h(parcel);
                        mo54313W(interfaceC19071aM92461X3);
                        parcel2.writeNoException();
                        break;
                    case 12:
                        String strMo54308J0 = mo54308J0();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo54308J0);
                        break;
                    case 13:
                        String string = parcel.readString();
                        C8983fw.m49470h(parcel);
                        mo54317g1(string);
                        parcel2.writeNoException();
                        break;
                    case 14:
                        InterfaceC19473y0 interfaceC19473y0M93630a6 = AbstractBinderC19467x0.m93630a6(parcel.readStrongBinder());
                        C8983fw.m49470h(parcel);
                        mo54323u3(interfaceC19473y0M93630a6);
                        parcel2.writeNoException();
                        break;
                    case 15:
                        Bundle bundleMo54310O0 = mo54310O0();
                        parcel2.writeNoException();
                        C8983fw.m49466d(parcel2, bundleMo54310O0);
                        break;
                    case 16:
                        IBinder strongBinder2 = parcel.readStrongBinder();
                        if (strongBinder2 != null) {
                            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                            nm0Var = iInterfaceQueryLocalInterface2 instanceof nm0 ? (nm0) iInterfaceQueryLocalInterface2 : new nm0(strongBinder2);
                        }
                        C8983fw.m49470h(parcel);
                        mo54324w1(nm0Var);
                        parcel2.writeNoException();
                        break;
                    case 17:
                        parcel.readString();
                        C8983fw.m49470h(parcel);
                        parcel2.writeNoException();
                        break;
                    case 18:
                        InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                        C8983fw.m49470h(parcel);
                        mo54316g0(interfaceC19071aM92461X4);
                        parcel2.writeNoException();
                        break;
                    case 19:
                        String string2 = parcel.readString();
                        C8983fw.m49470h(parcel);
                        mo54321l0(string2);
                        parcel2.writeNoException();
                        break;
                    case 20:
                        boolean zMo54320l = mo54320l();
                        parcel2.writeNoException();
                        ClassLoader classLoader2 = C8983fw.f47756a;
                        parcel2.writeInt(zMo54320l ? 1 : 0);
                        break;
                    case 21:
                        InterfaceC19457v2 interfaceC19457v2Mo54315f = mo54315f();
                        parcel2.writeNoException();
                        C8983fw.m49467e(parcel2, interfaceC19457v2Mo54315f);
                        break;
                    default:
                        return false;
                }
            } else {
                boolean zM49463a = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo54326y0(zM49463a);
                parcel2.writeNoException();
            }
        } else {
            mo54322p();
            parcel2.writeNoException();
        }
        return true;
    }
}
