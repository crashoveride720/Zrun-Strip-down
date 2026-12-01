package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19391k2;
import p680vd.AbstractBinderC19409n2;
import p680vd.InterfaceC19397l2;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dn0 extends BinderC8945ew implements en0 {
    public dn0() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    /* JADX INFO: renamed from: a6 */
    public static en0 m48280a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        return iInterfaceQueryLocalInterface instanceof en0 ? (en0) iInterfaceQueryLocalInterface : new cn0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        ln0 jn0Var = null;
        ln0 jn0Var2 = null;
        mn0 mn0Var = null;
        hn0 fn0Var = null;
        switch (i10) {
            case 1:
                zzm zzmVar = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    jn0Var = iInterfaceQueryLocalInterface instanceof ln0 ? (ln0) iInterfaceQueryLocalInterface : new jn0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo47866t1(zzmVar, jn0Var);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    fn0Var = iInterfaceQueryLocalInterface2 instanceof hn0 ? (hn0) iInterfaceQueryLocalInterface2 : new fn0(strongBinder2);
                }
                C8983fw.m49470h(parcel);
                mo47863T3(fn0Var);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zMo48781H0 = mo48781H0();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zMo48781H0 ? 1 : 0);
                return true;
            case 4:
                String strMo48783L0 = mo48783L0();
                parcel2.writeNoException();
                parcel2.writeString(strMo48783L0);
                return true;
            case 5:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47865n0(interfaceC19071aM92461X);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    mn0Var = iInterfaceQueryLocalInterface3 instanceof mn0 ? (mn0) iInterfaceQueryLocalInterface3 : new mn0(strongBinder3);
                }
                C8983fw.m49470h(parcel);
                mo48788o3(mn0Var);
                parcel2.writeNoException();
                return true;
            case 7:
                zzcea zzceaVar = (zzcea) C8983fw.m49464b(parcel, zzcea.CREATOR);
                C8983fw.m49470h(parcel);
                mo48789p3(zzceaVar);
                parcel2.writeNoException();
                return true;
            case 8:
                InterfaceC19397l2 interfaceC19397l2M93560a6 = AbstractBinderC19391k2.m93560a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo48785Q5(interfaceC19397l2M93560a6);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleMo48779G0 = mo48779G0();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundleMo48779G0);
                return true;
            case 10:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                boolean zM49463a = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo48778C2(interfaceC19071aM92461X2, zM49463a);
                parcel2.writeNoException();
                return true;
            case 11:
                bn0 bn0VarMo48782J0 = mo48782J0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, bn0VarMo48782J0);
                return true;
            case 12:
                InterfaceC19457v2 interfaceC19457v2Mo47862K0 = mo47862K0();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19457v2Mo47862K0);
                return true;
            case 13:
                InterfaceC19415o2 interfaceC19415o2M93561a6 = AbstractBinderC19409n2.m93561a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo48777B2(interfaceC19415o2M93561a6);
                parcel2.writeNoException();
                return true;
            case 14:
                zzm zzmVar2 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    jn0Var2 = iInterfaceQueryLocalInterface4 instanceof ln0 ? (ln0) iInterfaceQueryLocalInterface4 : new jn0(strongBinder4);
                }
                C8983fw.m49470h(parcel);
                mo47864e1(zzmVar2, jn0Var2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zM49463a2 = C8983fw.m49463a(parcel);
                C8983fw.m49470h(parcel);
                mo48780G5(zM49463a2);
                parcel2.writeNoException();
                return true;
            case 16:
                String strMo48784M0 = mo48784M0();
                parcel2.writeNoException();
                parcel2.writeString(strMo48784M0);
                return true;
            case 17:
                long jMo48787g = mo48787g();
                parcel2.writeNoException();
                parcel2.writeLong(jMo48787g);
                return true;
            case 18:
                long j10 = parcel.readLong();
                C8983fw.m49470h(parcel);
                mo48786T4(j10);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
